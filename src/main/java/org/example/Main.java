package org.example;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {



    public static void main(String[] args) {
        List<Order> orders = new ArrayList<>();
        List<List<String>> lines = new ArrayList<>();

        FileRead reader = new FileRead("src//orderData_error.csv");

        try{
           reader.fetchStream().skip(1).forEach(s-> lines.add(
                   List.of(s.split(";"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        lines.forEach(l->{

                try{orders.add(
                        new Order(
                                Integer.parseInt(l.getFirst()),
                                Integer.parseInt(l.get(1)),
                                Double.parseDouble(l.get(2))));} catch (Exception e) {
                    System.err.println("Could not parse number "+e);
                }

                });




        orders.forEach(System.out::println);


    }
}