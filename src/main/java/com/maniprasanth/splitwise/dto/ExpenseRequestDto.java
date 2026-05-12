package com.maniprasanth.splitwise.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExpenseRequestDto {
    private String name;
    private BigDecimal amount;
    private Integer userId;
}
