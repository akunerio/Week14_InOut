package com.akunerio.week14_inout;

/**
 * Slide 16: contoh class yang dapat diserialisasi dengan
 * "implements java.io.Serializable". Interface ini tidak punya method,
 * hanya sebagai penanda bahwa objeknya aman diserialisasi.
 */
public class UserData implements java.io.Serializable {

    String name; // nama pengguna
    int age;     // umur pengguna

    public UserData(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "UserData [name=" + name + ", age=" + age + "]";
    }
}
