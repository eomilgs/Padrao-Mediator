package mediator;

import participantes.*;

public interface MediadorClinica {
    void registrarRecepcao(Recepcao recepcao);
    void registrarMedico(Medico medico);
    void registrarEnfermagem(Enfermagem enfermagem);
    void registrarLaboratorio(Laboratorio laboratorio);
    void registrarPaciente(Paciente paciente);

    void pacienteChegou(String nomePaciente);
    void iniciarAtendimento(String nomePaciente);
    void prepararPaciente(String nomePaciente);
    void solicitarExame(String nomePaciente, String exame);
    void informarResultado(String nomePaciente, String exame, String resultado);
    void finalizarAtendimento(String nomePaciente);
}
