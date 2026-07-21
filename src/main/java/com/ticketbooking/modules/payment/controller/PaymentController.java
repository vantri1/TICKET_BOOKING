package com.ticketbooking.modules.payment.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ticketbooking.common.annotation.CurrentUserId;
import com.ticketbooking.common.response.ApiResponse;
import com.ticketbooking.modules.payment.dto.request.PaymentCreateRequest;
import com.ticketbooking.modules.payment.dto.response.IpnResponse;
import com.ticketbooking.modules.payment.dto.response.PaymentReturnResponse;
import com.ticketbooking.modules.payment.dto.response.PaymentUrlResponse;
import com.ticketbooking.modules.payment.service.PaymentService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PaymentController {
    PaymentService paymentService;

    // 1. API GỌI TỪ FRONTEND
    @PostMapping("/create-url")
    public ApiResponse<PaymentUrlResponse> createPaymentUrl(
            @CurrentUserId String userId,
            @RequestBody PaymentCreateRequest request,
            HttpServletRequest httpServletRequest) {
        return ApiResponse.<PaymentUrlResponse>builder()
                .result(paymentService.createPaymentUrl(userId, request, httpServletRequest))
                .build();
    }

    // 2. API TRẢ VỀ FRONTEND (HIỂN THỊ KẾT QUẢ)
    @GetMapping("/vnpay-return")
    public ApiResponse<PaymentReturnResponse> vnpayReturn(HttpServletRequest request) {
        return ApiResponse.<PaymentReturnResponse>builder()
                .result(paymentService.processReturn(request))
                .build();
    }

    // 3. 🚨 API WEBHOOK DÀNH CHO VNPAY GỌI (CHỐT VÉ)
    @GetMapping("/vnpay-ipn")
    public IpnResponse vnpayIpn(HttpServletRequest request) {
        // LƯU Ý: Không được bọc bằng ApiResponse!
        // VNPay bắt buộc trả về đúng định dạng JSON chuẩn của họ.
        return paymentService.processIpn(request);
    }
}
