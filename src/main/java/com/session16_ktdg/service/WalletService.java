package com.session16_ktdg.service;


import com.session16_ktdg.model.Wallet;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import com.session16_ktdg.repository.WalletRepository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class WalletService {

    // giả sử đã inject repository

    @Transactional(rollbackFor = Exception.class)
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount) {

        //  Lấy ví A
        SimpleJpaRepository walletRepository = null;
        Wallet fromWallet = (Wallet) walletRepository.findById(fromWalletId).orElseThrow();

        //  Trừ tiền
        fromWallet.setBalance(fromWallet.getBalance().subtract(amount));

        walletRepository.save(fromWallet);

        //  Giả lập lỗi
        if (true) {
            throw new RuntimeException("Lỗi giao dịch!");
        }

        //  Lấy ví B
        Wallet toWallet = (Wallet) walletRepository.findById(toWalletId).orElseThrow();

        //  Cộng tiền
        toWallet.setBalance(toWallet.getBalance().add(amount));

        walletRepository.save(toWallet);
    }

    // Luôn tạo transaction mới
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        // giả mã lưu log
        System.out.println("LOG: " + message);
    }
}