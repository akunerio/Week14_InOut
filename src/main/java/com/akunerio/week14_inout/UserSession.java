package com.akunerio.week14_inout;

/**
 * Slide 30: menyimpan password? Gunakan modifier "transient".
 * Atribut transient TIDAK ikut diserialisasi; saat dibaca kembali
 * nilainya kembali ke default (null untuk String).
 */
public class UserSession implements java.io.Serializable {

    String username;          // ikut tersimpan
    transient String password; // TIDAK tersimpan (aman)

    public UserSession(String username, String password) {
        this.username = username;
        this.password = password;
    }

    @Override
    public String toString() {
        return "UserSession [username=" + username + ", password=" + password + "]";
    }
}
