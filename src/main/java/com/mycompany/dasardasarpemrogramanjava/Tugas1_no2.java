/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dasardasarpemrogramanjava;

/**
 *Buatlah algoritma dalam Bahasa Java Anda akan diberi hadiah jika rangking 1 dikelas 
dan naik kelas, yang dapat ditulis sebagai ekspresi: (rangking == 1) && (naikKelas) 
 * @author Lenovo
 */

import java.util.Scanner;

public class Tugas1_no2 {
    public static void main(String[] args) {
        Scanner myObj = new Scanner(System.in);
    
        System.out.println("masukkan ranking: ");
        int rangking = myObj.nextInt();
    
        System.out.println("naik kelas atau tidak (true(ya)/false(tidak)): ");
        boolean naikKelas = myObj.nextBoolean();
    
        boolean hadiah = (rangking == 1) && (naikKelas);
        System.out.println("DIberi hadiah? " + hadiah);
    
        myObj.close();
    
    }
}

