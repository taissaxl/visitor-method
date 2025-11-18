package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PessoaVisitorTest {

    @Test
    void deveExibirCliente() {
        Pet pet = new Pet("Rex", "Cachorro");
        Cliente cliente = new Cliente(1, "Ana", pet);

        PessoaVisitor visitor = new PessoaVisitor();
        assertEquals(
                "Cliente{codigo=1, nome='Ana', pet='Rex (Cachorro)'}",
                visitor.exibir(cliente)
        );
    }

    @Test
    void deveExibirSecretario() {
        Secretario secretario = new Secretario(2, "Bruno", "Manhã");

        PessoaVisitor visitor = new PessoaVisitor();
        assertEquals(
                "Secretario{codigo=2, nome='Bruno', turno='Manhã'}",
                visitor.exibir(secretario)
        );
    }

    @Test
    void deveExibirTosador() {
        Tosador tosador = new Tosador(3, "Carlos", "Avançado");

        PessoaVisitor visitor = new PessoaVisitor();
        assertEquals(
                "Tosador{codigo=3, nome='Carlos', experiencia='Avançado'}",
                visitor.exibir(tosador)
        );
    }
}