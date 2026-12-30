package com.example.chuong2.BaitapC2;

import java.util.Scanner;

public class HCN2 {
    private double dai;
    private double rong;
public HCN2(){
}
public HCN2(double dai, double rong){
    setDai(dai);
    setRong(rong);
}
public double getDai() {
    return dai;
}
public double getRong() {
    return rong;
}
public void setDai(double dai) {
    if ((dai>0)) {
    this.dai = dai;
    }
}
public void setRong(double rong) {
   if(rong > 0){
    this.rong = rong;
   } 
}
public double chuvi(){
    return (dai+rong)*2;
}
public double dientich(){
    return dai*rong;
}
public boolean ktra(){
    if(dai==rong){
        return true;
    }
    else{
        return false;
    }
}
public void xuat(){
    System.out.println("Chieu dai: "+getDai());
    System.out.println("Chieu rong: "+getRong());
    System.out.println("chu vi: "+chuvi());
    System.out.println("Dien tich: "+dientich());
    if (ktra()==true) {
        System.out.println("La hinh vuon");
    }
    else{
        System.out.println("Khong phai hinh vuon");
    }
}
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    HCN2 hcn2 = new HCN2();
    System.out.print("Nhap chieu dai: ");
    hcn2.setDai(sc.nextDouble());
    System.out.print("Nhap chieu rong: ");
    hcn2.setRong(sc.nextDouble());
    hcn2.xuat();

}
}
