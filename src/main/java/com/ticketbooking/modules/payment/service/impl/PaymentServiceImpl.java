package com.ticketbooking.modules.payment.service.impl;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ticketbooking.common.exception.BusinessException;
import com.ticketbooking.common.exception.ErrorCode;
import com.ticketbooking.modules.booking.entity.Booking;
import com.ticketbooking.modules.booking.enums.BookingStatusEnum;
import com.ticketbooking.modules.booking.repository.BookingRepository;
import com.ticketbooking.modules.payment.config.VNPayProperties;
import com.ticketbooking.modules.payment.dto.request.PaymentCreateRequest;
import com.ticketbooking.modules.payment.dto.response.IpnResponse;
import com.ticketbooking.modules.payment.dto.response.PaymentReturnResponse;
import com.ticketbooking.modules.payment.dto.response.PaymentUrlResponse;
import com.ticketbooking.modules.payment.entity.Payment;
import com.ticketbooking.modules.payment.enums.PaymentMethodEnum;
import com.ticketbooking.modules.payment.enums.PaymentStatusEnum;
import com.ticketbooking.modules.payment.repository.PaymentRepository;
import com.ticketbooking.modules.payment.service.PaymentService;
import com.ticketbooking.modules.payment.util.VNPayUtil;

import jakarta.servlet.http.HttpServletRequest;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PaymentServiceImpl implements PaymentService {

    PaymentRepository paymentRepository;

    BookingRepository bookingRepository;

    VNPayProperties vnPayProperties;

    @Override
    @Transactional
    public PaymentUrlResponse createPaymentUrl(String userId, PaymentCreateRequest request,
            HttpServletRequest httpServletRequest) {

        Booking booking = bookingRepository.findById(request.getBookingId())
                .orElseThrow(() -> new BusinessException(ErrorCode.BOOKING_NOT_FOUND));

        if (!booking.getUser().getId().equals(userId)) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED);
        }

        if (!booking.getStatus().equals(BookingStatusEnum.PENDING_PAYMENT)) {
            throw new BusinessException(ErrorCode.UNCATEGORIZED_ERROR);
        }

        long amount = booking.getTotalAmount().longValue() * 100L;

        String vnp_TxnRef = VNPayUtil.getRandomNumber(8);

        Payment payment = Payment.builder()
                .booking(booking)
                .amount(booking.getTotalAmount())
                .status(PaymentStatusEnum.PENDING)
                .paymentMethod(PaymentMethodEnum.VNPAY)
                .transactionNo(vnp_TxnRef)
                .build();
        paymentRepository.save(payment);

        Map<String, String> vnp_Params = new HashMap<>();
        vnp_Params.put("vnp_Version", vnPayProperties.getVersion());
        vnp_Params.put("vnp_Command", vnPayProperties.getCommand());
        vnp_Params.put("vnp_TmnCode", vnPayProperties.getTmnCode());
        vnp_Params.put("vnp_Amount", String.valueOf(amount));
        vnp_Params.put("vnp_CurrCode", "VND");
        // String bank_code = req.getParameter("bankcode");
        // if (bank_code != null && !bank_code.isEmpty()) {
        // vnp_Params.put("vnp_BankCode", bank_code);
        // }
        vnp_Params.put("vnp_TxnRef", vnp_TxnRef);
        vnp_Params.put("vnp_OrderInfo", "Thanh toan ve cho Booking: " + booking.getId());
        vnp_Params.put("vnp_OrderType", vnPayProperties.getOrderType());

        vnp_Params.put("vnp_Locale", "vn");
        vnp_Params.put("vnp_ReturnUrl", vnPayProperties.getReturnUrl());
        vnp_Params.put("vnp_IpAddr", VNPayUtil.getIpAddress(httpServletRequest));
        Calendar cld = Calendar.getInstance(TimeZone.getTimeZone("Etc/GMT+7"));

        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
        String vnp_CreateDate = formatter.format(cld.getTime());

        vnp_Params.put("vnp_CreateDate", vnp_CreateDate);
        cld.add(Calendar.MINUTE, 15);
        String vnp_ExpireDate = formatter.format(cld.getTime());
        // Add Params of 2.1.0 Version
        vnp_Params.put("vnp_ExpireDate", vnp_ExpireDate);
        // Billing
        // vnp_Params.put("vnp_Bill_Mobile", req.getParameter("txt_billing_mobile"));
        // vnp_Params.put("vnp_Bill_Email", req.getParameter("txt_billing_email"));
        // String fullName = (req.getParameter("txt_billing_fullname")).trim();
        // if (fullName != null && !fullName.isEmpty()) {
        // int idx = fullName.indexOf(' ');
        // String firstName = fullName.substring(0, idx);
        // String lastName = fullName.substring(fullName.lastIndexOf(' ') + 1);
        // vnp_Params.put("vnp_Bill_FirstName", firstName);
        // vnp_Params.put("vnp_Bill_LastName", lastName);

        // }
        // vnp_Params.put("vnp_Bill_Address", req.getParameter("txt_inv_addr1"));
        // vnp_Params.put("vnp_Bill_City", req.getParameter("txt_bill_city"));
        // vnp_Params.put("vnp_Bill_Country", req.getParameter("txt_bill_country"));
        // if (req.getParameter("txt_bill_state") != null &&
        // !req.getParameter("txt_bill_state").isEmpty()) {
        // vnp_Params.put("vnp_Bill_State", req.getParameter("txt_bill_state"));
        // }
        // Invoice
        // vnp_Params.put("vnp_Inv_Phone", req.getParameter("txt_inv_mobile"));
        // vnp_Params.put("vnp_Inv_Email", req.getParameter("txt_inv_email"));
        // vnp_Params.put("vnp_Inv_Customer", req.getParameter("txt_inv_customer"));
        // vnp_Params.put("vnp_Inv_Address", req.getParameter("txt_inv_addr1"));
        // vnp_Params.put("vnp_Inv_Company", req.getParameter("txt_inv_company"));
        // vnp_Params.put("vnp_Inv_Taxcode", req.getParameter("txt_inv_taxcode"));
        // vnp_Params.put("vnp_Inv_Type", req.getParameter("cbo_inv_type"));
        // Build data to hash and querystring
        List<String> fieldNames = new ArrayList<>(vnp_Params.keySet());
        Collections.sort(fieldNames);
        StringBuilder hashData = new StringBuilder();
        StringBuilder query = new StringBuilder();
        Iterator<String> itr = fieldNames.iterator();
        while (itr.hasNext()) {
            String fieldName = (String) itr.next();
            String fieldValue = (String) vnp_Params.get(fieldName);
            if ((fieldValue != null) && (fieldValue.length() > 0)) {
                // Build hash data
                hashData.append(fieldName);
                hashData.append('=');
                hashData.append(URLEncoder.encode(fieldValue, StandardCharsets.US_ASCII));
                // Build query
                query.append(URLEncoder.encode(fieldName, StandardCharsets.US_ASCII));
                query.append('=');
                query.append(URLEncoder.encode(fieldValue, StandardCharsets.US_ASCII));
                if (itr.hasNext()) {
                    query.append('&');
                    hashData.append('&');
                }
            }
        }

        String queryUrl = query.toString();
        String vnp_SecureHash = VNPayUtil.hmacSHA512(vnPayProperties.getSecretKey(), hashData.toString());
        queryUrl += "&vnp_SecureHash=" + vnp_SecureHash;
        String paymentUrl = vnPayProperties.getPayUrl() + "?" + queryUrl;
        return PaymentUrlResponse.builder()
                .paymentUrl(paymentUrl)
                .build();
    }

    @Override
    public PaymentReturnResponse processReturn(HttpServletRequest request) {
        Map<String, String> fields = new HashMap<>();
        for (Enumeration<String> params = request.getParameterNames(); params.hasMoreElements();) {
            String fieldName = (String) params.nextElement();
            String fieldValue = request.getParameter(fieldName);
            if ((fieldValue != null) && (fieldValue.length() > 0)) {
                fields.put(fieldName, fieldValue);
            }
        }

        String vnp_SecureHash = request.getParameter("vnp_SecureHash");
        if (fields.containsKey("vnp_SecureHashType")) {
            fields.remove("vnp_SecureHashType");
        }
        if (fields.containsKey("vnp_SecureHash")) {
            fields.remove("vnp_SecureHash");
        }
        String signValue = VNPayUtil.hashAllFields(fields, vnPayProperties.getSecretKey());

        if (signValue.equals(vnp_SecureHash)) {
            if ("00".equals(request.getParameter("vnp_TransactionStatus"))) {
                return PaymentReturnResponse.builder()
                        .status("SUCCESS")
                        .message("Giao dịch thành công")
                        .build();
            } else {
                return PaymentReturnResponse.builder()
                        .status("FAILED")
                        .message("Giao dịch thất bại (Khách hủy hoặc lỗi)")
                        .build();
            }
        } else {
            return PaymentReturnResponse.builder()
                    .status("FAILED")
                    .message("Dữ liệu bị giả mạo (Invalid Signature)")
                    .build();
        }
    }

    @Override
    @Transactional
    public IpnResponse processIpn(HttpServletRequest request) {
        try {
            Map<String, String> fields = new HashMap<>();

            for (Enumeration<String> params = request.getParameterNames(); params.hasMoreElements();) {
                String fieldName = (String) params.nextElement();
                String fieldValue = request.getParameter(fieldName);
                if ((fieldValue != null) && (fieldValue.length() > 0)) {
                    fields.put(fieldName, fieldValue);
                }
            }

            String vnp_SecureHash = request.getParameter("vnp_SecureHash");
            if (fields.containsKey("vnp_SecureHashType")) {
                fields.remove("vnp_SecureHashType");
            }
            if (fields.containsKey("vnp_SecureHash")) {
                fields.remove("vnp_SecureHash");
            }

            // Check checksum
            String signValue = VNPayUtil.hashAllFields(fields, vnPayProperties.getSecretKey());
            if (signValue.equals(vnp_SecureHash)) {

                // 1. Tìm cái Payment trong DB dựa vào mã giao dịch (vnp_TxnRef)
                String txnRef = request.getParameter("vnp_TxnRef");

                // 🚨 BẠN TỰ VIẾT HÀM findByTransactionNo TRONG PaymentRepository NHÉ!
                Payment payment = paymentRepository.findByTransactionNo(txnRef)
                        .orElseThrow(() -> new BusinessException(ErrorCode.UNCATEGORIZED_ERROR));
                // 2. Kiểm tra xem Payment này đã chốt chưa (Tránh bị gọi IPN đúp nhiều lần)
                if (!payment.getStatus().equals(PaymentStatusEnum.PENDING)) {
                    return IpnResponse.builder().RspCode("02").Message("Order already confirmed").build();
                }
                // 3. Kiểm tra số tiền có khớp không (VNPay gửi về x100 nên phải chia 100)
                long vnpAmount = Long.parseLong(request.getParameter("vnp_Amount")) / 100;
                if (payment.getAmount().longValue() != vnpAmount) {
                    return IpnResponse.builder().RspCode("04").Message("Invalid amount").build();
                }
                // 4. Nếu mọi thứ OK -> Cập nhật Database
                if ("00".equals(request.getParameter("vnp_TransactionStatus"))) {
                    payment.setStatus(PaymentStatusEnum.SUCCESS);
                    Booking booking = payment.getBooking();
                    booking.setStatus(BookingStatusEnum.CONFIRMED);
                    bookingRepository.save(booking);
                } else {
                    payment.setStatus(PaymentStatusEnum.FAILED);
                }
                paymentRepository.save(payment);
                // Báo cho VNPay biết là "Tớ xử lý xong rồi"
                return IpnResponse.builder().RspCode("00").Message("Confirm Success").build();
            } else {
                return IpnResponse.builder().RspCode("97").Message("Invalid signature").build();
            }
        } catch (Exception e) {
            return IpnResponse.builder().RspCode("99").Message("Unknow error").build();
        }
    }
}
