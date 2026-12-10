package com.gft.treino.banco_api.model;


        import jakarta.persistence.ElementCollection;
        import jakarta.persistence.Entity;
        import jakarta.persistence.Id;

        import java.math.BigDecimal;
        import java.util.ArrayList;
        import java.util.Collections;
        import java.util.List;
        @Entity


public class ContaCorrente {
            @Id
            @jakarta.persistence.GeneratedValue

                    (strategy = jakarta.persistence.GenerationType.IDENTITY)
            private Long id;

            private String numeroConta;
            private String titular;
            private BigDecimal saldo;

            @ElementCollection
            private List<String> extrato = new ArrayList<>();

            protected ContaCorrente() {
            }

            public ContaCorrente(String numeroConta, String titular) {
                if (numeroConta == null || numeroConta.isBlank()) {
                    throw new IllegalArgumentException("Número da conta é obrigatório.");
                }
                if (titular == null || titular.isBlank()) {
                    throw new IllegalArgumentException("Titular é obrigatório.");
                }
                this.numeroConta = numeroConta;
                this.titular = titular;
                this.saldo = BigDecimal.ZERO;
                this.extrato = new ArrayList<>();
                this.extrato.add("Conta criada com saldo R$ 0.00");
            }



    public void depositar(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor de depósito deve ser maior que zero.");
        }
        this.saldo = this.saldo.add(valor);
        this.extrato.add("Depósito: +R$ " + valor);
    }

    public void sacar(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor de saque deve ser maior que zero.");
        }
        if (this.saldo.compareTo(valor) < 0) {
            throw new IllegalArgumentException("Saldo insuficiente para saque.");
        }
        this.saldo = this.saldo.subtract(valor);
        this.extrato.add("Saque: -R$ " + valor);
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public String getTitular() {
        return titular;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public List<String> getExtrato() {
        return Collections.unmodifiableList(extrato);
    }
}
