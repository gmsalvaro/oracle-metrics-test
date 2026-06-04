package org.example;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Herança (DIT) e Interfaces para forçar métricas de arquitetura
public class ProcessadorTransacaoComplexa extends Thread implements Serializable, Cloneable {

    // Mistura de Modificadores para métricas de Fields
    public static final int MAX_RETENTATIVAS = 3;
    private String idProcessador;
    protected List<Double> valores;
    public boolean statusAtivo;
    transient private Map<String, Integer> cacheResultados;

    // Inner Class (Ativa a métrica inner_classes_qty)
    private class ValidadorInterno {
        public boolean validar(Double valor) {
            return valor != null && valor > 0;
        }
    }

    public ProcessadorTransacaoComplexa(String id) {
        this.idProcessador = id;
        this.valores = new ArrayList<>();
        this.cacheResultados = new HashMap<>();
        this.statusAtivo = true;
    }

    // Ativa Lambdas, Classes Anônimas e Invocação Estática (NOSI)
    public synchronized List<Double> processarLote(List<Double> entrada) {
        
        // Métrica: lambdas_qty = 2
        List<Double> filtrados = entrada.stream()
                .filter(v -> v != null && v > 0)
                .map(v -> Math.pow(v, 2)) // Métrica NOSI (Math.pow)
                .collect(Collectors.toList());

        // Métrica: anonymous_classes_qty = 1
        Collections.sort(filtrados, new Comparator<Double>() {
            @Override
            public int compare(Double d1, Double d2) {
                return d2.compareTo(d1); // Decrescente
            }
        });

        this.valores.addAll(filtrados);
        return filtrados;
    }

    // Ativa Max Nested Blocks, Try/Catch, Multi-Returns, Loops e Math
    public int analisarProfundamente() {
        int processados = 0;

        if (statusAtivo) {                                        // Nível 1
            for (Double v : valores) {                            // Nível 2
                try {
                    if (v > 100.0) {                              // Nível 3
                        while (processados < MAX_RETENTATIVAS) {  // Nível 4
                            if (v % 2 == 0) {                     // Nível 5 (Max Nested Blocks = 5)
                                processados++;
                                System.out.println("Processando valor par."); // NOSI
                                break;
                            }
                        }
                    } else if (v == 50.0) {
                       return -1; // Métrica: return_qty (Múltiplos retornos)
                    }
                } catch (Exception e) {
                    System.err.println("Erro na analise");
                    return -2;
                }
            }
        }
        return processados;
    }

    // Força Falta de Coesão (LCOM) - Não usa os atributos principais
    public void limparCache() {
        if (this.cacheResultados != null) {
            this.cacheResultados.clear();
        }
    }
    
    // Método com modificadores mistos e tipos da API estendida
    protected final BigDecimal calcularTaxa(double base) {
        return BigDecimal.valueOf(base).multiply(new BigDecimal("0.05"));
    }
}