package com.akunerio.week14_inout;

import java.util.ArrayList;

/**
 * Slide 33: menyimpan BANYAK objek Book sekaligus memakai ArrayList.
 * ArrayList sudah Serializable, dan isinya (Book) juga Serializable,
 * sehingga seluruh koleksi bisa disimpan dengan satu kali writeObject.
 */
public class BookArray {
    public static void main(String[] args) {

        ArrayList<Book> kumpulanBuku = new ArrayList<Book>();
        Book item1 = new Book("sample-book_description", 24.95, "sample-author");
        Book item2 = new Book("sample-book_description2", 24.95, "sample-author2");
        Book item3 = new Book("sample-book_description3", 24.95, "sample-author3");

        // Tambahkan objek ke ArrayList
        kumpulanBuku.add(item1);
        kumpulanBuku.add(item2);
        kumpulanBuku.add(item3);

        // Simpan seluruh ArrayList ke file
        SerializingClass saveload = new SerializingClass();
        saveload.saveObjectToFile(kumpulanBuku, "contoh_objek_array.txt");

        // Load kembali; hasilnya di-cast ke ArrayList<Book>
        @SuppressWarnings("unchecked")
        ArrayList<Book> newBook =
            (ArrayList<Book>) saveload.loadObjectFromFile("contoh_objek_array.txt");

        // Telusuri (traverse) ArrayList dan tampilkan tiap buku
        for (Book item : newBook) {
            item.display();
        }
    }
}
