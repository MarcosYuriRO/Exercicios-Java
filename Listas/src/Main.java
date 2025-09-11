import Exercicios.Exercicio2.Product;
import Exercicios.Exercicio3.Book;
import Exercicios.Exercicio4.Student;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //Exercício 2:
        /*Product product1 = new Product("Óculos", 45);
        Product product2 = new Product("Teclado", 80);
        Product product3 = new Product("Caderno", 20);

        ArrayList<Product> productsList = new ArrayList<>();
        productsList.add(product1);
        productsList.add(product2);
        productsList.add(product3);

        System.out.println("Quantidade de Produtos: " + productsList.size());

        productsList.sort(Comparator.comparing(Product::getValue));
        System.out.println("Produto mais caro: " + productsList.getLast().getName());*/

        //Exercício 3:
        /*Book book1 = new Book("Turma da Mônica (Volume 500)", "Maurício de Souza", 2014);
        Book book2 = new Book("Memórias Póstumas de Bras Cubas", "Machado de Assis", 1920);
        Book book3 = new Book("Harry Potter e a Pedra Filosofal", "J.K Rowlling", 1990);
        Book book4 = new Book("Tormenta 20", "Jambô", 2018);

        List<Book> BooksList = new ArrayList<>();
        BooksList.add(book1);
        BooksList.add(book2);
        BooksList.add(book3);
        BooksList.add(book4);

        for (Book item : BooksList) {
            if(item.getYearPublication() > 2010) {
                System.out.println("Livros recentes: ");
                System.out.println(item.getTitle() );
                System.out.println(item.getAuthor());
                System.out.println(item.getYearPublication());
            }
        }*/

        //Exercício 4:
        /*Student student1 = new Student();
        student1.setName("Pedro");
        Student student2 = new Student();
        student2.setName("Maria");
        Student student3 = new Student();
        student3.setName("João");
        Student student4 = new Student();
        student4.setName("Olivia");

        List<Student> studentsList = new LinkedList();
        studentsList.add(student1);
        studentsList.add(student2);
        studentsList.add(student3);
        studentsList.add(student4);

        List<Integer> student1Notes = new ArrayList<>();
        student1Notes.add(8);
        student1Notes.add(5);
        student1Notes.add(6);
        student1Notes.add(9);

        int sumNotes = 0;
        int counter = 0;
        for (Integer notes : student1Notes) {
            sumNotes += notes;
            counter++;
        }
        student1.setNote((double) sumNotes / counter);

        List<Integer> student2Notes = new ArrayList<>();
        student2Notes.add(5);
        student2Notes.add(6);
        student2Notes.add(4);
        student2Notes.add(7);

        sumNotes = 0;
        counter = 0;
        for (Integer notes : student2Notes) {
            sumNotes += notes;
            counter++;
        }
        student2.setNote((double) sumNotes / counter);

        List<Integer> student3Notes = new ArrayList<>();
        student3Notes.add(2);
        student3Notes.add(2);
        student3Notes.add(1);
        student3Notes.add(4);

        sumNotes = 0;
        counter = 0;
        for (Integer notes : student3Notes) {
            sumNotes += notes;
            counter++;
        }
        student3.setNote((double) sumNotes / counter);

        List<Integer> student4Notes = new ArrayList<>();
        student4Notes.add(10);
        student4Notes.add(9);
        student4Notes.add(8);
        student4Notes.add(10);

        sumNotes = 0;
        counter = 0;
        for (Integer notes : student4Notes) {
            sumNotes += notes;
            counter++;
        }
        student4.setNote((double) sumNotes / counter);

        System.out.println("Aprovados:");
        for (Student students : studentsList) {
            if (students.getNote() >= 7){
                System.out.println(students.getName());
            }
        }*/

        //Exercício 5:

    }
}