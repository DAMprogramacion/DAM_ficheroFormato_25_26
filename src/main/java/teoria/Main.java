package teoria;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        //serializar
        Gson gson = new Gson();
        Persona p1 = new Persona("manuel", 55);
        String p1Serializado = gson.toJson(p1);
        System.out.println(p1Serializado);
        //deserializar
        String json = "{\"nombre\":\"isabel\",\"edad\":61}";
        Persona p2 = gson.fromJson(json, Persona.class);
        System.out.println(p2);
        //leer desde un fichero
        FileReader fileReader = new FileReader("ficheros/persona.json");
        Persona p3 = gson.fromJson(fileReader, Persona.class);
        System.out.println(p3);
        //escribir en un fichero
        FileWriter fileWriter = new FileWriter("ficheros/personaNew.json");
        Persona p4 =  new Persona("emilio", 11);
        gson.toJson(p4, fileWriter);
        fileWriter.flush();
        fileWriter.close();
        //escribir una lista en un fichero
        List<Persona> personas = List.of(p1, p2, p3, p4);
        fileWriter = new FileWriter("ficheros/personaLista.json");
        gson.toJson(personas, fileWriter);
        fileWriter.flush();
        fileWriter.close();
        //leer una lista desde un fichero
        Type tipoLista = new TypeToken<List<Persona>>(){}.getType();
        List<Persona> lista = gson.fromJson(new FileReader("ficheros/personas.json"), tipoLista);
        lista.forEach(System.out::println);
        long personasEntre10y20Annos = obtenerNumeroPersonasPorEdad(lista, 10, 20);
        System.out.printf("Nº personas entre 10 y 20: %d%n", personasEntre10y20Annos);
    }

    private static long obtenerNumeroPersonasPorEdad(List<Persona> lista, int edad1, int edad2) {
        return lista.stream().
                filter(persona -> persona.getEdad() >= edad1 && persona.getEdad() <= edad2 ).
                count();
    }


}
