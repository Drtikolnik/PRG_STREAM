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




















}
