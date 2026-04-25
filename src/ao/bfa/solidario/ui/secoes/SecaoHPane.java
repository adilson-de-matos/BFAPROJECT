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

public class SecaoHPane implements Secao {

    private VBox pane;

    private CheckBox cbTemComite;
    private TextArea txtDescricaoSupervisao;
    private CheckBox cbTemMinutas;

    public SecaoHPane() {
        construir();
    }

    private void construir() {

        pane = new VBox(15);
        pane.setPadding(new Insets(20));

        

        // H.1
        cbTemComite = new CheckBox("A organização possui comité de governação");

        // H.2
        Label lblDescricao = new Label("Descrição da supervisão");
        txtDescricaoSupervisao = new TextArea();
        txtDescricaoSupervisao.setPromptText("Descreva como é feita a supervisão...");

        // H.3
        cbTemMinutas = new CheckBox("Existem minutas/registos das reuniões");

        pane.getChildren().addAll(
                cbTemComite,
                lblDescricao,
                txtDescricaoSupervisao,
                cbTemMinutas
        );
    }

    // ---------------- PADRÃO IGUAL D ----------------

    @Override
    public Pane getPane() {
        return pane;
    }

    @Override
    public String getNome() {
        return "H - Governo da Instituição";
    }

    @Override
    public String validar() {

        if (txtDescricaoSupervisao.getText().isEmpty()) {
            return "Descrição da supervisão é obrigatória";
        }

        return null;
    }

    @Override
    public void preencherDados(Candidatura c) {

        c.setTemComite(cbTemComite.isSelected());
        c.setDescricaoSupervisao(txtDescricaoSupervisao.getText());
        c.setTemMinutas(cbTemMinutas.isSelected());
    }

    @Override
    public void carregarDados(Candidatura c) {

        if (c == null) return;

        cbTemComite.setSelected(c.isTemComite());
        txtDescricaoSupervisao.setText(c.getDescricaoSupervisao());
        cbTemMinutas.setSelected(c.isTemMinutas());
    }
}