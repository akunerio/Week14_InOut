package com.akunerio.week14_inout;

import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;

/**
 * Slide 35 (Step 1): interface buatan sendiri yang extends Serializable.
 * Dua method di bawah wajib diimplementasikan oleh setiap class yang
 * memakai interface ini, sehingga kita dapat memilih atribut mana saja
 * yang disimpan (writeExternal) dan dipulihkan (readExternal).
 *
 * Catatan: nama sama dengan java.io.Externalizable, tetapi karena berada di
 * package yang sama, interface inilah yang dipakai di package "inputoutput".
 */
public interface Externalizable extends Serializable {

    // Tulis atribut terpilih ke stream
    void writeExternal(ObjectOutput out) throws IOException;

    // Baca atribut terpilih dari stream (urutan harus sama dengan saat menulis)
    void readExternal(ObjectInput in) throws IOException, ClassNotFoundException;
}
