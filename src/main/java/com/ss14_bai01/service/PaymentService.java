package com.ss14_bai01.service;


import com.ss14_bai01.model.Order;
import com.ss14_bai01.model.Wallet;
import com.ss14_bai01.repository.OrderRepository;
import com.ss14_bai01.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private WalletRepository walletRepository;

    // Phép màu nằm ở Annotation này
    @Transactional
    public void processPayment(Long orderId, Long walletId, double totalAmount, boolean simulateError) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng!"));
        order.setStatus("PAID");
        orderRepository.save(order);
        System.out.println("[Logic] Đã cập nhật trạng thái đơn hàng thành PAID...");

        if (simulateError) {
            System.out.println("[Lỗi] BÙM! Mất kết nối cổng thanh toán!");
            throw new RuntimeException("Giao dịch thất bại do lỗi hệ thống!");
        }

        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ví!"));
        if (wallet.getBalance() < totalAmount) {
            throw new RuntimeException("Số dư không đủ!");
        }

        wallet.setBalance(wallet.getBalance() - totalAmount);
        walletRepository.save(wallet);
        System.out.println("[Logic] Đã trừ tiền trong ví...");
    }
}
