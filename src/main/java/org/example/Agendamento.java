package org.example;

public class Agendamento {

    private String nomePet;
    private String situacao;

    public Agendamento(String nomePet) {
        this.nomePet = nomePet;
    }

    public String getSituacao() {
        return situacao;
    }

    public void confirmarAgendamento() {
        this.situacao = "Agendamento confirmado";
    }

    public void cancelarAgendamento() {
        this.situacao = "Agendamento cancelado";
    }
}