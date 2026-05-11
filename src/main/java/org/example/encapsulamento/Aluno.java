package org.example.encapsulamento;

public class Aluno {
    private double nota1;
    private double nota2;

    private double media(){
        return (nota1+nota2)/2;

    }

    private String situacao(){
        return media() >= 7 ? "Aprovado":"Repovado";
    }

    //metodo para com acesso a os atributos private da class
    //deve ser publico para ser instaciado em outras classes
    public void principal(double n1, double n2){
        nota1 = n1;
        nota2 = n2;

        System.out.println("Sua média é "+ media());
        System.out.println("Situação: "+ situacao());
    }
}
