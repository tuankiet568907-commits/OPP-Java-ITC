package com.example.chuong2.BaitapC2;

import java.util.Scanner;
public class sinhvien {
int mssv;
String hoten;
public sinhvien(int mssv, String hoten){
    this.mssv=mssv;
    this.hoten=hoten;
}
    public sinhvien(){
    }
public void nhap(){
    Scanner sc=new Scanner(System.in);
    System.out.println("Nhap mssv:");
    mssv=sc.nextInt();
    sc.nextLine();
    System.out.println("Nhap ho ten:");
    hoten=sc.nextLine();
}
public void xuat(){
    System.out.println("MSSV:"+mssv);
    System.out.println("Ho ten:"+hoten);
}
public static void main(String[] args) {
    sinhvien sv = new sinhvien();
    sv.nhap();
    sv.xuat();
}
}
