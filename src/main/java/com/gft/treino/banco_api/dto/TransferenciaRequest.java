package com.gft.treino.banco_api.dto;

import java.math.BigDecimal;

public record TransferenciaRequest(String numeroOrigem, String numeroDestino, BigDecimal valor) {
}