package com.akunerio.week14_inout;

import java.io.Serializable;

/**
 * Superclass Goods (slide 19).
 * Superclass HARUS ikut implements Serializable, kalau tidak maka
 * atribut milik superclass (description, price) tidak akan tersimpan
 * saat objek subclass-nya (Book) diserialisasi.
 */
public class Goods implements Serializable {

    private String description; // deskripsi barang
    private double price;       // harga barang

    // Constructor default: nilai awal kosong
    public Goods() {
        description = "";
        price = 0.0;
    }

    // Constructor dengan parameter: mengisi deskripsi dan harga
    public Goods(String desc, double harga) {
        description = desc;
        price = harga;
    }

    // Menampilkan deskripsi dan harga ke layar
    public void display() {
        System.out.println(getDescription() + " " + getPrice());
    }

    // Getter deskripsi
    public String getDescription() {
        return description;
    }

    // Getter harga
    public double getPrice() {
        return price;
    }
}
