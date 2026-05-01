package com.tuempresa.risk.dto;

import java.math.BigDecimal;

public record DebtDto(String entityName, BigDecimal totalAmount, BigDecimal monthlyPayment) {
}
