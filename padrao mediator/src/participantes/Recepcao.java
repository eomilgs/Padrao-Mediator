package participantes;

import mediator.MediadorClinica;

public class Recepcao {
    private final MediadorClinica mediador;

    public Recepcao(MediadorClinica mediador) {
        this.mediador = mediador;
    }

    public void receberPaciente(String nomePaciente) {
        System.out.println("[Recepcao] Paciente " + nomePaciente + " identificado no sistema.");
    }

    public void iniciarAtendimento(String nomePaciente) {
        System.out.println("[Recepcao] Solicitando inicio do atendimento pela central.");
        mediador.iniciarAtendimento(nomePaciente);
    }

    public void finalizarAtendimento(String nomePaciente) {
        System.out.println("[Recepcao] Atendimento de " + nomePaciente + " finalizado no sistema.");
    }
}
