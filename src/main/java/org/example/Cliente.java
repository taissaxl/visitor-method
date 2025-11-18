package org.example;

public class Cliente implements Pessoa {

    private int codigo;
    private String nome;
    private Pet pet;

    public Cliente(int codigo, String nome, Pet pet) {
        this.codigo = codigo;
        this.nome = nome;
        this.pet = pet;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricaoPet() {
        return this.pet.getNome() + " (" + this.pet.getEspecie() + ")";
    }

    @Override
    public String aceitar(Visitor visitor) {
        return visitor.exibirCliente(this);
    }
}
