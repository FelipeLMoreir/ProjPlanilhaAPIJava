package org.example.Models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class HistoricoComparacaoPlanilhas {
    @Id
    private String Id;
    private ComparacaoPlanilha ComparacaoPlanilha;
    private ComparacaoPlanilha Data;

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public org.example.Models.ComparacaoPlanilha getComparacaoPlanilha() {
        return ComparacaoPlanilha;
    }

    public void setComparacaoPlanilha(org.example.Models.ComparacaoPlanilha comparacaoPlanilha) {
        ComparacaoPlanilha = comparacaoPlanilha;
    }

    public org.example.Models.ComparacaoPlanilha getData() {
        return Data;
    }

    public void setData(org.example.Models.ComparacaoPlanilha data) {
        Data = data;
    }
}
