package com.accciojob.splitwise.repository;

import ch.qos.logback.core.pattern.color.BlackCompositeConverter;
import com.accciojob.splitwise.model.Balance;
import com.accciojob.splitwise.model.User;
import jakarta.persistence.criteria.CriteriaBuilder;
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
