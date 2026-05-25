package Agenda;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class AgendaEventos {

    public static void main(String[] args) {

        LocalDateTime dataAtual = LocalDateTime.now();

        Evento evento =
                new Evento(
                        "Entrega do Exercício Referente  a demanda da proposta",
                        dataAtual,
                        DiaDaSemana.SEGUNDA
                );

        evento.exibirEvento();

        LocalDateTime novaData =
                evento.getDataHora().plusDays(5);

        System.out.println("\nNova Data:");
        System.out.println(novaData);

        ZoneId saoPaulo =
                ZoneId.of("America/Sao_Paulo");

        ZoneId gmt = ZoneId.of("GMT");

        ZonedDateTime horarioSP = novaData.atZone(saoPaulo);

        ZonedDateTime horarioGMT = horarioSP.withZoneSameInstant(gmt);

        System.out.println("\nSão Paulo:");
        System.out.println(horarioSP);

        System.out.println("\nGMT:");
        System.out.println(horarioGMT);
    }
}