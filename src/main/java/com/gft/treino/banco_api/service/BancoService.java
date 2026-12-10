package com.gft.treino.banco_api.service;

import com.gft.treino.banco_api.model.ContaCorrente;
import com.gft.treino.banco_api.repository.ContaCorrenteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class BancoService {

    private final ContaCorrenteRepository repository;

    public BancoService(ContaCorrenteRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ContaCorrente abrirConta(String numeroConta, String titular) {
        if (repository.findByNumeroConta(numeroConta).isPresent()) {
            throw new IllegalArgumentException("Conta já cadastrada: " + numeroConta);
        }
        ContaCorrente novaConta = new ContaCorrente(numeroConta, titular);
        return repository.save(novaConta);
    }

    public ContaCorrente buscarConta(String numeroConta) {
        return repository.findByNumeroConta(numeroConta)
                .orElseThrow(() -> new IllegalArgumentException("Conta não encontrada: " + numeroConta));
    }

    @Transactional
    public ContaCorrente depositar(String numeroConta, BigDecimal valor) {
        ContaCorrente conta = buscarConta(numeroConta);
        conta.depositar(valor);
        return repository.save(conta);
    }

    @Transactional
    public void transferir(String numeroOrigem, String numeroDestino, BigDecimal valor) {
        if (numeroOrigem.equals(numeroDestino)) {
            throw new IllegalArgumentException("Não é possível transferir para a mesma conta.");
        }
        ContaCorrente origem = buscarConta(numeroOrigem);
        ContaCorrente destino = buscarConta(numeroDestino);

        origem.sacar(valor);
        destino.depositar(valor);

        repository.save(origem);
        repository.save(destino);
    }
}