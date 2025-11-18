package org.example;

public class Secretario implements Pessoa {

    private int codigo;
    private String nome;
    private String turno;

    public Secretario(int codigo, String nome, String turno) {
        this.codigo = codigo;
        this.nome = nome;
        this.turno = turno;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getTurno() {
        return turno;
    }

    @Override
    public String aceitar(Visitor visitor) {
        return visitor.exibirSecretario(this);
    }
}
