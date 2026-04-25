/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ao.bfa.solidario.ui.secoes;

/**
 *
 * @author Adilson Matos
 */


import ao.bfa.solidario.model.Candidatura;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

/**
 * Secção I — Referências
 */
public class SecaoIPane implements Secao {

    private VBox pane;

    // Referência 1
    private TextField txtRef1PrimeiroNome;
    private TextField txtRef1UltimoNome;
    private TextField txtRef1Telemovel;
    private TextField txtRef1Funcao;
    private TextField txtRef1Email;

    // Referência 2
    private TextField txtRef2PrimeiroNome;
    private TextField txtRef2UltimoNome;
    private TextField txtRef2Telemovel;
    private TextField txtRef2Funcao;
    private TextField txtRef2Email;

    public SecaoIPane() {
        construir();
    }

    private void construir() {

        pane = new VBox(15);
        pane.setPadding(new Insets(20));

        // ---------------- REFERÊNCIA 1 ----------------
        Label lblRef1 = new Label("Referência 1");
        lblRef1.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        txtRef1PrimeiroNome = new TextField();
        txtRef1PrimeiroNome.setPromptText("Primeiro Nome");

        txtRef1UltimoNome = new TextField();
        txtRef1UltimoNome.setPromptText("Último Nome");

        txtRef1Telemovel = new TextField();
        txtRef1Telemovel.setPromptText("Telemóvel");

        txtRef1Funcao = new TextField();
        txtRef1Funcao.setPromptText("Função");

        txtRef1Email = new TextField();
        txtRef1Email.setPromptText("Email");

        // ---------------- REFERÊNCIA 2 ----------------
        Label lblRef2 = new Label("Referência 2");
        lblRef2.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        txtRef2PrimeiroNome = new TextField();
        txtRef2PrimeiroNome.setPromptText("Primeiro Nome");

        txtRef2UltimoNome = new TextField();
        txtRef2UltimoNome.setPromptText("Último Nome");

        txtRef2Telemovel = new TextField();
        txtRef2Telemovel.setPromptText("Telemóvel");

        txtRef2Funcao = new TextField();
        txtRef2Funcao.setPromptText("Função");

        txtRef2Email = new TextField();
        txtRef2Email.setPromptText("Email");

        pane.getChildren().addAll(

                lblRef1,
                txtRef1PrimeiroNome,
                txtRef1UltimoNome,
                txtRef1Telemovel,
                txtRef1Funcao,
                txtRef1Email,

                lblRef2,
                txtRef2PrimeiroNome,
                txtRef2UltimoNome,
                txtRef2Telemovel,
                txtRef2Funcao,
                txtRef2Email
        );
    }

    // -------------------------------------------------------------------------
    // Validação
    // -------------------------------------------------------------------------
    @Override
    public String validar() {

        if (txtRef1PrimeiroNome.getText().isEmpty()) {
            return "Primeiro nome da referência 1 é obrigatório";
        }

        if (txtRef1Email.getText().isEmpty()) {
            return "Email da referência 1 é obrigatório";
        }

        return null;
    }

    // -------------------------------------------------------------------------
    // Ligação ao Model
    // -------------------------------------------------------------------------
    @Override
    public void preencherDados(Candidatura c) {

        // Ref 1
        c.setRef1PrimeiroNome(txtRef1PrimeiroNome.getText());
        c.setRef1UltimoNome(txtRef1UltimoNome.getText());
        c.setRef1Telemovel(txtRef1Telemovel.getText());
        c.setRef1Funcao(txtRef1Funcao.getText());
        c.setRef1Email(txtRef1Email.getText());

        // Ref 2
        c.setRef2PrimeiroNome(txtRef2PrimeiroNome.getText());
        c.setRef2UltimoNome(txtRef2UltimoNome.getText());
        c.setRef2Telemovel(txtRef2Telemovel.getText());
        c.setRef2Funcao(txtRef2Funcao.getText());
        c.setRef2Email(txtRef2Email.getText());
    }

    @Override
    public void carregarDados(Candidatura c) {

        if (c == null) return;

        // Ref 1
        txtRef1PrimeiroNome.setText(c.getRef1PrimeiroNome());
        txtRef1UltimoNome.setText(c.getRef1UltimoNome());
        txtRef1Telemovel.setText(c.getRef1Telemovel());
        txtRef1Funcao.setText(c.getRef1Funcao());
        txtRef1Email.setText(c.getRef1Email());

        // Ref 2
        txtRef2PrimeiroNome.setText(c.getRef2PrimeiroNome());
        txtRef2UltimoNome.setText(c.getRef2UltimoNome());
        txtRef2Telemovel.setText(c.getRef2Telemovel());
        txtRef2Funcao.setText(c.getRef2Funcao());
        txtRef2Email.setText(c.getRef2Email());
    }

    // -------------------------------------------------------------------------
    @Override
    public Pane getPane() {
        return pane;
    }

    @Override
    public String getNome() {
        return "I - Referências";
    }
}