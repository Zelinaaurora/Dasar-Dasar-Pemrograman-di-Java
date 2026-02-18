/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.dasardasarpemrogramanjava;

/**
 *
 * @author Lenovo
 */

import java.util.Scanner;

public class Tugas1_no1 {

    public static void main(String[] args) {
        Scanner myObj = new Scanner(System.in);
        
        //input
        System.out.println("masukkan bilangan pecahan 1: ");
        float bilangan1 = myObj.nextFloat();
        System.out.println("Masukkan bilangan pecahan 2: ");
        float bilangan2 = myObj.nextFloat();
        System.out.println("Masukkan bilangan pecahan 3: ");
        float bilangan3 = myObj.nextFloat();
        
        //operasi
        float penjumlahan = bilangan1 + bilangan2 + bilangan3;
        float pengurangan = bilangan1 - bilangan2 - bilangan3;
        float perkalian = bilangan1 * bilangan2 * bilangan3;
        float pembagian = bilangan1/bilangan2/bilangan3;
        
        //output
        System.out.println("Hasil penjumlahan: " + penjumlahan);
        System.out.println("Hasil pengurangan: " + pengurangan);
        System.out.println("Hasil perkalian: " + perkalian);
        System.out.println("Hasil pembagian: " + pembagian);
    
        myObj.close();
    }
}
