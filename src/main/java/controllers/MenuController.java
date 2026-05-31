package controllers;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import main.Materia;
import main.Salvar;
import main.Sistema;

public class MenuController {

    @FXML private VBox painelCentral;
    @FXML private VBox painelDireito;
    @FXML private Button btnMaterias;
    @FXML private Button btnNotas;
    @FXML private Button btnSimulador;
    @FXML private Button btnRecuperacao;

    private Sistema[] sistemas = {new Sistema(), new Sistema(), new Sistema()};
    private Salvar salvar = new Salvar();
    private Materia materiaSelecionada = null;
    private int trimestreAtual = 0;
    private String abaAtual = "materias";

    @FXML
    public void initialize() {
        salvar.carregar(sistemas[0], 1);
        salvar.carregar(sistemas[1], 2);
        salvar.carregar(sistemas[2], 3);
        mostrarMaterias();
    }

    private Sistema getSistema() {
        return sistemas[trimestreAtual];
    }

    private HBox criarSeletorTrimestre() {
        HBox seletor = new HBox(6);
        seletor.setAlignment(Pos.CENTER_LEFT);
        for (int i = 0; i < 3; i++) {
            final int t = i;
            Button btn = new Button((i + 1) + "º Tri");
            btn.setStyle(t == trimestreAtual
                    ? "-fx-background-color: #e03030; -fx-text-fill: #ffffff; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 5 12; -fx-cursor: hand; -fx-font-size: 12px;"
                    : "-fx-background-color: #1a1a1a; -fx-text-fill: #888888; -fx-background-radius: 6; -fx-padding: 5 12; -fx-cursor: hand; -fx-font-size: 12px; -fx-border-color: #2a2a2a; -fx-border-width: 1; -fx-border-radius: 6;");
            btn.setOnAction(e -> { trimestreAtual = t; materiaSelecionada = null; mostrarMaterias(); });
            seletor.getChildren().add(btn);
        }
        return seletor;
    }

    private HBox criarSeletorTrimestreNotas() {
        HBox seletor = new HBox(6);
        seletor.setAlignment(Pos.CENTER_LEFT);
        for (int i = 0; i < 3; i++) {
            final int t = i;
            Button btn = new Button((i + 1) + "º Tri");
            btn.setStyle(t == trimestreAtual
                    ? "-fx-background-color: #e03030; -fx-text-fill: #ffffff; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 5 12; -fx-cursor: hand; -fx-font-size: 12px;"
                    : "-fx-background-color: #1a1a1a; -fx-text-fill: #888888; -fx-background-radius: 6; -fx-padding: 5 12; -fx-cursor: hand; -fx-font-size: 12px; -fx-border-color: #2a2a2a; -fx-border-width: 1; -fx-border-radius: 6;");
            btn.setOnAction(e -> { trimestreAtual = t; mostrarNotas(); });
            seletor.getChildren().add(btn);
        }
        return seletor;
    }

    private HBox criarSeletorTrimestreSimulador() {
        HBox seletor = new HBox(6);
        seletor.setAlignment(Pos.CENTER_LEFT);
        for (int i = 0; i < 3; i++) {
            final int t = i;
            Button btn = new Button((i + 1) + "º Tri");
            btn.setStyle(t == trimestreAtual
                    ? "-fx-background-color: #e03030; -fx-text-fill: #ffffff; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 5 12; -fx-cursor: hand; -fx-font-size: 12px;"
                    : "-fx-background-color: #1a1a1a; -fx-text-fill: #888888; -fx-background-radius: 6; -fx-padding: 5 12; -fx-cursor: hand; -fx-font-size: 12px; -fx-border-color: #2a2a2a; -fx-border-width: 1; -fx-border-radius: 6;");
            btn.setOnAction(e -> { trimestreAtual = t; mostrarSimulador(); });
            seletor.getChildren().add(btn);
        }
        return seletor;
    }

