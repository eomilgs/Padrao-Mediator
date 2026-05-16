package participantes;

import mediator.MediadorClinica;

public class Medico {
    private final MediadorClinica mediador;

    public Medico(MediadorClinica mediador) {
        this.mediador = mediador;
    }

    public void atenderPaciente(String nomePaciente) {
        System.out.println("[Medico] Consultando o paciente " + nomePaciente + ".");
    }

    public void solicitarExame(String nomePaciente, String exame) {
        System.out.println("[Medico] Solicitando exame de " + exame + " pela central.");
        mediador.solicitarExame(nomePaciente, exame);
    }

    public void receberResultadoExame(String nomePaciente, String exame, String resultado) {
        System.out.println("[Medico] Resultado recebido para " + nomePaciente + ": " + exame + " = " + resultado + ".");
    }

    public void liberarPaciente(String nomePaciente) {
        System.out.println("[Medico] Solicitando finalizacao do atendimento pela central.");
        mediador.finalizarAtendimento(nomePaciente);
    }
}