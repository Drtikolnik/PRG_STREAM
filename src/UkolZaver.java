import java.awt.print.Book;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class UkolZaver{
    void main(){

        /// UKOL 1111111------------------------------------------------------------------------------------------------
        System.out.println("--- 1 ---");
        List<Integer> results = List.of(45, 78, 92, 60, 30, 89, 100, 55);

        // A
        IO.println("--A--");
        Predicate<Integer> biggerThan90 = s -> s > 90;
        results.stream()
                .filter(biggerThan90)
                .forEach(System.out::println);

        //B
        IO.println("--B--");
        double avarage = results.stream()
                .collect(Collectors.averagingInt(Integer::intValue));
                //.mapToInt(x -> x)
                //.average().orElse(0);
        System.out.println(avarage);

        //C
        IO.println("--C--");
        Function<Integer, String> toText = s -> "Cislo: " +s; // prevede na text






        /// UKOL 2222222------------------------------------------------------------------------------------------------
        System.out.println("--- 2 ---");
        String text = "Stream API v jazyce Java je mocný nástroj.";

        //A
        List<String> slova = List.of(text.split(" ")); // rozdělí větu na samostatna slova
        Predicate<String> delka5 = s-> s.length()>=5; // filtr mensi nez 5
        Consumer<String> print =  System.out::println;

        slova.stream()
                .filter(delka5)
                .forEach(print);

        //B
        Function<String, Integer> toInteger = s -> s.length();

        List<Integer> delkySlov = slova.stream()
                .map(toInteger)
                .toList();
        System.out.println(delkySlov);

        //C
        Function<String, String> toUppercase = s -> s.toUpperCase();
        Predicate<String> delka4 = s-> s.length()>=4;

        List<String> novaSlova = slova.stream()
                .filter(delka4)
                .map(toUppercase)
                .toList();
        System.out.println(novaSlova);






        /// UKOL 3333333------------------------------------------------------------------------------------------------
        System.out.println("--- 3 ---");
        List<String> entries = List.of("Anna:1234", "Petr:6789", "Karel:1357", "Anna:4321");

        //A
        Function<String, String> split = s -> s.split(":")[0];

        List<String> uniqueNames = entries.stream()
                .map(split)
                .distinct()
                .toList();
        System.out.println(uniqueNames);

        //B


        //C






        /// UKOL 5555555------------------------------------------------------------------------------------------------
        System.out.println("--- 3 ---");
        List<Book> books = List.of(
                new Book("Java základy", 300),
                new Book("Stream API", 180),
                new Book("Algoritmy", 400),
                new Book("Testování", 50)
        );

        //A
        books.stream()
                .filter(x->x.pages>200);

        //B


        //C





























    }


class Book{
        String title;
        int pages;
        public Book(String title, int pages){
            this.title = title;
            this.pages = pages;
        }
}























}