    private HBox criarSeletorTrimestreRecuperacao() {
        HBox seletor = new HBox(6);
        seletor.setAlignment(Pos.CENTER_LEFT);
        for (int i = 0; i < 3; i++) {
            final int t = i;
            Button btn = new Button((i + 1) + "º Tri");
            btn.setStyle(t == trimestreAtual
                    ? "-fx-background-color: #e03030; -fx-text-fill: #ffffff; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 5 12; -fx-cursor: hand; -fx-font-size: 12px;"
                    : "-fx-background-color: #1a1a1a; -fx-text-fill: #888888; -fx-background-radius: 6; -fx-padding: 5 12; -fx-cursor: hand; -fx-font-size: 12px; -fx-border-color: #2a2a2a; -fx-border-width: 1; -fx-border-radius: 6;");
            btn.setOnAction(e -> { trimestreAtual = t; mostrarRecuperacao(); });
            seletor.getChildren().add(btn);
        }
        return seletor;
    }

    // ===================== MATERIAS =====================

    @FXML
    public void mostrarMaterias() {
        abaAtual = "materias";
        setAtivo(btnMaterias);
        painelCentral.getChildren().clear();
        painelDireito.getChildren().clear();

        Label titulo = new Label("MATÉRIAS SALVAS");
        titulo.getStyleClass().add("titulo-painel");

        HBox seletor = criarSeletorTrimestre();

        TextField campo = new TextField();
        campo.setPromptText("Nome da matéria...");
        campo.getStyleClass().add("campo-texto");
        campo.setMaxWidth(Double.MAX_VALUE);

        Button btnAdicionar = new Button("Adicionar");
        btnAdicionar.getStyleClass().add("botao-primario");
        btnAdicionar.setOnAction(e -> {
            String nome = campo.getText().trim();
            if (!nome.isEmpty()) {
                getSistema().adicionarMateria(nome);
                salvar.salvar(getSistema(), trimestreAtual + 1);
                campo.clear();
                mostrarMaterias();
            }
        });

        HBox inputBox = new HBox(8, campo, btnAdicionar);
        HBox.setHgrow(campo, Priority.ALWAYS);

        VBox lista = new VBox(6);
        for (Materia m : getSistema().getMaterias().values()) {
            lista.getChildren().add(criarCardMateria(m));
        }

        if (getSistema().getMaterias().isEmpty()) {
            Label vazio = new Label("Nenhuma matéria neste trimestre.");
            vazio.getStyleClass().add("subtitulo");
            lista.getChildren().add(vazio);
        }

        ScrollPane scroll = new ScrollPane(lista);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        VBox.setVgrow(scroll, Priority.ALWAYS);

        painelCentral.getChildren().addAll(titulo, seletor, inputBox, scroll);

        if (materiaSelecionada != null) {
            mostrarDetalheMateria(materiaSelecionada);
        } else {
            Label hint = new Label("← Selecione uma matéria");
            hint.getStyleClass().add("subtitulo");
            hint.setStyle("-fx-padding: 20 0 0 0;");
            painelDireito.getChildren().add(hint);
        }
    }

    private HBox criarCardMateria(Materia m) {
        HBox card = new HBox(12);
        card.setAlignment(Pos.CENTER_LEFT);
        boolean selecionado = materiaSelecionada != null && materiaSelecionada.getNome().equals(m.getNome());
        card.getStyleClass().add(selecionado ? "card-materia-selecionado" : "card-materia");

        Label nome = new Label(m.getNome().toUpperCase());
        nome.getStyleClass().add("nome-materia");
        HBox.setHgrow(nome, Priority.ALWAYS);

        Label status = new Label();
        if (!m.temNotasP1() && !m.temNotasP2()) {
            status.setText("SEM NOTAS");
            status.getStyleClass().add("status-incompleto");
        } else if (m.mediaFinal() >= 7.0) {
            status.setText("APROVADO");
            status.getStyleClass().add("status-aprovado");
        } else {
            status.setText("RISCO");
            status.getStyleClass().add("status-risco");
        }

        card.getChildren().addAll(nome, status);
        card.setOnMouseClicked(e -> {
            materiaSelecionada = m;
            mostrarMaterias();
        });

        return card;
    }

