package ejercicios.ejercicio1;

import java.util.Objects;

public class Coche {
    private final String plate;
    private String carMake;
    private String carModel;
    private int year;

    public Coche(String plate, String carMake, String carModel, int year) {
        this.plate = plate;
        this.carMake = carMake;
        this.carModel = carModel;
        this.year = year;
    }

    public String getPlate() {
        return plate;
    }

    public String getCarMake() {
        return carMake;
    }

    public void setCarMake(String carMake) {
        this.carMake = carMake;
    }

    public String getCarModel() {
        return carModel;
    }

    public void setCarModel(String carModel) {
        this.carModel = carModel;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return String.format("%s,%s,%s,%d", plate, carMake, carModel, year);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Coche coche = (Coche) o;
        return Objects.equals(plate.toLowerCase(), coche.plate.toLowerCase());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(plate);
    }
}
