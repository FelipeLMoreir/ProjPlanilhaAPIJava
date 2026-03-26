package org.example.Models;

public class ComparacaoPlanilha {
    private String Id;
    private Planilha PlanilhaInicial;
    private Planilha PlanilhaFinal;
    private String Descricao;
    private Boolean Status;
    private ScoreComparacao ScoreComparacao;
    private String Data;

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public Planilha getPlanilhaInicial() {
        return PlanilhaInicial;
    }

    public void setPlanilhaInicial(Planilha planilhaInicial) {
        PlanilhaInicial = planilhaInicial;
    }

    public Planilha getPlanilhaFinal() {
        return PlanilhaFinal;
    }

    public void setPlanilhaFinal(Planilha planilhaFinal) {
        PlanilhaFinal = planilhaFinal;
    }

    public String getDescricao() {
        return Descricao;
    }

    public void setDescricao(String descricao) {
        Descricao = descricao;
    }

    public Boolean getStatus() {
        return Status;
    }

    public void setStatus(Boolean status) {
        Status = status;
    }

    public org.example.Models.ScoreComparacao getScoreComparacao() {
        return ScoreComparacao;
    }

    public void setScoreComparacao(org.example.Models.ScoreComparacao scoreComparacao) {
        ScoreComparacao = scoreComparacao;
    }

    public String getData() {
        return Data;
    }

    public void setData(String data) {
        Data = data;
    }
}