    private void mostrarDetalheMateria(Materia m) {
        painelDireito.getChildren().clear();

        Label tituloDetalhes = new Label("DETALHES — " + m.getNome().toUpperCase());
        tituloDetalhes.getStyleClass().add("titulo-vermelho");
        tituloDetalhes.setWrapText(true);

        VBox medias = new VBox(0);
        medias.getStyleClass().add("card-materia");
        medias.getChildren().addAll(
                criarLinha("Média P1", m.temNotasP1() ? String.format("%.1f", m.mediaP1()) : "-", false),
                criarLinha("Média P2", m.temNotasP2() ? String.format("%.1f", m.mediaP2()) : "-", false),
                criarLinha("Média Final", m.temNotasP1() ? String.format("%.1f", m.mediaFinal()) : "-", true),
                criarLinha("Status", !m.temNotasP1() && !m.temNotasP2() ? "Sem notas" : m.mediaFinal() >= 7.0 ? "Aprovado" : "Em risco", m.mediaFinal() >= 7.0)
        );

        VBox boxP1 = criarBoxNotas("NOTAS P1", m.listarP1(), m.temNotasP1(), m, true);
        VBox boxP2 = criarBoxNotas("NOTAS P2", m.listarP2(), m.temNotasP2(), m, false);

        Button btnAddNota = new Button("+ ADICIONAR NOTA");
        btnAddNota.getStyleClass().add("botao-primario");
        btnAddNota.setMaxWidth(Double.MAX_VALUE);
        btnAddNota.setOnAction(e -> mostrarFormularioNota(m));

        Button btnRemover = new Button("REMOVER MATÉRIA");
        btnRemover.getStyleClass().add("botao-vermelho");
        btnRemover.setMaxWidth(Double.MAX_VALUE);
        btnRemover.setOnAction(e -> {
            getSistema().removerMateria(m.getNome());
            salvar.salvar(getSistema(), trimestreAtual + 1);
            materiaSelecionada = null;
            mostrarMaterias();
        });

        VBox conteudo = new VBox(10, tituloDetalhes, medias, boxP1, boxP2, btnAddNota, btnRemover);
        ScrollPane scroll = new ScrollPane(conteudo);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        VBox.setVgrow(scroll, Priority.ALWAYS);

        painelDireito.getChildren().add(scroll);
    }

    private void mostrarFormularioNota(Materia m) {
        painelDireito.getChildren().clear();

        Label titulo = new Label("ADICIONAR NOTA");
        titulo.getStyleClass().add("titulo-vermelho");

        Label subtitulo = new Label(m.getNome().toUpperCase());
        subtitulo.getStyleClass().add("subtitulo");

        TextField campoNota = new TextField();
        campoNota.setPromptText("Digite a nota (0-10)");
        campoNota.getStyleClass().add("campo-texto");
        campoNota.setMaxWidth(Double.MAX_VALUE);

        Button addP1 = new Button("+ ADICIONAR COMO P1");
        addP1.getStyleClass().add("botao-primario");
        addP1.setMaxWidth(Double.MAX_VALUE);
        addP1.setOnAction(e -> {
            try {
                double nota = Double.parseDouble(campoNota.getText().replace(",", "."));
                m.addP1(nota);
                salvar.salvar(getSistema(), trimestreAtual + 1);
                materiaSelecionada = m;
                mostrarMaterias();
            } catch (NumberFormatException ex) {}
        });

        Button addP2 = new Button("+ ADICIONAR COMO P2");
        addP2.getStyleClass().add("botao-primario");
        addP2.setMaxWidth(Double.MAX_VALUE);
        addP2.setOnAction(e -> {
            try {
                double nota = Double.parseDouble(campoNota.getText().replace(",", "."));
                m.addP2(nota);
                salvar.salvar(getSistema(), trimestreAtual + 1);
                materiaSelecionada = m;
                mostrarMaterias();
            } catch (NumberFormatException ex) {}
        });

        Button voltar = new Button("← VOLTAR");
        voltar.getStyleClass().add("botao-vermelho");
        voltar.setMaxWidth(Double.MAX_VALUE);
        voltar.setOnAction(e -> mostrarDetalheMateria(m));

        painelDireito.getChildren().addAll(titulo, subtitulo, campoNota, addP1, addP2, voltar);
    }

