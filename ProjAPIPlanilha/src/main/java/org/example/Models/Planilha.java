package org.example.Models;

public class Planilha {
    private String Id;
    private String NomePlanilha;
    private Double TamanhoPlanilha;
    private Integer QtdLinhas;
    private Integer QtdColunas;
    private Usuario UsuarioCadastro;
    private Boolean Status;

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public String getNomePlanilha() {
        return NomePlanilha;
    }

    public void setNomePlanilha(String nomePlanilha) {
        NomePlanilha = nomePlanilha;
    }

    public Double getTamanhoPlanilha() {
        return TamanhoPlanilha;
    }

    public void setTamanhoPlanilha(Double tamanhoPlanilha) {
        TamanhoPlanilha = tamanhoPlanilha;
    }

    public Integer getQtdLinhas() {
        return QtdLinhas;
    }

    public void setQtdLinhas(Integer qtdLinhas) {
        QtdLinhas = qtdLinhas;
    }

    public Integer getQtdColunas() {
        return QtdColunas;
    }

    public void setQtdColunas(Integer qtdColunas) {
        QtdColunas = qtdColunas;
    }

    public Usuario getUsuarioCadastro() {
        return UsuarioCadastro;
    }

    public void setUsuarioCadastro(Usuario usuarioCadastro) {
        UsuarioCadastro = usuarioCadastro;
    }

    public Boolean getStatus() {
        return Status;
    }

    public void setStatus(Boolean status) {
        Status = status;
    }
}
