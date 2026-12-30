package com.example.chuong2.BaitapC2;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;
public class BTArrayList {
static Scanner sc = new Scanner(System.in);
public static void nhapn(){
ArrayList<Integer> songuyen = new ArrayList<>();
System.out.print("Nhap n: ");
int n =sc.nextInt();
for(int i=0; i < n; i++){
System.out.println("Nhap so nguyen");
songuyen.add(sc.nextInt());
}
System.out.println("So nguyen: "+songuyen );
System.out.print("So luong phan tu: "+n);
    }
public static void danhsach(){
    ArrayList<Double> ds = new ArrayList<>();
    System.out.println("Nhap so luong: ");
    Double danhsach = sc.nextDouble();
    double tong=0;
    for(int i=0; i<danhsach; i++){
    System.out.println("Nhap phan tu ds: ");
    ds.add(sc.nextDouble());
    tong += ds.get(i);
    }
    System.out.println("Tong: "+tong);
    double tbc=tong/danhsach;
    System.out.println("TBC: "+tbc);
}
public static void sinhvien(){
ArrayList<String> hoten = new ArrayList<>();
ArrayList<String> mssv = new ArrayList<>();
System.out.print("Nhap so sinh vien: ");
int sods =sc.nextInt();
sc.nextLine();
for(int i=0; i < sods; i++){
System.out.print("Nhap ho ten sinh vien: ");
hoten.add(sc.nextLine());
System.out.print("Nhap mmsv: ");
mssv.add(sc.nextLine());
}
System.out.println();
System.out.println("So luong sinh vien"+sods);
System.out.println();
for(int i=0; i<sods; i++){
System.out.println("mssv: "+mssv.get(i));
System.out.println("H.Ten: "+hoten.get(i));
System.out.println();
}
}
public static void xuat(ArrayList<?> x){
    for(int i=0; i<x.size();i++){
        System.out.println(x.get(i)+"");
    }
System.out.println();
}
public static void tanggiam(){
ArrayList<Integer> songuyen = new ArrayList<>();
System.out.print("Nhap so phan tu: ");
int n =sc.nextInt();
for(int i=0; i < n; i++){
System.out.print("Nhap so nguyen["+i+"]: ");
songuyen.add(sc.nextInt());
}
Collections.sort(songuyen);
System.out.println("Tang dan: ");
xuat(songuyen);
System.out.println("Giam dan");
Collections.reverse(songuyen);
xuat(songuyen);
    }
public static void main(String[] args) {
tanggiam();
}
}
