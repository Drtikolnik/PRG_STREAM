void main() {







//ukol1
    List<String> names = Arrays.asList("Anna", "Petr", "Karel");
    names.stream().filter(name -> name.startsWith("A")).forEach(System.out::println);

    List<Integer> ints = Arrays.asList(1,2,3,4,5,6,7,8,10);
    ints.stream().filter(x -> x%2 == 0).forEach(System.out::println);


//ukol2
    IntStream.range/*Closed*/(10, 20).filter(x-> x%3==0).forEach(System.out::println);
    double avg = IntStream.rangeClosed(10, 20).average().orElse(0);
    System.out.println(avg);


//ukol3
    List<String> names2 = Arrays.asList("Anna", "Petr");
    names2.stream()
            .map(String::toUpperCase)
            .forEach(System.out::println);

    names2.stream()
            .map(String::length)
            .forEach(System.out::println);

    //4b
    List<String> longUpperCase = names.stream()
            .filter(name-> name.length() >= 4)
            .map(String::toUpperCase)
            .toList();
    System.out.println(longUpperCase);


//ukol 4 - Collector
    List<String> aNames = names.stream()
            .filter(name-> name.startsWith("A"))
            .collect(Collectors.toList());
    System.out.println(aNames);

    List<String> FirstLetter =  names.stream()
            .map(name-> name.substring(0, 1))
            .collect(Collectors.toList());
    System.out.println(FirstLetter);


    //4b - joining
    String joined = names.stream()
            .collect(Collectors.joining(", "));
    System.out.println(joined);


//ukol 5 - count
    long count = names.stream()
            .filter(name -> name.length() > 3)
            .count();
    System.out.println(count);

    long count2 = names.stream()
            .filter(name -> name.startsWith("A"))
            .count();
    System.out.println(count2);

    boolean  hasE = names.stream()
            .anyMatch(name -> name.contains("e")||name.contains("E"));
    System.out.println(hasE);

///OPTIONAL-------------------------------------------------------------------------------------------------------------

    //optional s hodnotou
    Optional<String> name = Optional.of("Petr");
    String a = name.orElse("nic");
    //prazdny optional
    Optional<String> empty = Optional.empty();
    String b = empty.orElse("nic");

    //
    name.ifPresent(n -> System.out.println("Jméno:" + n));

    String uppper = name.map(String::toUpperCase).orElse("NIC");
    System.out.println(uppper);

///ukol 1 - findFirst
    //ukazka
    Optional<String> first = names.stream().findFirst();

    //A
    Optional<String> first2 = names.stream()
            .filter(n-> n.length() > 3)
            .findFirst();

    first2.ifPresent(System.out::println);

    //B
    names.stream()
            .filter(n->n.length() >3)
            .limit(3)
            .forEach(System.out::println);



/// DALŠÍ OPERACE

    //.sorted();






///ZÁVĚR----------------------------------------------------------------------------------------------------------------

    List<Person> people = new ArrayList<>();
    people.add(new Person("Anna",10));
    people.add(new Person("Petr",20));
    people.add(new Person("Karel",30));
    people.add(new Person("Pavel",40));
    people.add(new Person("Ultron",50));
    people.add(new Person("Lindeman",60));
    people.add(new Person("Churchill",60));
    people.add(new Person("Rosevelt",60));
    people.add(new Person("Stalina",60));
    people.add(new Person("Beneš",60));


    Predicate<Person> vek = person -> person.getAge() > 18;
    Predicate<Person> vekLess = person -> person.getAge() < 18;
    Supplier<List<Person>> personFactory = ArrayList::new;
    List<Person> nad18 = personFactory.get();
    List<Person> pod18 = personFactory.get();


      people.stream()
            .filter(vek)
            .sorted(Comparator.comparing(Person::getAge))
            .forEach(System.out::println);

      long adults = people.stream()
              .filter(vek)
              .count();
      long minors = people.size() - adults;

    double prumVek = people.stream().mapToInt(Person::getAge).average().orElse(0.0);
    System.out.println(prumVek);

    List<Person> moreThen18 = people.stream()
            .filter(vek)
            .toList();

    List<Person> lessThen18 = people.stream()
            .filter(vekLess)
            .toList();

    System.out.println(moreThen18);
    System.out.println(lessThen18);





///FUNKČNÍ ROZHRANÍ-----------------------------------------------------------------------------------------------------

    ///PREDICATE------
    //vzor
    Predicate<String> longName = s -> s.length() > 3;
    System.out.println(longName.test("Anna"));
    //vzor

    /// ukol 1 - sude cislo
    Predicate<Integer> sudeCislo = s -> s%2 == 0;
    IntStream.rangeClosed(1, 10)
            .boxed()
            .filter(sudeCislo)
            .forEach(System.out::println);



    ///FUNCION------
    //vzor
    Function<String, Integer> lengthFn = s -> s.length();
    System.out.println(lengthFn.apply("Anna"));
    //vzor

    /// ukol 1 - int na text
    Function<Integer, String> cisloNaText = s -> "Cislo: " +s;
    List<Integer> numbers = List.of(1,2,3,4,5);

    numbers.stream()
            .map(cisloNaText)
            .forEach(System.out::println);



    ///CONSUMER------
    //vzor
    Consumer<String> printer = s-> System.out.println("->" +s);
    printer.accept("Ahoj");
    //vzor

    /// ukol 1 - vypis ve formatu
    Consumer<Integer> printCislo = s-> System.out.println("[" +s+ "]");
    List<Integer> listCisel = List.of(3, 7, 10);

    listCisel.stream()
            .forEach(System.out::println);




    ///SUPPLIER------
    //vzor
    Supplier<Double> randomGen = ()-> Math.random();
    System.out.println(randomGen.get());
    //vzor

    /// ukol 1 - vypis ve formatu
    Supplier<Integer> randomInt = ()-> (int) (Math.random() * (100-1) +1);
    System.out.println(randomGen.get());

    Stream.generate(randomInt)
            .limit(5)
            .forEach(System.out::println);





    ///COMPARATOR------
    //vzor
    Comparator<String> byLength = (s1, s2) -> a.length() - b.length();
    //vzor

    /// ukol 1 - vypis ve formatu
    Comparator<String> vf = (c, d) -> a.length() - b.length();

    List<String> jmena = List.of("Anna", "Petr", "Karel", "Pavel", "Ultron");
    names.stream()
            .sorted(byLength)
            .forEach(System.out::println);






    ///FINAL KOMPLEXNÍ ZADÁNÍ-------------------------------------------------------------------------------------------

    Predicate<Integer> divideBy5 = s -> s%5 == 0; // vybere cisla deliteln 5
    Function<Integer, String> toText = s -> "Cislo: " +s; // prevede ns text
    Comparator<String> byLengthInt = (int1String, int2String) -> int1String.length() - int2String.length(); // seradi texty podle velikosti
    Consumer<String> print = s -> System.out.println("->" +s); // vypise

    //List<Integer> cisla = List.of(IntStream.rangeClosed(1, 50));
    IntStream.rangeClosed(1, 50).boxed()
            .filter(divideBy5)
            .map(toText)
            .sorted(byLengthInt)
            .forEach(print);















}
