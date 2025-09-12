import Exercises.Exercise10.Athlete;
import Exercises.Exercise3.Book;
import Exercises.Exercise6.Animal;
import Exercises.Exercise7.Travel;
import Exercises.Exercise8.Recipe;
import Exercises.Exercise9.Movie;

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
        /*Book book1 = new Book("Turma da Mônica Volume 500", "Maurício de Souza", 2014);
        Book book2 = new Book("Memórias Póstumas de Bras Cubas", "Machado de Assis", 1920);
        Book book3 = new Book("Harry Potter e a Pedra Filosofal", "J.K Rowlling", 1990);
        Book book4 = new Book("Tormenta 20", "Jambô", 2018);

        List<Book> booksList = new ArrayList<>();
        booksList.add(book1);
        booksList.add(book2);
        booksList.add(book3);
        booksList.add(book4);

        System.out.println("Lista de Livros:");
        System.out.println(booksList);

        for (Book item : booksList) {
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
        /*Car car1 = new Car("Sedan", 2012, "Branco");
        Car car2 = new Car("Fiat", 2018, "Vermelho");
        Car car3 = new Car("Ford Ka", 2020, "Preto");
        Car car4 = new Car("Ferrari", 2025, "Vermelho");

        List<Car> carsList = new ArrayList();
        carsList.add(car1);
        carsList.add(car2);
        carsList.add(car3);
        carsList.add(car4);

        for (Car cars : carsList) {
            if (cars.getColor() == "Vermelho") {
                System.out.println(cars.getModel());
                System.out.println(cars.getYear());
            }
        }*/


        //Exercício 6:
        /*Animal animal1 = new Animal("Lina", "Gato");
        Animal animal2 = new Animal("Osmer", "Papagaio");
        Animal animal3 = new Animal("Lupus", "Lobo");

        List<Animal> animalsList = new LinkedList<>();
        animalsList.add(animal1);
        animalsList.add(animal2);
        animalsList.add(animal3);

        for (Animal animals : animalsList) {
            if (animals.getSpecie() == "Gato") {
                System.out.println(animals.getName());
            }
        }*/


        //Exercício 7:
        /*Travel travel1 = new Travel("Miami Beach", 8);
        Travel travel2 = new Travel("Bom Princípio", 0.25);
        Travel travel3 = new Travel("Cidade del México", 7);

        List<Travel> travelsList = new ArrayList<>();
        travelsList.add(travel1);
        travelsList.add(travel2);
        travelsList.add(travel3);

        for (Travel travels : travelsList){
            if (travels.getDaysDuration() >= 7) {
                System.out.println(travels.getDestiny());
            }
        }*/


        //Exercício 8:
        /*Recipe recipe1 = new Recipe("Quindim", 15);
        Recipe recipe2 = new Recipe("Brigadeiro", 25);
        Recipe recipe3 = new Recipe("Pizza", 90);

        List<Recipe> recipesList = new ArrayList<>();
        recipesList.add(recipe1);
        recipesList.add(recipe2);
        recipesList.add(recipe3);

        for (Recipe recipes : recipesList){
            if (recipes.getMinutesPreparation() >= 30){
                System.out.println(recipes.getName());
            }
        }*/


        //Exercício 9:
        /*Movie movie1 = new Movie("Jurassic World", "Aventura", 9.3);
        Movie movie2 = new Movie("Star Wars Episódio 3", "Ação", 10);
        Movie movie3 = new Movie("Io", "Ficção Científica", 3.4);
        Movie movie4 = new Movie("Os Suspeitos", "Suspense", 9.4);

        List<Movie> moviesList = new ArrayList<>();
        moviesList.add(movie1);
        moviesList.add(movie2);
        moviesList.add(movie3);
        moviesList.add(movie4);

        for (Movie movie : moviesList){
            if (movie.getRating() >= 8) {
                System.out.println(movie.getTitle());
                System.out.println(movie.getGenre());
            }
        }*/

        //Exercício 10:
        /*Athlete athlete1 = new Athlete("Simone Biles", "Ginástica", 9.8);
        Athlete athlete2 = new Athlete("Rebeca Andrade", "Ginástica", 9.9);
        Athlete athlete3 = new Athlete("Flávia Saraiva", "Ginástica", 8.8);

        List<Athlete> athletesList = new LinkedList<>();
        athletesList.add(athlete1);
        athletesList.add(athlete2);
        athletesList.add(athlete3);

        athletesList.sort(Comparator.comparing(Athlete::getScore));
        System.out.println(athletesList.getLast().getName());
        System.out.println(athletesList.getLast().getModality());
        System.out.println(athletesList.getLast().getScore());*/
    }
}