    // ===================== NOTAS =====================

    @FXML
    public void mostrarNotas() {
        abaAtual = "notas";
        setAtivo(btnNotas);
        painelCentral.getChildren().clear();
        painelDireito.getChildren().clear();

        Label titulo = new Label("NOTAS");
        titulo.getStyleClass().add("titulo-painel");

        HBox seletor = criarSeletorTrimestreNotas();

        if (getSistema().getMaterias().isEmpty()) {
            Label vazio = new Label("Nenhuma matéria neste trimestre.");
            vazio.getStyleClass().add("subtitulo");
            painelCentral.getChildren().addAll(titulo, seletor, vazio);
            return;
        }

        VBox lista = new VBox(10);
        for (Materia m : getSistema().getMaterias().values()) {
            VBox card = new VBox(10);
            card.getStyleClass().add("card-materia");
            card.setOnMouseClicked(e -> mostrarDetalheNotasDireito(m));

            Label nome = new Label(m.getNome().toUpperCase());
            nome.getStyleClass().add("nome-materia");

            Label lblP1 = new Label("NOTAS P1");
            lblP1.getStyleClass().add("titulo-vermelho");
            lblP1.setStyle("-fx-font-size: 11px;");

            VBox p1Box = new VBox(6);
            if (m.temNotasP1()) {
                for (String nota : m.listarP1().split("\n")) {
                    if (!nota.isBlank()) {
                        Label l = new Label(nota);
                        l.getStyleClass().add("detalhe-valor");
                        p1Box.getChildren().add(l);
                    }
                }
            } else {
                Label s = new Label("Sem notas");
                s.getStyleClass().add("subtitulo");
                p1Box.getChildren().add(s);
            }

            Label lblP2 = new Label("NOTAS P2");
            lblP2.getStyleClass().add("titulo-vermelho");
            lblP2.setStyle("-fx-font-size: 11px;");

            VBox p2Box = new VBox(6);
            if (m.temNotasP2()) {
                for (String nota : m.listarP2().split("\n")) {
                    if (!nota.isBlank()) {
                        Label l = new Label(nota);
                        l.getStyleClass().add("detalhe-valor");
                        p2Box.getChildren().add(l);
                    }
                }
            } else {
                Label s = new Label("Sem notas");
                s.getStyleClass().add("subtitulo");
                p2Box.getChildren().add(s);
            }

            card.getChildren().addAll(nome, lblP1, p1Box, lblP2, p2Box);
            lista.getChildren().add(card);
        }

        ScrollPane scroll = new ScrollPane(lista);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        VBox.setVgrow(scroll, Priority.ALWAYS);
        painelCentral.getChildren().addAll(titulo, seletor, scroll);

        Label hint = new Label("← Clique numa matéria para gerenciar");
        hint.getStyleClass().add("subtitulo");
        hint.setStyle("-fx-padding: 20 0 0 0;");
        painelDireito.getChildren().add(hint);
    }

    private void mostrarDetalheNotasDireito(Materia m) {
        painelDireito.getChildren().clear();

        Label titulo = new Label(m.getNome().toUpperCase());
        titulo.getStyleClass().add("titulo-vermelho");

        VBox boxP1 = criarBoxNotas("NOTAS P1", m.listarP1(), m.temNotasP1(), m, true);
        VBox boxP2 = criarBoxNotas("NOTAS P2", m.listarP2(), m.temNotasP2(), m, false);

        TextField campoNota = new TextField();
        campoNota.setPromptText("Digite a nota (0-10)");
        campoNota.getStyleClass().add("campo-texto");
        campoNota.setMaxWidth(Double.MAX_VALUE);

        Button addP1 = new Button("+ ADICIONAR P1");
        addP1.getStyleClass().add("botao-primario");
        addP1.setMaxWidth(Double.MAX_VALUE);
        addP1.setOnAction(e -> {
            try {
                double nota = Double.parseDouble(campoNota.getText().replace(",", "."));
                m.addP1(nota);
                salvar.salvar(getSistema(), trimestreAtual + 1);
                mostrarNotas();
                mostrarDetalheNotasDireito(m);
            } catch (NumberFormatException ex) {}
        });

        Button addP2 = new Button("+ ADICIONAR P2");
        addP2.getStyleClass().add("botao-primario");
        addP2.setMaxWidth(Double.MAX_VALUE);
        addP2.setOnAction(e -> {
            try {
                double nota = Double.parseDouble(campoNota.getText().replace(",", "."));
                m.addP2(nota);
                salvar.salvar(getSistema(), trimestreAtual + 1);
                mostrarNotas();
                mostrarDetalheNotasDireito(m);
            } catch (NumberFormatException ex) {}
        });

        VBox conteudo = new VBox(10, titulo, boxP1, boxP2, campoNota, addP1, addP2);
        ScrollPane scroll = new ScrollPane(conteudo);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        VBox.setVgrow(scroll, Priority.ALWAYS);

        painelDireito.getChildren().add(scroll);
    }

