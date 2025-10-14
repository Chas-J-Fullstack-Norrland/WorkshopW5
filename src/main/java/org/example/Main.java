package org.example;

import java.io.IOException;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        FileRead reader = new FileRead("src//orderData_error.csv");

        try{
            reader.fetchStream().forEach(System.out::println);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}