package com.maniprasanth.splitwise.repository;

import com.maniprasanth.splitwise.model.Balance;
import com.maniprasanth.splitwise.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BalanceRepository extends JpaRepository<Balance,Integer> {
    Optional<Balance> findByPayingUserAndReceivingUser(
            User payingUser,
            User receivingUser
    );
}