    // ===================== SIMULADOR =====================

    @FXML
    public void mostrarSimulador() {
        abaAtual = "simulador";
        setAtivo(btnSimulador);
        painelCentral.getChildren().clear();
        painelDireito.getChildren().clear();

        Label titulo = new Label("SIMULADOR");
        titulo.getStyleClass().add("titulo-painel");
        Label sub = new Label("Qual nota preciso na próxima P2 para passar?");
        sub.getStyleClass().add("subtitulo");

        HBox seletor = criarSeletorTrimestreSimulador();

        TextField campoMateria = new TextField();
        campoMateria.setPromptText("Nome da matéria...");
        campoMateria.getStyleClass().add("campo-texto");
        campoMateria.setMaxWidth(Double.MAX_VALUE);

        Button calcular = new Button("CALCULAR");
        calcular.getStyleClass().add("botao-primario");
        calcular.setMaxWidth(Double.MAX_VALUE);

        VBox resultCard = new VBox(10);
        resultCard.getStyleClass().add("card-materia");

        Label resultTitulo = new Label("RESULTADO");
        resultTitulo.getStyleClass().add("titulo-vermelho");
        resultTitulo.setStyle("-fx-font-size: 11px;");

        Label resultado = new Label("—");
        resultado.getStyleClass().add("resultado-valor");
        resultado.setWrapText(true);

        resultCard.getChildren().addAll(resultTitulo, resultado);

        calcular.setOnAction(e -> {
            Materia m = getSistema().getMateria(campoMateria.getText());
            if (m == null) { resultado.setText("Matéria não encontrada."); return; }
            Double meta = m.calcularProximaP2(7.0);
            if (meta == -1.0) resultado.setText("Você não tem notas P1.");
            else if (meta >= 10) resultado.setText("Impossível atingir 7.0.");
            else if (meta <= 0) resultado.setText("Você já está aprovado!");
            else resultado.setText(String.format("Tire %.1f na próxima P2", meta));
            mostrarInfoSimuladorDireito(m);
        });

        painelCentral.getChildren().addAll(titulo, sub, seletor, campoMateria, calcular, resultCard);

        Label hint = new Label("← Digite uma matéria e calcule");
        hint.getStyleClass().add("subtitulo");
        hint.setStyle("-fx-padding: 20 0 0 0;");
        painelDireito.getChildren().add(hint);
    }

    private void mostrarInfoSimuladorDireito(Materia m) {
        if (m == null) return;
        painelDireito.getChildren().clear();

        Label titulo = new Label(m.getNome().toUpperCase());
        titulo.getStyleClass().add("titulo-vermelho");

        VBox medias = new VBox(0);
        medias.getStyleClass().add("card-materia");
        medias.getChildren().addAll(
                criarLinha("Média P1", m.temNotasP1() ? String.format("%.1f", m.mediaP1()) : "-", false),
                criarLinha("Média P2", m.temNotasP2() ? String.format("%.1f", m.mediaP2()) : "-", false),
                criarLinha("Média Final", m.temNotasP1() ? String.format("%.1f", m.mediaFinal()) : "-", true)
        );

        VBox boxP1 = criarBoxNotasReadOnly("NOTAS P1", m.listarP1(), m.temNotasP1());
        VBox boxP2 = criarBoxNotasReadOnly("NOTAS P2", m.listarP2(), m.temNotasP2());

        VBox conteudo = new VBox(10, titulo, medias, boxP1, boxP2);
        ScrollPane scroll = new ScrollPane(conteudo);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        VBox.setVgrow(scroll, Priority.ALWAYS);

        painelDireito.getChildren().add(scroll);
    }

