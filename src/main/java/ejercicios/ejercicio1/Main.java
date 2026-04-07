package ejercicios.ejercicio1;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.List;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        //creo un objeto concesionrio
        Concesionario concesionario = new Concesionario("VC");
        //creo una lista de objetos coches List<Coche> cochesList
        Gson gson = new Gson();
        Type tipoLista = new TypeToken<List<Coche>>(){}.getType();
        List<Coche> cochesList = gson.fromJson(new FileReader("ficheros/cars.json"), tipoLista);
        //añadimos los coches al concesionario
        int contador = 0;
        for (Coche coche : cochesList) {
            System.out.printf("Añadiendo coche.....%s%n", coche);
            contador++;
            concesionario.addCoche(coche);
        }
        System.out.printf("%nAñadidos %d coches%n", contador);
        //comprobamos desde el metodo del concesario
        concesionario.getCoches().forEach(System.out::println);
        //nº coches Hyundai Genesis
        long numeroCoches = concesionario.getNumbersOfCarsByModelAndMaker("Genesis" , "Hyundai");
        System.out.printf("Nº coches Hyundai Genesis %d%n", numeroCoches);
        //cambiar el coche IQZ4950,Volkswagen,Touareg,2006 sea Seat
        Coche newCoche = new Coche("IQZ4950", "Seat","Touareg",2006);
        concesionario.modificarCoche(newCoche);
        Coche cocheCambiado = concesionario.getCarByPlate("IQZ4950");
        System.out.printf("Coche modificado %s%n", cocheCambiado);
        //eliminar coche
        concesionario.eliminarCoche("IQZ4950");
        Coche cocheEliminado = concesionario.getCarByPlate("IQZ4950");
        System.out.printf("Coche eliminado %s%n", cocheEliminado);
        //coches Seat
        concesionario.getCarsByMaker("Hyundai").forEach(System.out::println);
        //mostrar en consola matriculas por fabricante
        concesionario.mostrarCochesPorMatriculaYAnno(2010);


    }
}
