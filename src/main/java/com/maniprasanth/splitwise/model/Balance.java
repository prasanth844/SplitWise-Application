package com.maniprasanth.splitwise.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(
        uniqueConstraints = @UniqueConstraint(columnNames = {"receiving_user_by_id", "paying_user_by_id"})
)
public class Balance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private BigDecimal amount;

    @ManyToOne
    @JoinColumn(name = "receiving_user_by_id")
    private User receivingUser;

    @ManyToOne
    @JoinColumn(name = "paying_user_by_id")
    private User payingUser;
}
