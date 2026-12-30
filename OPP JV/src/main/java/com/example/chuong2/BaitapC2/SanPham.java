package com.example.chuong2.BaitapC2;
import java.util.Scanner;
public class SanPham {
    private String tenSP;
    private double giaSP;
    private double giamGia;
    public SanPham() {
        tenSP = "";
        giaSP = 0;
        giamGia = 0;
    }
    public SanPham(String tenSP, double giaSP, double giamGia) {
        this.tenSP = tenSP;
        this.giaSP = giaSP;
        this.giamGia = giamGia;
    }
    public SanPham(String tenSP, double giaSP) {
        this.tenSP = tenSP;
        this.giaSP = giaSP;
        this.giamGia = 0;
    }
    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }
    public void setGiaSP(double giaSP) {
        this.giaSP = giaSP;
    }
    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }
    public String getTenSP() {
        return tenSP;
    }
    public double getGiaSP() {
        return giaSP;
    }
    public double getGiamGia() {
        return giamGia;
    }
    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap ten san pham:");
        setTenSP(sc.nextLine());
        System.out.println("Nhap gia san pham:");
        setGiaSP(sc.nextDouble());
        System.out.println("Nhap giam gia:");
        setGiamGia(sc.nextDouble());
        sc.nextLine();
    }
    public double getthuenhapkhau() {
        return getGiaSP() * 0.1;

    }
    public void xuat() {
        System.out.println("Ten san pham: " + getTenSP());
        System.out.println("Gia san pham: " + getGiaSP());
        System.out.println("Thue nhap khau: " + getthuenhapkhau());
      if (getGiamGia() > 0 && getGiamGia() <= 100) {
        System.out.println("Gia sau giam gia: " + (getGiaSP() - (getGiaSP() * getGiamGia() / 100)));
      }
      else {
        setGiamGia(0);
      }
    }
    public static void main(String[] args) {
        SanPham sp1 = new SanPham();
        SanPham sp2 = new SanPham();
        System.out.println("Nhap thong tin san pham 1:");
        sp1.nhap();
        System.out.println("Nhap thong tin san pham 2:");
        sp2.nhap();
        System.out.println("Thong tin san pham 1:");
        sp1.xuat();
        System.out.println("Thong tin san pham 2:");
        sp2.xuat();
    }
}