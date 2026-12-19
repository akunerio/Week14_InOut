package com.akunerio.week14_inout;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/**
 * Class Book (slide 5, 20, 22, 24, 25).
 * Turunan dari Goods, mengimplementasikan Taxable dan Serializable
 * sehingga objeknya dapat disimpan (output) ke file dan dibaca kembali (input).
 */
public class Book extends Goods implements Taxable, Serializable {

    private String author; // nama pengarang

    // Constructor default: memanggil constructor Goods, author dikosongkan
    public Book() {
        super();
        author = "";
    }

    // Constructor dengan parameter: deskripsi, harga, dan pengarang
    public Book(String desc, double harga, String pengarang) {
        super(desc, harga);       // isi atribut milik superclass
        this.author = pengarang;  // isi atribut milik Book
    }

    // Getter pengarang (dipakai pada demo penulisan file teks)
    public String getAuthor() {
        return author;
    }

    // Menghitung pajak = harga x tarif pajak (taxRate dari interface Taxable)
    public double calculateTax() {
        return getPrice() * taxRate;
    }

    // Menampilkan seluruh atribut buku ke layar
    @Override
    public void display() {
        System.out.println("author          :" + this.author);
        System.out.println("description     :" + this.getDescription());
        System.out.println("price           :" + this.getPrice());
    }

    /**
     * Slide 22: kode serialisasi dibungkus dalam method agar mudah dipakai.
     * @param ob       objek yang akan disimpan (harus Serializable)
     * @param namaFile nama file tujuan penyimpanan
     */
    public void saveObjectToFile(Object ob, String namaFile) {
        System.out.println("--> Saving book .............");
        // try-with-resources: stream otomatis ditutup (close) setelah selesai
        try (FileOutputStream f_out = new FileOutputStream(namaFile);
             ObjectOutputStream obj_out = new ObjectOutputStream(f_out)) {
            obj_out.writeObject(ob); // tulis objek ke file
        } catch (Exception e) {
            System.out.println(e.toString());
            System.exit(1);
        }
    }

    /**
     * Slide 24: membaca (de-serialisasi) objek dari file.
     * @param namaFile nama file sumber data
     * @return objek hasil baca; harus di-cast ke tipe aslinya
     */
    public Object loadObjectFromFile(String namaFile) {
        Object obj = new Object();
        System.out.println("Loading saved data ....... ");
        try (FileInputStream f_in = new FileInputStream(namaFile);
             ObjectInputStream obj_in = new ObjectInputStream(f_in)) {
            obj = obj_in.readObject(); // baca objek dari file
        } catch (Exception e) {
            System.out.println(e.toString());
            System.exit(1);
        }
        return obj;
    }

    /**
     * Slide 25: program utama untuk menyimpan dan me-load objek Book.
     */
    public static void main(String[] args) {
        /************************ objek yang akan disimpan **********************/
        Book item1 = new Book("sample-book_description", 24.95, "sample-author");

        /************************ Simpan objek ke file ******************/
        item1.saveObjectToFile(item1, "book.dat");

        /************************ Load objek yang telah disimpan *****************/
        Object obj = item1.loadObjectFromFile("book.dat");
        Book loadBook = new Book();
        loadBook = (Book) obj; // cast kembali ke tipe Book
        loadBook.display();
    }
}
