package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Collections;

public class Main {
    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        Student student = new Student("Jan Kowalski", 22, "Informatyka", Collections.singletonList("Spanie"));

        // Konwersja na String
        String jsonResult = mapper.writeValueAsString(student);
        System.out.println("Zserializowany JSON: " + jsonResult);

        // Zapis do pliku
        mapper.writerWithDefaultPrettyPrinter().writeValue(new java.io.File("student.json"), student);
    }
}