package main;

import mediator.CentralAtendimentoClinica;
import mediator.MediadorClinica;
import participantes.*;

public class Main {
    public static void main(String[] args) {
        MediadorClinica central = new CentralAtendimentoClinica();

        Recepcao recepcao = new Recepcao(central);
        Medico medico = new Medico(central);
        Enfermagem enfermagem = new Enfermagem(central);
        Laboratorio laboratorio = new Laboratorio(central);
        Paciente paciente = new Paciente("Ana", central);

        central.registrarRecepcao(recepcao);
        central.registrarMedico(medico);
        central.registrarEnfermagem(enfermagem);
        central.registrarLaboratorio(laboratorio);
        central.registrarPaciente(paciente);

        paciente.chegarNaClinica();
        recepcao.iniciarAtendimento(paciente.getNome());
        medico.solicitarExame(paciente.getNome(), "sangue");
        medico.liberarPaciente(paciente.getNome());
    }
}