package main;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Materia {
    private String nome;

    private List<Double> p1 = new ArrayList<>();
    private List<Double> p2 = new ArrayList<>();

    public Materia(String nome){
        this.nome = nome;
    }
    public void addP1(Double nota){
        if (nota >= 0 && nota <= 10){
            p1.add(nota);
        }
    }
    public void addP2(Double nota){
        if (nota >= 0 && nota <= 10){
            p2.add(nota);
        }
    }
    public double mediaP1(){
        double soma = 0;
        for (Double nota: p1){
            soma += nota;
        }
        int quantidade = p1.size();

        if (quantidade == 0){
            return 0;
        }
        Double media = soma / quantidade;
        return media;

    }
    public Double mediaP2(){
        double somap2 = 0;
        for (Double nota: p2){
            somap2 += nota;
        }
        int quantidadep2 = p2.size();
        if (quantidadep2 == 0){
            return 0.0;
        }
        Double media = somap2 / quantidadep2;
        return media;
    }
    public Double mediaFinal(){
        Double mediaFinal = (mediaP1() * 1 + mediaP2() * 2) / 3;
        return mediaFinal;
    }
    public String listarP1(){
        if (p1.isEmpty()){
            return "Não há notas para mostrar.";
        }
        String resultado = "";

        for (int x = 0; x < p1.size(); x++){
            resultado += ((x + 1) + "- " + p1.get(x) + "\n");
        }
        return resultado;
    }

    public String listarP2(){
        if (p2.isEmpty()){
            return "Não há notas para mostrar.";
        }
        String resultado = "";

        for (int x = 0; x < p2.size(); x++) {
            resultado += (x + 1) + "- " + p2.get(x) + "\n";
        }
        return resultado;
    }

    public boolean removerP1PorIndice(int numero){
        int indiceReal = numero - 1;
        if (indiceReal >= p1.size() || indiceReal < 0){
            return false;
        }
        p1.remove(indiceReal);
        return true;
    }
    public boolean removerP2PorIndice(int numero){
        int indiceReal = numero -1;
        if (indiceReal >= p2.size() || indiceReal < 0){
            return false;
        }
        p2.remove(indiceReal);
        return true;
    }
    public boolean temNotasP1(){
        return !p1.isEmpty();
    }

    public Map<String, List<Double>> getAllgrades() {
        Map<String, List<Double>> notas = new LinkedHashMap<>();
        notas.put("P1", p1);
        notas.put("P2", p2);
        return notas;
    }

    public Double calcularRecuperacao(Double mediaNecessaria) {
        if (p2.isEmpty()) {
            return -1.0;
        }
        Double maisBaixa = p2.getFirst();
        for (Double nota: p2) {
            if (nota < maisBaixa) {
                maisBaixa = nota;
            }
        }
        Double novaMediaP2 = (mediaNecessaria * 3 - mediaP1()) / 2;
        double somap2 = 0;
        for (Double nota: p2){
            somap2 += nota;
        }
        Double notaNecessaria = novaMediaP2 * p2.size() - somap2 + maisBaixa;

        if (notaNecessaria > 10) {
            return 10.00;
        } else {
            return notaNecessaria;
        }

    }

    public Double calcularMetaP2 (Double mediaNecessaria) {
        if (!temNotasP1()) return -1.0;

        double notaNecessaria = (mediaNecessaria * 3 - mediaP1()) / 2;

        if (notaNecessaria > 10) return 10.0;
        if (notaNecessaria < 0) return 0.0;

        return notaNecessaria;

    }

    public Double calcularProximaP2(Double mediaNecessaria) {
        if (!temNotasP1()) return -1.0;

        double somaAtual = 0;
        for (Double nota : p2) somaAtual += nota;

        Double novaMediaP2 = (mediaNecessaria * 3 - mediaP1()) / 2;
        Double notaNecessaria = novaMediaP2 * (p2.size() + 1) - somaAtual;

        if (notaNecessaria > 10) return 10.0;
        if (notaNecessaria < 0) return 0.0;

        return notaNecessaria;
    }


    public boolean temNotasP2(){
        return !p2.isEmpty();
    }

    public List<Double> getP1() {
        return p1;
    }
    public List<Double> getP2() {
        return p2;
    }
    public String getNome() {
        return nome;
    }

}
