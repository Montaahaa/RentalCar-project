/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package CarAgent;

/**
 *
 * @author Montaha
 */
import java.util.ArrayList;

public class Parc {
    ArrayList<Car> cars;
    public Parc() {
    }
    public Parc(ArrayList<Car> cars) {
        this.cars = new ArrayList<>();
    }
    void addCar(Car car) {
        cars.add(car);
    }
    void removeCar(Car car) {
        cars.remove(car);
    }
    void searchCar(Car car) {
        cars.indexOf(car);
    }
    void showCars() {
        for (Car car : cars) {
            System.out.println(car);
        }
    }


}
