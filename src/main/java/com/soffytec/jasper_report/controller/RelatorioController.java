package com.soffytec.jasper_report.controller;

import com.soffytec.jasper_report.service.RelatorioService;
import lombok.RequiredArgsConstructor;
import model.Produto;
import net.sf.jasperreports.engine.JRException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class RelatorioController {

    private final RelatorioService relatorioService;

    @GetMapping("/relatorio/produtos")
    public ResponseEntity<byte[]> gerarRelatorio() throws JRException {
        List<Produto> produtos = Arrays.asList(
                new Produto("Notebook", 3500.00),
                new Produto("Mouse", 150.00),
                new Produto("Teclado", 200.00)
        );

        byte[] pdf = relatorioService.gerarRelatorioProdutos(produtos);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=relatorio_produtos.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}