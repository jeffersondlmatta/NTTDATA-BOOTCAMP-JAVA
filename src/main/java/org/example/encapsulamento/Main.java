package org.example.encapsulamento;

import org.example.encapsulamento.getset.Pessoa;

public class Main {
    public static void main(String[] args) {
        Aluno a = new Aluno();
        a.principal(8,10);
        a.principal(9,1);
        Aluno b = new Aluno();
        b.principal(8,7);

        Pessoa p = new Pessoa();
        p.setNome("jeff2");
        System.out.println(p.getNome());

    }
}
