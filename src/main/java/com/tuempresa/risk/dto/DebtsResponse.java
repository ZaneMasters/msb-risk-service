package com.tuempresa.risk.dto;

import java.util.List;

public record DebtsResponse(String cedula, List<DebtDto> debts) {
}
