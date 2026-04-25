package ao.bfa.solidario.ui.secoes;

import ao.bfa.solidario.model.Candidatura;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class SecaoEPane implements Secao {

    private VBox pane;

    private TextArea txtImpactoCriancas;
    private TextArea txtImpactoBeneficiarios;
    private TextArea txtEstrategia;

    public SecaoEPane() {
        construir();
    }

    private void construir() {

        pane = new VBox(15);
        pane.setPadding(new Insets(20));

        txtImpactoCriancas = new TextArea();
        txtImpactoCriancas.setPromptText("Impacto nas crianças");

        txtImpactoBeneficiarios = new TextArea();
        txtImpactoBeneficiarios.setPromptText("Impacto nos beneficiários indiretos");

        txtEstrategia = new TextArea();
        txtEstrategia.setPromptText("Estratégia de comunicação");

        pane.getChildren().addAll(

                new Label("Impacto nas Crianças"),
                txtImpactoCriancas,

                new Label("Impacto Beneficiários Indiretos"),
                txtImpactoBeneficiarios,

                new Label("Estratégia de Comunicação"),
                txtEstrategia
        );
    }

    // ---------------- PADRÃO IGUAL D ----------------

    @Override
    public Pane getPane() {
        return pane;
    }

    @Override
    public String getNome() {
        return "E - Experiência e Resultados";
    }

    @Override
    public String validar() {

        if (txtImpactoCriancas.getText().isEmpty()) {
            return "Impacto nas crianças é obrigatório";
        }

        return null;
    }

    @Override
    public void preencherDados(Candidatura c) {

        c.setImpactoCriancas(txtImpactoCriancas.getText());
        c.setImpactoBeneficiariosIndiretos(txtImpactoBeneficiarios.getText());
        c.setEstrategiaComunicacao(txtEstrategia.getText());
    }

    @Override
    public void carregarDados(Candidatura c) {

        if (c == null) return;

        txtImpactoCriancas.setText(c.getImpactoCriancas());
        txtImpactoBeneficiarios.setText(c.getImpactoBeneficiariosIndiretos());
        txtEstrategia.setText(c.getEstrategiaComunicacao());
    }
}