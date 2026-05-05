package com.session16_ktdg.repository;

import com.session16_ktdg.model.TransactionHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface WalletRepository
        extends JpaRepository<TransactionHistory, Long> {


    Page<TransactionHistory> findByWalletId(Long walletId, Pageable pageable);


    @Query("SELECT t FROM TransactionHistory t WHERE t.amount > :amount")
    List<TransactionHistory> findLargeTransactions(BigDecimal amount);
}