package org.example;

public class Tosador implements Pessoa {

    private int codigo;
    private String nome;
    private String nivelExperiencia;

    public Tosador(int codigo, String nome, String nivelExperiencia) {
        this.codigo = codigo;
        this.nome = nome;
        this.nivelExperiencia = nivelExperiencia;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getNivelExperiencia() {
        return nivelExperiencia;
    }

    @Override
    public String aceitar(Visitor visitor) {
        return visitor.exibirTosador(this);
    }
}