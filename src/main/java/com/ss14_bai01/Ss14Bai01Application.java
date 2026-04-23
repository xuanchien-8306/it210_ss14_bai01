package com.ss14_bai01;

import com.ss14_bai01.model.Order;
import com.ss14_bai01.model.Wallet;
import com.ss14_bai01.repository.OrderRepository;
import com.ss14_bai01.repository.WalletRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Ss14Bai01Application {

    public static void main(String[] args) {
        SpringApplication.run(Ss14Bai01Application.class, args);
    }

    @Bean
    public CommandLineRunner initData(OrderRepository orderRepo, WalletRepository walletRepo) {
        return args -> {
            orderRepo.deleteAll();
            walletRepo.deleteAll();

            orderRepo.save(new Order(null, "PENDING"));
            walletRepo.save(new Wallet(null, 500.0));

            System.out.println("Đã khởi tạo dữ liệu mẫu thành công! Hãy truy cập http://localhost:8081");
        };
    }
}