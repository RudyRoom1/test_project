package com.ssp.step;

import com.ssp.dto.MyDto;
import com.ssp.exception.CustomException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;

@Slf4j
public class MyStepdefs {
  @Autowired MyDto myDto;

  //  @DefaultDataTableEntryTransformer
  //  public Object defaultTransformer(Map<String, String> entry, Class<?> targetType) {
  //    // Automatically populates fields based on the data table
  ////    return DataTableType.defaultDataTableEntryTransformer(entry, targetType);
  //  }

  @Given("something exists")
  public void somethingExists() {
    myDto.getMyProperty();
    System.out.println("test");
    try {
      throw new CustomException("Something went wrong!");
    } catch (CustomException e) {
      log.error("Error during sleep", e);
    }

    //    Optional<String> name = Optional.ofNullable(getName(null));
    //    Optional<String> name2 = Optional.of(getName("null"));

    //    System.out.println(name.orElseGet(() -> "default value"));

    List<String> names = Arrays.asList("Alice", "Bob", "Andrew", "Anna", "Charlie");
    names.stream()
        .filter(name -> name.startsWith("A"))
        .map(String::toUpperCase)
        .collect(Collectors.toMap(name -> name, name -> name.length()));

    names.stream().max(Comparator.comparing(String::length)).orElse("def");
    names.stream().collect(Collectors.groupingBy(name -> name.startsWith("A")));
    names.stream()
        .sorted(Comparator.comparing(String::length).thenComparing(String::isBlank))
        .toList();

    List<Integer> numbers = Arrays.asList(5, 2, 9, 1, 7, 4);
    numbers.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
    String str = "banana";

    str.chars()
        .mapToObj(ch -> (char) ch)
        .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

    Map<String, String> map1 = new HashMap<>();
    map1.put("A", "Apple");
    map1.put("B", "Banana");
    map1.put("C", "Cherry");

    // Second HashMap
    Map<String, String> map2 = new HashMap<>();
    map2.put("B", "Blueberry");
    map2.put("C", "Cranberry");
    map2.put("D", "Date");

    Stream.concat(map1.entrySet().stream(), map2.entrySet().stream())
        .collect(
            Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (v1, v2) -> v1 + ", " + v2));

    map2.entrySet().stream()
        .map(entry -> entry.getKey() + " = " + entry.getValue())
        .collect(Collectors.joining(", "));

    Map<String, Integer> map3 = new HashMap<>();
    map3.put("Apple", 45);
    map3.put("Banana", 30);
    map3.put("Orange", 75);
    map3.put("Mango", 50);

    Map<String, Integer> collect =
        map3.entrySet().stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
            .collect(
                Collectors.toMap(
                    Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));

    BiFunction<Integer, Integer, Integer> sumFunction = (a, b) -> a + b;
    int sum = sumFunction.apply(5, 10);



    Predicate<String> newPredicate = s -> s.startsWith("A");
    List<String> filteredNames = names.stream().filter(newPredicate).toList();

    String newString = "fdsfdfsdfds";

    List<String> stringList = IntStream.of(1, 10).mapToObj(i -> "Item" + i).toList();

    Predicate<String> startWithA = string -> string.startsWith("A") && string.length() > 3;

    stringList.stream().filter(startWithA).toList();
  }

  private long countChar(String inputString, char target) {
    return inputString.chars().filter(c -> c == target).count();
  }

  private String reverseString(String inputString) {
    return new StringBuffer(inputString).reverse().toString();
  }

  private String getName(String name) {
    return name;
  }

  private void doSomethingRisky() throws CustomException {
    // Simulate an error
    throw new CustomException("Something went wrong!");
  }

  @Then("some result will be calculated")
  public void someResultWillBeCalculated() {
    System.out.println("test");
  }
}
