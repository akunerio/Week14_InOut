package com.akunerio.week14_inout;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Slide 8-10 ("Restore the object" / "Try this!"): membaca kembali file teks
 * dan membangun ulang objek Book secara manual (parsing).
 * Aturan parsing harus dibuat sendiri: baris 1 = description, baris 2 = price,
 * baris 3 = author. Makin banyak atribut, makin rumit -> alasan memakai
 * serialisasi.
 */
public class BookFileReaderDemo {

    public static void main(String[] args) throws IOException {
        // Pastikan file ada: dibuat dulu oleh BookFileWriterDemo
      

        String description = "";
        double price = 0.0;
        String author = "";

        // BufferedReader membaca per baris, dibungkus di atas FileReader
        try (BufferedReader reader = new BufferedReader(new FileReader("contoh_book.txt"))) {
            String line1 = reader.readLine(); // "description = ..."
            String line2 = reader.readLine(); // "price = ..."
            String line3 = reader.readLine(); // "author = ..."

            // Ambil nilai setelah tanda "= " pada tiap baris
            description = line1.substring(line1.indexOf('=') + 1).trim();
            price = Double.parseDouble(line2.substring(line2.indexOf('=') + 1).trim());
            author = line3.substring(line3.indexOf('=') + 1).trim();
        }

        // Bangun ulang objek Book dari data hasil parsing
        Book restored = new Book(description, price, author);
        restored.display();
    }
}
