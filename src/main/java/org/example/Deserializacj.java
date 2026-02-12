package org.example;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Deserializacj {
    public static void main(String[] args) throws Exception {
        String jsonInput = "{\"imie\":\"Anna Nowak\",\"wiek\":21,\"kierunek\":\"Matematyka\"}";
        ObjectMapper mapper = new ObjectMapper();

        // Konwersja z String na Obiekt
        Student student = mapper.readValue(jsonInput, Student.class);

        System.out.println("Imię: " + student.getImie());
        System.out.println("Kierunek: " + student.getKierunek());
    }
}