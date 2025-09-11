import Exercicios.Exercicio2.Produto;
import Exercicios.Exercicio3.Livro;
import Exercicios.Exercicio4.Aluno;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //Exercício 2:
        /*Produto produto1 = new Produto();
        produto1.setNome("Óculos");
        produto1.setPreco(45);
        Produto produto2 = new Produto();
        produto2.setNome("Teclado");
        produto2.setPreco(80);
        Produto produto3 = new Produto();
        produto3.setNome("Caderno");
        produto3.setPreco(20);

        ArrayList<Produto> listaDeProdutos = new ArrayList<>();
        listaDeProdutos.add(produto1);
        listaDeProdutos.add(produto2);
        listaDeProdutos.add(produto3);

        System.out.println("Quantidade de Produtos: " + listaDeProdutos.size());

        listaDeProdutos.sort(Comparator.comparing(Produto::getPreco));
        System.out.println("Produto mais caro: " + listaDeProdutos.getLast().getNome());*/

        //Exercício 3:
        /*Livro livro1 = new Livro("Turma da Mônica (Volume 500)", "Maurício de Souza", 2014);
        Livro livro2 = new Livro("Memórias Póstumas de Bras Cubas", "Machado de Assis", 1920);
        Livro livro3 = new Livro("Harry Potter e a Pedra Filosofal", "J.K Rowlling", 1990);
        Livro livro4 = new Livro("Tormenta 20", "Jambô", 2018);

        List<Livro> listaDeLivros = new ArrayList<>();
        listaDeLivros.add(livro1);
        listaDeLivros.add(livro2);
        listaDeLivros.add(livro3);
        listaDeLivros.add(livro4);

        for (Livro item : listaDeLivros) {
            if(item.getAnoPublicacao() > 2010) {
                System.out.println("Livros recentes: ");
                System.out.println(item.getTitulo());
                System.out.println(item.getAutor());
                System.out.println(item.getAnoPublicacao() + "\n");
            }

        }*/

        //Exercício 4:
        /*Aluno aluno1 = new Aluno();
        aluno1.setNome("Pedro");
        Aluno aluno2 = new Aluno();
        aluno2.setNome("Maria");
        Aluno aluno3 = new Aluno();
        aluno3.setNome("João");
        Aluno aluno4 = new Aluno();
        aluno4.setNome("Olivia");

        List<Aluno> listaAlunos = new LinkedList();
        listaAlunos.add(aluno1);
        listaAlunos.add(aluno2);
        listaAlunos.add(aluno3);
        listaAlunos.add(aluno4);

        List<Integer> notasAluno1 = new ArrayList<>();
        notasAluno1.add(7);
        notasAluno1.add(4);
        notasAluno1.add(6);
        notasAluno1.add(8);

        int somaNotas = 0;
        int contador = 0;
        for (Integer notas : notasAluno1) {
            somaNotas += notas;
            contador++;
        }
        aluno1.setNota((double) somaNotas / contador);

        List<Integer> notasAluno2 = new ArrayList<>();
        notasAluno1.add(5);
        notasAluno1.add(6);
        notasAluno1.add(4);
        notasAluno1.add(7);

        somaNotas = 0;
        contador = 0;
        for (Integer notas : notasAluno2) {
            somaNotas += notas;
            contador++;
        }
        aluno2.setNota((double) somaNotas / contador);

        List<Integer> notasAluno3 = new ArrayList<>();
        notasAluno1.add(2);
        notasAluno1.add(2);
        notasAluno1.add(1);
        notasAluno1.add(4);

        somaNotas = 0;
        contador = 0;
        for (Integer notas : notasAluno3) {
            somaNotas += notas;
            contador++;
        }
        aluno3.setNota((double) somaNotas / contador);

        List<Integer> notasAluno4 = new ArrayList<>();
        notasAluno1.add(10);
        notasAluno1.add(9);
        notasAluno1.add(8);
        notasAluno1.add(10);

        somaNotas = 0;
        contador = 0;
        for (Integer notas : notasAluno4) {
            somaNotas += notas;
            contador++;
        }
        aluno3.setNota((double) somaNotas / contador);

        System.out.println("Aprovados:");
        for (Aluno alunos : listaAlunos) {
            if (alunos.getNota() >= 7){
                System.out.println(alunos.getNome());
            }
        }*/

    }
}