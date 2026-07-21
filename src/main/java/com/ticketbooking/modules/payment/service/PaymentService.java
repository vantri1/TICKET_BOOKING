package com.ticketbooking.modules.payment.service;

import com.ticketbooking.modules.payment.dto.request.PaymentCreateRequest;
import com.ticketbooking.modules.payment.dto.response.IpnResponse;
import com.ticketbooking.modules.payment.dto.response.PaymentReturnResponse;
import com.ticketbooking.modules.payment.dto.response.PaymentUrlResponse;

import jakarta.servlet.http.HttpServletRequest;

public interface PaymentService {
    // PaymentUrlResponse createPayment(PaymentCreateRequest request);

    /**
     * 1. HÀM TẠO URL THANH TOÁN
     * Khi khách bấm "Thanh toán", hàm này sẽ lấy cấu hình VNPay,
     * băm (hash) dữ liệu và trả về cái Link dài thò lò để Frontend chuyển hướng
     * khách sang trang của ngân hàng.
     */
    PaymentUrlResponse createPaymentUrl(String userId, PaymentCreateRequest request,
            HttpServletRequest httpServletRequest);

    /**
     * 2. HÀM XỬ LÝ RETURN URL (Dành cho Frontend hiển thị)
     * Sau khi khách quẹt thẻ xong, VNPay sẽ đá khách về trang web của bạn kèm theo
     * 1 nùi tham số trên URL.
     * Hàm này đọc các tham số đó, kiểm tra xem giao dịch có hợp lệ không,
     * và trả về kết quả (thành công/thất bại) để Frontend hiện màn hình "Chúc
     * mừng".
     * Lưu ý: Không dùng hàm này để cập nhật DB, vì khách có thể giả mạo URL.
     */
    PaymentReturnResponse processReturn(HttpServletRequest request);

    /**
     * 3. HÀM XỬ LÝ IPN WEBHOOK (Nơi chốt vé thực sự)
     * VNPay Server sẽ gọi ngầm vào hàm này của Server bạn.
     * Đây là nơi an toàn nhất để chúng ta:
     * - Kiểm tra lại chữ ký (Signature).
     * - Cập nhật Payment thành SUCCESS.
     * - Cập nhật Booking thành PAID.
     */
    IpnResponse processIpn(HttpServletRequest request);
}
