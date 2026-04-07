package ejercicios.ejercicio1;

import java.util.*;

public class Concesionario {
    private String nombreConcesionario;
    private final Map<String, Coche> coches = new HashMap<>();

    public Concesionario(String nombreConcesionario) {
        this.nombreConcesionario = nombreConcesionario;
    }

    public String getNombreConcesionario() {
        return nombreConcesionario;
    }

    public void setNombreConcesionario(String nombreConcesionario) {
        this.nombreConcesionario = nombreConcesionario;
    }
    //CRUD
    public void addCoche (Coche coche) {
        coches.put(coche.getPlate(), coche);
    }
    public void modificarCoche (Coche newCoche) {
        Coche coche = coches.get(newCoche.getPlate());
        if (coche == null)
            return;
        coche.setCarMake(newCoche.getCarMake());
        coche.setCarModel(newCoche.getCarModel());
        coche.setYear(newCoche.getYear());
    }
    public void eliminarCoche (String plate) {
        coches.remove(plate);
    }
    public Collection<Coche> getCoches() {
        return coches.values();
    }
    public Coche getCarByPlate (String plate) {
        return coches.get(plate);
    }
    public void mostrarCochesPorMatriculaYAnno(int anno) {
        coches.values().stream().
                filter(coche -> coche.getYear() > anno).
                map(Coche::getPlate).
                sorted().
                forEach(System.out::println);
    }
    public List<Coche> getCarsByMaker(String maker) {
        return coches.values().stream().
                filter(coche -> coche.getCarMake().equalsIgnoreCase(maker)).
                toList();
    }
    public long getNumbersOfCarsByModelAndMaker (String model, String maker) {
        return coches.values().stream().
                filter(coche -> coche.getCarMake().equalsIgnoreCase(maker)).
                filter(coche -> coche.getCarModel().equalsIgnoreCase(model)).
                count();

    }






}


