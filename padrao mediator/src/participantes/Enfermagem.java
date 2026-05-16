package participantes;

import mediator.MediadorClinica;

public class Enfermagem {
    private final MediadorClinica mediador;

    public Enfermagem(MediadorClinica mediador) {
        this.mediador = mediador;
    }

    public void prepararParaConsulta(String nomePaciente) {
        System.out.println("[Enfermagem] Verificando sinais vitais de " + nomePaciente + ".");
        mediador.prepararPaciente(nomePaciente);
    }
}