    // ===================== RECUPERAÇÃO =====================

    @FXML
    public void mostrarRecuperacao() {
        abaAtual = "recuperacao";
        setAtivo(btnRecuperacao);
        painelCentral.getChildren().clear();
        painelDireito.getChildren().clear();

        Label titulo = new Label("RECUPERAÇÃO");
        titulo.getStyleClass().add("titulo-painel");
        Label sub = new Label("Quanto preciso tirar na recuperação da P2 mais baixa?");
        sub.getStyleClass().add("subtitulo");

        HBox seletor = criarSeletorTrimestreRecuperacao();

        TextField campoMateria = new TextField();
        campoMateria.setPromptText("Nome da matéria...");
        campoMateria.getStyleClass().add("campo-texto");
        campoMateria.setMaxWidth(Double.MAX_VALUE);

        Button calcular = new Button("CALCULAR");
        calcular.getStyleClass().add("botao-primario");
        calcular.setMaxWidth(Double.MAX_VALUE);

        VBox resultCard = new VBox(10);
        resultCard.getStyleClass().add("card-materia");

        Label resultTitulo = new Label("RESULTADO");
        resultTitulo.getStyleClass().add("titulo-vermelho");
        resultTitulo.setStyle("-fx-font-size: 11px;");

        Label resultado = new Label("—");
        resultado.getStyleClass().add("resultado-valor");
        resultado.setWrapText(true);

        resultCard.getChildren().addAll(resultTitulo, resultado);

        calcular.setOnAction(e -> {
            Materia m = getSistema().getMateria(campoMateria.getText());
            if (m == null) { resultado.setText("Matéria não encontrada."); return; }
            if (m.temNotasP1() && m.temNotasP2() && m.mediaFinal() >= 7.0) {
                resultado.setText("Você já está aprovado!");
                return;
            }
            Double rec = m.calcularRecuperacao(7.0);
            if (rec == -1.0) resultado.setText("Você não tem notas P2.");
            else if (rec >= 10) resultado.setText("Impossível recuperar.");
            else if (rec <= 0) resultado.setText("Você já está aprovado!");
            else resultado.setText(String.format("Tire %.1f na recuperação", rec));
            mostrarInfoRecuperacaoDireito(m);
        });

        painelCentral.getChildren().addAll(titulo, sub, seletor, campoMateria, calcular, resultCard);

        Label hint = new Label("← Digite uma matéria e calcule");
        hint.getStyleClass().add("subtitulo");
        hint.setStyle("-fx-padding: 20 0 0 0;");
        painelDireito.getChildren().add(hint);
    }

    private void mostrarInfoRecuperacaoDireito(Materia m) {
        if (m == null) return;
        painelDireito.getChildren().clear();

        Label titulo = new Label(m.getNome().toUpperCase());
        titulo.getStyleClass().add("titulo-vermelho");

        VBox medias = new VBox(0);
        medias.getStyleClass().add("card-materia");
        medias.getChildren().addAll(
                criarLinha("Média P1", m.temNotasP1() ? String.format("%.1f", m.mediaP1()) : "-", false),
                criarLinha("Média P2", m.temNotasP2() ? String.format("%.1f", m.mediaP2()) : "-", false),
                criarLinha("Média Final", m.temNotasP1() ? String.format("%.1f", m.mediaFinal()) : "-", true)
        );

        VBox boxP1 = criarBoxNotasReadOnly("NOTAS P1", m.listarP1(), m.temNotasP1());
        VBox boxP2 = criarBoxNotasReadOnly("NOTAS P2", m.listarP2(), m.temNotasP2());

        VBox conteudo = new VBox(10, titulo, medias, boxP1, boxP2);
        ScrollPane scroll = new ScrollPane(conteudo);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        VBox.setVgrow(scroll, Priority.ALWAYS);

        painelDireito.getChildren().add(scroll);
    }


