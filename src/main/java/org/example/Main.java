package org.example;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private final static Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args){


        List<Order> orders = new ArrayList<>();
        List<List<String>> lines = new ArrayList<>();


        FileRead reader = new FileRead("src//orderData_error.csv");
        log.info("Attempting to open file {}","src//orderData_error.csv");


        try{
           reader.fetchStream().skip(1).forEach(s-> lines.add(
                   List.of(s.split(";"))));
        } catch (IOException e) {
            log.error("No such File: {}",e.getMessage(),e);
        }


        lines.forEach(l->{

                try{orders.add(
                        new Order(
                                Integer.parseInt(l.getFirst()),
                                Integer.parseInt(l.get(1)),
                                Double.parseDouble(l.get(2))));} catch (Exception e) {
                    log.warn("Could not parse field in row: {}",l);
                }

                });



        log.info("Successful Orders: {}", orders.size());
        orders.forEach(System.out::println);


    }
}