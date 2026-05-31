package main;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class Salvar {

    private Path pastaData;

    public Salvar() {
        String base = System.getProperty("user.home");
        pastaData = Path.of(base, "Av-CalcV2", "data");
        try {
            Files.createDirectories(pastaData);
        } catch (IOException e) {}
    }

    private Path getArquivo(int trimestre) {
        return pastaData.resolve("dados_t" + trimestre + ".txt");
    }

    public void salvar(Sistema sistema, int trimestre) {
        List<String> lista = new ArrayList<>();
        for (Materia m : sistema.getMaterias().values()) {
            String textoP1 = "";
            for (Double n : m.getP1()) {
                textoP1 = textoP1.isEmpty() ? String.valueOf(n) : textoP1 + ", " + n;
            }
            String textoP2 = "";
            for (Double n : m.getP2()) {
                textoP2 = textoP2.isEmpty() ? String.valueOf(n) : textoP2 + ", " + n;
            }
            lista.add(m.getNome() + "|" + textoP1 + "|" + textoP2);
        }
        Path arquivo = getArquivo(trimestre);
        Path temp = arquivo.resolveSibling("dados_t" + trimestre + ".txt.tmp");
        try {
            Files.write(temp, lista, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            Files.move(temp, arquivo, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {}
    }

    public void carregar(Sistema sistema, int trimestre) {
        Path arquivo = getArquivo(trimestre);
        if (!Files.exists(arquivo)) return;
        try {
            List<String> linhas = Files.readAllLines(arquivo);
            sistema.getMaterias().clear();
            for (String linha : linhas) {
                if (linha.isBlank()) continue;
                String[] partes = linha.split("\\|");
                String nome = partes[0];
                Materia materia = new Materia(nome);
                if (partes.length > 1 && !partes[1].isBlank()) {
                    for (String n : partes[1].split(",")) materia.addP1(Double.parseDouble(n.trim()));
                }
                if (partes.length > 2 && !partes[2].isBlank()) {
                    for (String n : partes[2].split(",")) materia.addP2(Double.parseDouble(n.trim()));
                }
                sistema.getMaterias().put(nome, materia);
            }
        } catch (IOException e) {}
    }
}