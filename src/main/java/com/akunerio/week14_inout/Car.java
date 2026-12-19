package com.akunerio.week14_inout;

import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

/**
 * Slide 36 (Step 2): class Car mengimplementasikan Externalizable buatan sendiri
 * dan memilih atribut yang disimpan/dipulihkan.
 */
public class Car implements Externalizable {

    String name; // nama mobil
    int year;    // tahun produksi

    /* constructor tanpa argumen (public) wajib ada */
    public Car() {
        super();
    }

    // Constructor dengan parameter
    Car(String n, int y) {
        name = n;
        year = y;
    }

    // Menentukan atribut yang ditulis: name lalu year
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeObject(name);
        out.writeInt(year);
    }

    // Membaca atribut dengan URUTAN yang sama seperti saat menulis
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        name = (String) in.readObject();
        year = in.readInt();
    }

    /* Mencetak field, dipakai untuk pengujian! */
    @Override
    public String toString() {
        return ("Name: " + name + "\n" + "Year: " + year);
    }
}
