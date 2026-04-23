package com.ss14_bai01.controller;

import com.ss14_bai01.model.Order;
import com.ss14_bai01.model.Wallet;
import com.ss14_bai01.repository.OrderRepository;
import com.ss14_bai01.repository.WalletRepository;
import com.ss14_bai01.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PaymentController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private PaymentService paymentService;

    @GetMapping("/")
    public String showHomePage(Model model) {
        Order order = orderRepository.findAll().stream().findFirst().orElse(new Order(null, "Không tìm thấy"));
        Wallet wallet = walletRepository.findAll().stream().findFirst().orElse(new Wallet(null, 0.0));

        model.addAttribute("order", order);
        model.addAttribute("wallet", wallet);
        return "index";
    }

    @PostMapping("/pay")
    public String processPayment(@RequestParam boolean simulateError, RedirectAttributes redirectAttributes) {
        try {
            Long orderId = orderRepository.findAll().get(0).getId();
            Long walletId = walletRepository.findAll().get(0).getId();

            paymentService.processPayment(orderId, walletId, 200.0, simulateError);

            redirectAttributes.addFlashAttribute("successMessage", "Thanh toán thành công! Trạng thái đã đổi và tiền đã bị trừ.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Giao dịch thất bại (ĐÃ ROLLBACK): " + e.getMessage());
        }

        return "redirect:/";
    }
}