package participantes;

import mediator.MediadorClinica;

public class Paciente {
    private final String nome;
    private final MediadorClinica mediador;

    public Paciente(String nome, MediadorClinica mediador) {
        this.nome = nome;
        this.mediador = mediador;
    }

    public String getNome() {
        return nome;
    }

    public void chegarNaClinica() {
        System.out.println("[Paciente] " + nome + " chegou a clinica.");
        mediador.pacienteChegou(nome);
    }

    public void receberMensagem(String mensagem) {
        System.out.println("[Paciente] Mensagem recebida: " + mensagem);
    }
}
