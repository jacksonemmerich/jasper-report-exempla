package com.soffytec.jasper_report.service;

import model.Produto;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RelatorioService {

    public byte[] gerarRelatorioProdutos(List<Produto> produtos) throws JRException {
        // Carregar template .jrxml
        InputStream stream = getClass().getResourceAsStream("/reports/produtos.jrxml");

        // Compilar o template
        JasperReport report = JasperCompileManager.compileReport(stream);

        // Preencher dados
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(produtos);

        Map<String, Object> parametros = new HashMap<>();
        parametros.put("criadoPor", "Spring Boot + JasperReports");

        JasperPrint print = JasperFillManager.fillReport(report, parametros, dataSource);

        // Exportar para PDF
        return JasperExportManager.exportReportToPdf(print);
    }
}
