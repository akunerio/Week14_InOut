package com.akunerio.week14_inout;

/**
 * Interface Taxable (dipakai oleh class Book pada slide 20).
 * Slide hanya menampilkan pemakaian "taxRate" dan "calculateTax()",
 * sehingga di sini dilengkapi definisinya agar kode dapat dikompilasi.
 */
public interface Taxable {

    // Konstanta tarif pajak (10%). Field di interface otomatis public static final.
    double taxRate = 0.1;

    // Method yang wajib diimplementasikan: menghitung pajak suatu barang.
    double calculateTax();
}
