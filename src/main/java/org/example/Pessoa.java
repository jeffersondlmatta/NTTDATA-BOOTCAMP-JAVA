package org.example;

public class Pessoa {
    //atributos : caracteristicas do objeto
    String nome;
    int idade;

    public Pessoa(String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }

    //metodo : ação que vai ser realizada
    // use void para quando não precisa de retorno
    void apresentacao(){
        System.out.println("ola "+ nome + " voce tem " + idade + " anos");
    }

    //metodo com retorno : use return
    String situacaoIdade() {
        //operador ternario
        //return idade >= 18 ? "Maior de idade" : "Menor de idade";

        //if tradicional
        if (idade >= 18 ){
            return "maior de idade";
        }else {return "Menor de idade";}
    }

    //metood main: rodar o cod
    public static void main(String[] args) {

        Pessoa p = new Pessoa("Jeff", 10);
        p.apresentacao();
        p.situacaoIdade();
        System.out.println(p.situacaoIdade());
    }
}


