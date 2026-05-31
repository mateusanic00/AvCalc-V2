package main;

import java.text.Normalizer;
import java.util.HashMap;
import java.util.Map;

public class Sistema {
    private Map<String, Materia> materias;

    public Sistema () {
        materias = new HashMap<>();
    }

    public Map<String, Materia> getMaterias() {
        return materias;
    }

    public String normalizar(String texto){
        texto = texto.toLowerCase();
        texto = Normalizer.normalize(texto, Normalizer.Form.NFD);
        texto = texto.replaceAll("[^\\p{ASCII}]", "");
        return texto;
    }

    public boolean existeMateria (String nome) {
        String normalizada = normalizar(nome);
        if (materias.containsKey(normalizada)) {
            return true;
        }
        return false;
    }

    public void adicionarMateria(String nome) {
        String normalizada  = normalizar(nome);
        if (!existeMateria(normalizada)) {
            materias.put(normalizada, new Materia(normalizada));
        }
    }

    public boolean removerMateria (String nome) {
        String normalizada = normalizar(nome);

        if (materias.containsKey(normalizada)) {
            materias.remove(normalizada);
            return true;
        } return false;
    }

    public Materia getMateria (String nome) {
        String normalizada = normalizar(nome);

        Materia materia = materias.get(normalizada);

        return materia;
    }

}
