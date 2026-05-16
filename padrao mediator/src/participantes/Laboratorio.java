package participantes;

import mediator.MediadorClinica;

public class Laboratorio {
    private final MediadorClinica mediador;

    public Laboratorio(MediadorClinica mediador) {
        this.mediador = mediador;
    }

    public void realizarExame(String nomePaciente, String exame) {
        System.out.println("[Laboratorio] Realizando exame de " + exame + " para " + nomePaciente + ".");
        mediador.informarResultado(nomePaciente, exame, "Normal");
    }
}
