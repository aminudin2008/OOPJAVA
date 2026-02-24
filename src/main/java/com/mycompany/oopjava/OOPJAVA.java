package com.mycompany.oopjava;
//import
import java.util.Scanner;

public class OOPJAVA 
{    
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Masukan umur anda : ");
        
        int umur = sc.nextInt();
        if(umur>20)
        {
            System.out.println("dewasa");
        }
        else
        {
            System.out.println("anak kecil");
        }

    }
}
