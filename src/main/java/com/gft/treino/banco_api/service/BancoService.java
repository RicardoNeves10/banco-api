package com.gft.treino.banco_api.service;

import com.gft.treino.banco_api.model.ContaCorrente;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class BancoService {
    private final Map<String, ContaCorrente> contas = new HashMap<>();

    public ContaCorrente abrirConta(String numeroConta, String titular) {
        if (contas.containsKey(numeroConta)) {
            throw new IllegalArgumentException("Conta já cadastrada: " + numeroConta);
        }
        ContaCorrente novaConta = new ContaCorrente(numeroConta, titular);
        contas.put(numeroConta, novaConta);
        return novaConta;
    }

    public ContaCorrente buscarConta(String numeroConta) {
        ContaCorrente conta = contas.get(numeroConta);
        if (conta == null) {
            throw new IllegalArgumentException("Conta não encontrada: " + numeroConta);
        }
        return conta;
    }

    public ContaCorrente depositar(String numeroConta, BigDecimal valor) {
        ContaCorrente conta = buscarConta(numeroConta);
        conta.depositar(valor);
        return conta;
    }

    public void transferir(String numeroOrigem, String numeroDestino, BigDecimal valor) {
        if (numeroOrigem.equals(numeroDestino)) {
            throw new IllegalArgumentException("Não é possível transferir para a mesma conta.");
        }
        ContaCorrente origem = buscarConta(numeroOrigem);
        ContaCorrente destino = buscarConta(numeroDestino);

        origem.sacar(valor);
        destino.depositar(valor);
    }
}