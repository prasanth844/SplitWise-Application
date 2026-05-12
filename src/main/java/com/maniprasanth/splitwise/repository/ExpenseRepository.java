package com.maniprasanth.splitwise.repository;

import com.maniprasanth.splitwise.model.Expense;
import com.maniprasanth.splitwise.model.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense,Integer> {
    List<Expense> findByGroup(Group group);
}

