package org.example;

public class ConfirmarAgendamentoTarefa implements Tarefa {

    private Agendamento agendamento;

    public ConfirmarAgendamentoTarefa(Agendamento agendamento) {
        this.agendamento = agendamento;
    }

    public void executar() {
        this.agendamento.confirmarAgendamento();
    }

    public void cancelar() {
        this.agendamento.cancelarAgendamento();
    }
}