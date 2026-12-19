/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.akunerio.week14_inout;

/**
 *
 * @author luliou
 */
public class Week14_InOut {

    public static void main(String[] args) throws Exception {
        System.out.println("=== 1. Tulis file teks (FileWriter) ===");
        BookFileWriterDemo.main(args);
        System.out.println("\n=== 2. Baca file teks & parsing manual ===");
        BookFileReaderDemo.main(args);
        System.out.println("\n=== 3. Serialisasi Book ===");
        Book.main(args);
        System.out.println("\n=== 4. Serialisasi ArrayList<Book> ===");
        BookArray.main(args);
        System.out.println("\n=== 5. UserData & transient ===");
        TransientDemo.main(args);
        System.out.println("\n=== 6. Car (Externalizable buatan sendiri) ===");
        MainCar.main(args);
    }
}
