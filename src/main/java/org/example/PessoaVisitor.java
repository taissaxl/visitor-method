package org.example;

public class PessoaVisitor implements Visitor {

    public String exibir(Pessoa pessoa) {
        return pessoa.aceitar(this);
    }

    @Override
    public String exibirCliente(Cliente cliente) {
        return "Cliente{" +
                "codigo=" + cliente.getCodigo() +
                ", nome='" + cliente.getNome() + '\'' +
                ", pet='" + cliente.getDescricaoPet() + '\'' +
                '}';
    }

    @Override
    public String exibirSecretario(Secretario secretario) {
        return "Secretario{" +
                "codigo=" + secretario.getCodigo() +
                ", nome='" + secretario.getNome() + '\'' +
                ", turno='" + secretario.getTurno() + '\'' +
                '}';
    }

    @Override
    public String exibirTosador(Tosador tosador) {
        return "Tosador{" +
                "codigo=" + tosador.getCodigo() +
                ", nome='" + tosador.getNome() + '\'' +
                ", experiencia='" + tosador.getNivelExperiencia() + '\'' +
                '}';
    }
}
