/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tugaspbo2;

/**
 *Tugas :
 *buat class bebas dengan isi atribut dan method,
  ada method dengan nilai dan tanpa nilai balik,
  buat 2 constructor,
  pada class main buat 2 object dari masing masing constructor,
 * @author Banjarmasin123
 */
public class Main {

    public static void main(String[] args) {

        // ── Object dari Constructor 1 (default) ─────────
        Mahasiswa mhs1 = new Mahasiswa();
        mhs1.setNama("Muhammad Rizky");
        mhs1.setNpm("2410010226");
        mhs1.setUmur(19);
        mhs1.setIpk(3.8);
        mhs1.setJurusan("Teknik Informatika");


        // Set data mhs1 via method void ubahIPK
        mhs1.ubahIPK(2.8);

        mhs1.tampilkanInfo();   // method void
        System.out.println("Predikat : " + mhs1.getPredikat());
        System.out.println("Status   : " + (mhs1.isLulus() ? "Lulus" : "Tidak Lulus"));

        System.out.println();



        // ── Object dari Constructor 2 (berparameter) ────
        Mahasiswa mhs2 = new Mahasiswa(
            "Andi Pratama", "2301001",
            20, 3.75, "Teknik Informatika"
        );


        mhs2.tampilkanInfo();   // method void
        System.out.println("Predikat : " + mhs2.getPredikat());
        System.out.println("Status   : " + (mhs2.isLulus() ? "Lulus" : "Tidak Lulus"));

        System.out.println();


    }
}

