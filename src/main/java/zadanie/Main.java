package zadanie;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        List<Ksiazka> ksiazki = new ArrayList<Ksiazka>();

        ksiazki.add(new Ksiazka("Chemia Nowa Era", "Donald Trump", 1792, true));
        ksiazki.add(new Ksiazka("Jak zostac psem", "Kazimierz III Wielki", 1292, false));
        ksiazki.add(new Ksiazka("Ludki atakuja swiat", "Władysław Zaborowski", 2092, true));

        mapper.writerWithDefaultPrettyPrinter().writeValue(new File("biblioteka.json"), ksiazki);

        List<Ksiazka> odczytane = mapper.readValue(new File("biblioteka.json"), mapper.getTypeFactory().constructCollectionType(List.class, Ksiazka.class));


        System.out.println("Dostępne książki:");
        for (Ksiazka k : odczytane) {
            if (k.isDostepna()) {
                System.out.println(k);
            }
        }
    }
}
