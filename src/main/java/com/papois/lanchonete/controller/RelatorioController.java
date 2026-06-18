package com.papois.lanchonete.controller;

import com.papois.lanchonete.dto.RelatorioVendasDTO;
import com.papois.lanchonete.service.RelatorioService;
import com.papois.lanchonete.view.RelatorioVendasView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

/**
 * Controller - expõe RF05 (Gerar relatórios de vendas) via API REST.
 * Ex.: GET /api/relatorios/vendas?inicio=2026-06-01&fim=2026-06-18
 */
@RestController
@RequestMapping("/api/relatorios")
public class RelatorioController {

    private final RelatorioService relatorioService;

    @Autowired
    public RelatorioController(RelatorioService relatorioService) {
        this.relatorioService = relatorioService;
    }

    @GetMapping("/vendas")
    public ResponseEntity<RelatorioVendasDTO> gerarRelatorio(
            @RequestParam("inicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam("fim") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim) {
        return ResponseEntity.ok(relatorioService.gerarRelatorioVendas(inicio, fim));
    }

    @GetMapping(value = "/vendas/texto", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> gerarRelatorioTexto(
            @RequestParam("inicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam("fim") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim) {
        RelatorioVendasDTO relatorio = relatorioService.gerarRelatorioVendas(inicio, fim);
        return ResponseEntity.ok(RelatorioVendasView.formatar(relatorio));
    }
}
