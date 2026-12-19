package com.akunerio.week14_inout;

/**
 * Demo slide 16 & 30: menyimpan UserData dan UserSession, lalu membandingkan
 * hasilnya. Password (transient) akan bernilai null setelah di-load.
 */
public class TransientDemo {
    public static void main(String[] args) {
        SerializingClass sc = new SerializingClass();

        // UserData: semua atribut tersimpan
        sc.saveObjectToFile(new UserData("Ridwan", 25), "userdata.dat");
        UserData ud = (UserData) sc.loadObjectFromFile("userdata.dat");
        System.out.println(ud);

        // UserSession: password transient tidak tersimpan
        UserSession asli = new UserSession("ridwan", "rahasia123");
        sc.saveObjectToFile(asli, "session.dat");
        UserSession hasil = (UserSession) sc.loadObjectFromFile("session.dat");
        System.out.println("Asli : " + asli);
        System.out.println("Load : " + hasil); // password = null
    }
}
