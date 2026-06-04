package org.example;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ProcessadorDeDados {

    private String diretorioBase;
    private List<String> logErros;

    public ProcessadorDeDados(String diretorioBase) {
        this.diretorioBase = diretorioBase;
        this.logErros = new ArrayList<>();
    }

    public List<String> processarArquivos(List<String> nomesArquivos) {
        List<String> arquivosLidos = new ArrayList<>();

        for (String nome : nomesArquivos) {
            if (nome.isEmpty()) {
                registrarErro("Nome de arquivo vazio.");
                continue;
            }

            try {
                File arquivo = new File(diretorioBase, nome);
                
                if (arquivo.exists() && arquivo.isFile()) {
                    arquivosLidos.add(arquivo.getName());
                } else {
                    registrarErro("Arquivo não encontrado: " + nome);
                }
            } catch (Exception e) {
                registrarErro("Erro ao processar arquivo.");
            }
        }

        return arquivosLidos;
    }

    public List<String> filtrarNomesValidos(List<String> nomes) {
        List<String> validos = new ArrayList<>();
        
        for (String n : nomes) {
            if (n.endsWith(".txt")) {
                validos.add(n);
            }
        }
        
        return validos;
    }

    private void registrarErro(String erro) {
        this.logErros.add(erro);
        System.out.println("[ERRO] " + erro);
    }

    public int getQuantidadeErros() {
        return this.logErros.size();
    }
}