package com.gft.treino.banco_api.controller;

import com.gft.treino.banco_api.dto.AbrirContaRequest;
import com.gft.treino.banco_api.dto.TransferenciaRequest;
import com.gft.treino.banco_api.dto.ValorRequest;
import com.gft.treino.banco_api.model.ContaCorrente;
import com.gft.treino.banco_api.service.BancoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/contas")
public class BancoController {

    private final BancoService bancoService;

    public BancoController(BancoService bancoService) {
        this.bancoService = bancoService;
    }

    @PostMapping
    public ResponseEntity<ContaCorrente> abrirConta(@RequestBody AbrirContaRequest request) {
        ContaCorrente novaConta = bancoService.abrirConta(request.numeroConta(), request.titular());
        return ResponseEntity.status(HttpStatus.CREATED).body(novaConta);
    }

    @GetMapping("/{numeroConta}")
    public ResponseEntity<ContaCorrente> consultarConta(@PathVariable String numeroConta) {
        return ResponseEntity.ok(bancoService.buscarConta(numeroConta));
    }

    @PostMapping("/{numeroConta}/depositar")
    public ResponseEntity<ContaCorrente> depositar(@PathVariable String numeroConta, @RequestBody ValorRequest request) {
        ContaCorrente contaAtualizada = bancoService.depositar(numeroConta, request.valor());
        return ResponseEntity.ok(contaAtualizada);
    }

    @PostMapping("/transferir")
    public ResponseEntity<Object> transferir(@RequestBody TransferenciaRequest request) {
        bancoService.transferir(request.numeroOrigem(), request.numeroDestino(), request.valor());
        return ResponseEntity.ok(Map.of("mensagem", "Transferência realizada com sucesso!"));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Object> tratarErroNegocio(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(Map.of("erro", ex.getMessage()));
    }
}