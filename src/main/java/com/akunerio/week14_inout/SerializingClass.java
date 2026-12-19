package com.akunerio.week14_inout;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Slide 26: class khusus untuk proses simpan/load objek (modularitas).
 * Bisa dipakai untuk objek apa pun selama objek tersebut Serializable.
 */
public class SerializingClass {

    // Menyimpan objek "ob" ke file "namaFile"
    public void saveObjectToFile(Object ob, String namaFile) {

        System.out.println("--> Saving book .............");
        try {
            // Aliran byte ke file
            FileOutputStream f_out = new FileOutputStream(namaFile);
            // Aliran khusus objek, dibungkus di atas FileOutputStream
            ObjectOutputStream obj_out = new ObjectOutputStream(f_out);
            obj_out.writeObject(ob); // serialisasi objek
            obj_out.close();         // tutup stream agar data tuntas tertulis
        } catch (Exception e) {
            System.out.println(e.toString());
            System.exit(1);
        }
    }

    // Membaca objek dari file "namaFile"
    public Object loadObjectFromFile(String namaFile) {
        Object obj = new Object();
        System.out.println("Loading saved data ....... ");

        try {
            FileInputStream f_in = new FileInputStream(namaFile);
            ObjectInputStream obj_in = new ObjectInputStream(f_in);
            obj = obj_in.readObject(); // de-serialisasi objek
            obj_in.close();            // tutup stream
        } catch (Exception e) {
            System.out.println(e.toString());
            System.exit(1);
        }

        return obj;
    }
}
