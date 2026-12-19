package com.akunerio.week14_inout;

import java.io.FileWriter;
import java.io.IOException;

/**
 * Slide 6-7: menyimpan atribut objek Book ke FILE TEKS memakai FileWriter.
 * Slide asli belum lengkap (bagian author berupa komentar dan ada spasi
 * berlebih pada " price"), di sini dilengkapi agar sesuai output slide 7.
 *
 * Output file: contoh_book.txt
 *   description = sample-book_description
 *   price = 24.95
 *   author = sample-author
 */
public class BookFileWriterDemo {

    public static void main(String[] args) throws IOException {
        String fileName = "contoh_book.txt";
        Book buku = new Book("sample-book_description", 24.95, "sample-author");
        FileWriter writer = new FileWriter(fileName);

        // Satu atribut per baris; "\n" = pindah baris
        writer.write("description = " + buku.getDescription() + " \n");
        writer.write("price = " + buku.getPrice() + "\n");
        writer.write("author = " + buku.getAuthor() +"\n"); // bagian "do the same for author"
        writer.close(); // wajib ditutup supaya data benar-benar tertulis
        System.out.println("File " + fileName + " berhasil ditulis.");
    }
}
