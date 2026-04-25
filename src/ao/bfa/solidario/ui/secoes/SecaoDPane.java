/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ao.bfa.solidario.ui.secoes;

/**
 *
 * @author Adilson Matos
 */




import java.time.Year;

/**
 * Secção D — Colaboradores e Liderança
 */

/**
 * Secção D — Colaboradores e Liderança
 */

import ao.bfa.solidario.model.Candidatura;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class SecaoDPane implements Secao {

    private VBox pane;

    private TextArea txtResponsavelGestao;

    private ComboBox<String> cbMes;
    private TextField txtAno;

    private TextArea txtQualificacoes;

    private TextField txtColaboradoresTotal;
    private TextField txtTempoInteiro;
    private TextField txtTempoParcial;
    private TextField txtVoluntarios;

    public SecaoDPane() {
        construir();
    }

    private void construir() {

        pane = new VBox(15);
        pane.setPadding(new Insets(20));

        // -------- Responsável --------
        Label lblResp = new Label("Responsável pela gestão");
        txtResponsavelGestao = new TextArea();
        txtResponsavelGestao.setPromptText("Máx 150 palavras");
        limitarTexto(txtResponsavelGestao, 150);

        // -------- Data --------
        Label lblData = new Label("Data de início");

        cbMes = new ComboBox<>();
        cbMes.getItems().addAll(
                "Janeiro","Fevereiro","Março","Abril","Maio","Junho",
                "Julho","Agosto","Setembro","Outubro","Novembro","Dezembro"
        );

        txtAno = new TextField();
        txtAno.setPromptText("Ano");

        HBox hbData = new HBox(10, cbMes, txtAno);

        // -------- Qualificações --------
        Label lblQual = new Label("Qualificações do responsável");
        txtQualificacoes = new TextArea();
        txtQualificacoes.setPromptText("Máx 200 palavras");
        limitarTexto(txtQualificacoes, 200);

        // -------- Equipa --------
        Label lblEquipa = new Label("Equipa");

        txtColaboradoresTotal = new TextField();
        txtColaboradoresTotal.setPromptText("Total colaboradores");

        txtTempoInteiro = new TextField();
        txtTempoInteiro.setPromptText("Tempo inteiro");

        txtTempoParcial = new TextField();
        txtTempoParcial.setPromptText("Tempo parcial");

        txtVoluntarios = new TextField();
        txtVoluntarios.setPromptText("Voluntários");

        pane.getChildren().addAll(
                lblResp, txtResponsavelGestao,
                lblData, hbData,
                lblQual, txtQualificacoes,
                lblEquipa,
                txtColaboradoresTotal,
                txtTempoInteiro,
                txtTempoParcial,
                txtVoluntarios
        );
    }

    // -------------------------------------------------------------------------
    @Override
    public String validar() {

        if (txtResponsavelGestao.getText().isEmpty()) {
            return "Responsável é obrigatório";
        }

        if (cbMes.getValue() == null) {
            return "Seleccione o mês";
        }

        if (!isNumero(txtAno.getText())) {
            return "Ano inválido";
        }

        if (!isNumero(txtColaboradoresTotal.getText())) {
            return "Total colaboradores inválido";
        }

        if (!isNumero(txtTempoInteiro.getText())) {
            return "Tempo inteiro inválido";
        }

        if (!isNumero(txtTempoParcial.getText())) {
            return "Tempo parcial inválido";
        }

        if (!isNumero(txtVoluntarios.getText())) {
            return "Voluntários inválido";
        }

        return null;
    }

    // -------------------------------------------------------------------------
    @Override
    public void preencherDados(Candidatura c) {

        c.setResponsavelGestao(txtResponsavelGestao.getText());
        c.setMesInicioD(cbMes.getValue());
        c.setAnoInicioD(txtAno.getText());
        c.setQualificacoesResponsavel(txtQualificacoes.getText());

        c.setNumColaboradoresTotal(Integer.parseInt(txtColaboradoresTotal.getText()));
        c.setNumColaboradoresTempoInteiro(Integer.parseInt(txtTempoInteiro.getText()));
        c.setNumColaboradoresTempoParcial(Integer.parseInt(txtTempoParcial.getText()));
        c.setNumVoluntarios(Integer.parseInt(txtVoluntarios.getText()));
    }

    @Override
    public void carregarDados(Candidatura c) {

        if (c == null) return;

        txtResponsavelGestao.setText(c.getResponsavelGestao());
        cbMes.setValue(c.getMesInicioD());
        txtAno.setText(c.getAnoInicioD());
        txtQualificacoes.setText(c.getQualificacoesResponsavel());

        txtColaboradoresTotal.setText(String.valueOf(c.getNumColaboradoresTotal()));
        txtTempoInteiro.setText(String.valueOf(c.getNumColaboradoresTempoInteiro()));
        txtTempoParcial.setText(String.valueOf(c.getNumColaboradoresTempoParcial()));
        txtVoluntarios.setText(String.valueOf(c.getNumVoluntarios()));
    }

    // -------------------------------------------------------------------------
    private boolean isNumero(String s) {
        try {
            Integer.parseInt(s);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private void limitarTexto(TextArea ta, int maxPalavras) {
        ta.textProperty().addListener((obs, oldText, newText) -> {
            String[] palavras = newText.trim().split("\\s+");
            if (palavras.length > maxPalavras) {
                ta.setText(oldText);
            }
        });
    }

    // -------------------------------------------------------------------------
    @Override
    public Pane getPane() {
        return pane;
    }

    @Override
    public String getNome() {
        return "D - Colaboradores e Liderança";
    }
}

