package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RecepcaoTest {

    Recepcao recepcao;
    Agendamento agendamento;

    @BeforeEach
    void setUp() {
        recepcao = new Recepcao();
        agendamento = new Agendamento("Rex");
    }

    @Test
    void deveConfirmarAgendamento() {
        Tarefa confirmacao = new ConfirmarAgendamentoTarefa(agendamento);
        recepcao.executarTarefa(confirmacao);

        assertEquals("Agendamento confirmado", agendamento.getSituacao());
    }

    @Test
    void deveCancelarAgendamento() {
        Tarefa cancelamento = new CancelarAgendamentoTarefa(agendamento);
        recepcao.executarTarefa(cancelamento);

        assertEquals("Agendamento cancelado", agendamento.getSituacao());
    }

    @Test
    void deveDesfazerCancelamentoAgendamento() {
        Tarefa confirmacao = new ConfirmarAgendamentoTarefa(agendamento);
        Tarefa cancelamento = new CancelarAgendamentoTarefa(agendamento);

        recepcao.executarTarefa(confirmacao);
        recepcao.executarTarefa(cancelamento);

        recepcao.cancelarUltimaTarefa();

        assertEquals("Agendamento confirmado", agendamento.getSituacao());
    }
}