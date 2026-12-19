package com.akunerio.week14_inout;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Slide 37: simpan dan restore objek Car (caranya sama seperti sebelumnya).
 */
public class MainCar {

    public static void main(String args[]) {

        Car car = new Car("Chevrolet-All New Captiva", 2011);
        Car newCar = null;

        // serialize the car (simpan ke file "tmp")
        try {
            FileOutputStream fo = new FileOutputStream("tmp");
            ObjectOutputStream so = new ObjectOutputStream(fo);
            so.writeObject(car);
            so.flush();
            so.close();
        } catch (Exception e) {
            System.out.println(e);
            System.exit(1);
        }

        // de-serialize the Car (baca dari file "tmp")
        try {
            FileInputStream fi = new FileInputStream("tmp");
            ObjectInputStream si = new ObjectInputStream(fi);
            newCar = (Car) si.readObject();
            si.close();
        } catch (Exception e) {
            System.out.println(e);
            System.exit(1);
        }

        /* Print out the original and new car information */
        System.out.println("The original car is ");
        System.out.println(car);
        System.out.println("The new car is ");
        System.out.println(newCar);
    }
}
