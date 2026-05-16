package mediator;

import participantes.*;

public class CentralAtendimentoClinica implements MediadorClinica {
    private Recepcao recepcao;
    private Medico medico;
    private Enfermagem enfermagem;
    private Laboratorio laboratorio;
    private Paciente paciente;

    @Override
    public void registrarRecepcao(Recepcao recepcao) {
        this.recepcao = recepcao;
    }

    @Override
    public void registrarMedico(Medico medico) {
        this.medico = medico;
    }

    @Override
    public void registrarEnfermagem(Enfermagem enfermagem) {
        this.enfermagem = enfermagem;
    }

    @Override
    public void registrarLaboratorio(Laboratorio laboratorio) {
        this.laboratorio = laboratorio;
    }

    @Override
    public void registrarPaciente(Paciente paciente) {
        this.paciente = paciente;
    }


    @Override
    public void pacienteChegou(String nomePaciente) {
        System.out.println("[Central] Paciente " + nomePaciente + " chegou. Avisando a recepcao.");
        recepcao.receberPaciente(nomePaciente);
    }

    @Override
    public void iniciarAtendimento(String nomePaciente) {
        System.out.println("[Central] Recepcao iniciou o atendimento. Encaminhando para enfermagem.");
        enfermagem.prepararParaConsulta(nomePaciente);
    }

    @Override
    public void prepararPaciente(String nomePaciente) {
        System.out.println("[Central] Enfermagem preparou o paciente. Encaminhando para o medico.");
        medico.atenderPaciente(nomePaciente);
    }

    @Override
    public void solicitarExame(String nomePaciente, String exame) {
        System.out.println("[Central] Medico solicitou exame. Encaminhando pedido ao laboratorio.");
        laboratorio.realizarExame(nomePaciente, exame);
    }

    @Override
    public void informarResultado(String nomePaciente, String exame, String resultado) {
        System.out.println("[Central] Laboratorio informou resultado. Repassando ao medico.");
        medico.receberResultadoExame(nomePaciente, exame, resultado);

        System.out.println("[Central] Avisando paciente sobre a conclusao do exame.");
        paciente.receberMensagem("Seu exame de " + exame + " ficou pronto. Resultado: " + resultado);
    }

    @Override
    public void finalizarAtendimento(String nomePaciente) {
        System.out.println("[Central] Finalizando atendimento e avisando a recepcao.");
        recepcao.finalizarAtendimento(nomePaciente);

        System.out.println("[Central] Comunicando o paciente sobre o encerramento.");
        paciente.receberMensagem("Atendimento finalizado. Obrigado por escolher a clinica.");
    }
}