    private VBox criarBoxNotas(String titulo, String listagem, boolean temNotas, Materia m, boolean isP1) {
        VBox box = new VBox(8);
        box.getStyleClass().add("card-materia");

        Label tituloLabel = new Label(titulo);
        tituloLabel.getStyleClass().add("titulo-vermelho");
        tituloLabel.setStyle("-fx-font-size: 11px;");
        box.getChildren().add(tituloLabel);

        if (temNotas) {
            String[] notas = listagem.split("\n");
            for (int i = 0; i < notas.length; i++) {
                if (notas[i].isBlank()) continue;
                final int indice = i + 1;
                HBox linha = new HBox(8);
                linha.setAlignment(Pos.CENTER_LEFT);
                linha.setStyle("-fx-padding: 4 0;");

                Label notaLabel = new Label(notas[i]);
                notaLabel.getStyleClass().add("detalhe-valor");
                HBox.setHgrow(notaLabel, Priority.ALWAYS);

                Button btnApagar = new Button("✕");
                btnApagar.setStyle("-fx-background-color: transparent; -fx-text-fill: #e03030; -fx-cursor: hand; -fx-font-size: 12px; -fx-padding: 0 4;");
                btnApagar.setOnAction(e -> {
                    if (isP1) m.removerP1PorIndice(indice);
                    else m.removerP2PorIndice(indice);
                    salvar.salvar(getSistema(), trimestreAtual + 1);
                    materiaSelecionada = m;
                    if (abaAtual.equals("notas")) {
                        mostrarNotas();
                        mostrarDetalheNotasDireito(m);
                    } else {
                        mostrarMaterias();
                    }
                });

                linha.getChildren().addAll(notaLabel, btnApagar);
                box.getChildren().add(linha);
            }
        } else {
            Label semNotas = new Label("Sem notas cadastradas");
            semNotas.getStyleClass().add("subtitulo");
            box.getChildren().add(semNotas);
        }

        return box;
    }

    private VBox criarBoxNotasReadOnly(String titulo, String listagem, boolean temNotas) {
        VBox box = new VBox(8);
        box.getStyleClass().add("card-materia");

        Label tituloLabel = new Label(titulo);
        tituloLabel.getStyleClass().add("titulo-vermelho");
        tituloLabel.setStyle("-fx-font-size: 11px;");
        box.getChildren().add(tituloLabel);

        if (temNotas) {
            for (String nota : listagem.split("\n")) {
                if (nota.isBlank()) continue;
                Label l = new Label(nota);
                l.getStyleClass().add("detalhe-valor");
                box.getChildren().add(l);
            }
        } else {
            Label semNotas = new Label("Sem notas cadastradas");
            semNotas.getStyleClass().add("subtitulo");
            box.getChildren().add(semNotas);
        }

        return box;
    }

    private HBox criarLinha(String label, String valor, boolean destaque) {
        HBox row = new HBox();
        row.setAlignment(Pos.CENTER_LEFT);
        row.setStyle("-fx-padding: 8 0; -fx-border-color: #1a1a1a; -fx-border-width: 0 0 1 0;");
        Label l = new Label(label);
        l.getStyleClass().add("detalhe-label");
        HBox.setHgrow(l, Priority.ALWAYS);
        Label v = new Label(valor);
        v.getStyleClass().add(destaque ? "detalhe-valor-vermelho" : "detalhe-valor");
        row.getChildren().addAll(l, v);
        return row;
    }

    private void setAtivo(Button botaoAtivo) {
        btnMaterias.getStyleClass().remove("nav-button-ativo");
        btnNotas.getStyleClass().remove("nav-button-ativo");
        btnSimulador.getStyleClass().remove("nav-button-ativo");
        btnRecuperacao.getStyleClass().remove("nav-button-ativo");
        botaoAtivo.getStyleClass().add("nav-button-ativo");
    }
}