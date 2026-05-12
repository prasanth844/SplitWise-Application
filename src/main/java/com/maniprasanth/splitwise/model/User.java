package com.maniprasanth.splitwise.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
@Entity
@Table(name = "users")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String email;

    @ManyToMany(mappedBy = "users")
    private List<Group> groups;

    @OneToMany(mappedBy = "paidBy")
    private List<Expense> expenses;

    @OneToMany(mappedBy = "receivingUser")
    private List<Balance> receivingBalances;

    @OneToMany(mappedBy = "payingUser")
    private List<Balance> payingBalances;
}
