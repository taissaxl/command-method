package org.example;

public class CancelarAgendamentoTarefa implements Tarefa {

    private Agendamento agendamento;

    public CancelarAgendamentoTarefa(Agendamento agendamento) {
        this.agendamento = agendamento;
    }

    public void executar() {
        this.agendamento.cancelarAgendamento();
    }

    public void cancelar() {
        this.agendamento.confirmarAgendamento();
    }
}