package org.example;

public interface Visitor {

    String exibirCliente(Cliente cliente);
    String exibirSecretario(Secretario secretario);
    String exibirTosador(Tosador tosador);

}