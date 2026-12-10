package main.java.com.example.chuong2;
import java.util.Scanner;
public class HCN {
int dai, rong;
public HCN() {
}
public HCN(int dai, int rong) {
    this.dai = dai;
    this.rong = rong;
}
int dientich() {
    int dientich = dai * rong;
    return dientich;
}
public void nhap() {
    Scanner sc = new Scanner(System.in);
    System.out.println("Nhap dai:");
    dai = sc.nextInt();
    System.out.println("Nhap rong:");
    rong = sc.nextInt();
}
void isSquare() {
    if (dai == rong) {
        System.out.println("Day la hinh vuong");
    } else {
        System.out.println("Day khong phai la hinh vuong");
    }
}
public void xuat() {
    System.out.println("Dai: " + dai);
    System.out.println("Rong: " + rong);
    System.out.println("Dien tich: " + dientich());
    isSquare();
}
public static void main(String[] args) {
    HCN hcn = new HCN();
    hcn.nhap();
    hcn.xuat();
}
}
