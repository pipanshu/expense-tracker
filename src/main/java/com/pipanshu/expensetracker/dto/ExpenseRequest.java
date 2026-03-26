package com.pipanshu.expensetracker.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ExpenseRequest {
    private String title;
    private BigDecimal amount;
    private LocalDate date;
    private String category;
    private String description;
    private Long userId;
}
