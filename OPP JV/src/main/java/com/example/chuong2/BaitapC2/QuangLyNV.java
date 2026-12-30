package com.example.chuong2.BaitapC2;

import java.util.Scanner;

public class QuangLyNV {
    Scanner sc = new Scanner(System.in);
    private String manv;
    private String hten;
    private double luongcoban;
    private int ngaycong;
    public QuangLyNV(){
    }
    public QuangLyNV(String manv, String hten, double luongcoban, int ngaycong){
        this.manv=manv;
        this.hten=hten;
        setLuongcoban(luongcoban);
        setNgaycong(ngaycong);
    }
    public Scanner getSc() {
        return sc;
    }
    public String getManv() {
        return manv;
    }
    public String getHten() {
        return hten;
    }
    public double getLuongcoban() {
        return luongcoban;
    }
    public int getNgaycong() {
        return ngaycong;
    }
    public void setSc(Scanner sc) {
        this.sc = sc;
    }
    public void setManv(String manv) {
        this.manv = manv;
    }
    public void setHten(String hten) {
        this.hten = hten;
    }
    public void setLuongcoban(double luongcoban) {
        if (luongcoban > 0) {
            this.luongcoban = luongcoban;   
        } 
    }
    public void setNgaycong(int ngaycong) {
        if ((ngaycong > 0)) {
            this.ngaycong = ngaycong;
        }
      
    }
    public double Luongthuclinh(){
        return luongcoban * ngaycong /26;
    }
    public void hienthi(){
          System.out.println("------------");
        System.out.println("Ho ten Nhan vien: "+getHten());
        System.out.println("Ma so nhan vien: "+getManv());
        System.out.println("Luong co ban: "+getLuongcoban());
        System.out.println("Ngay cong: "+getNgaycong());
        System.out.println("Luong thuc linh: "+Luongthuclinh());
        System.out.println("------------");
    }
    public static void main(String[] args) {
        QuangLyNV ql = new QuangLyNV();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ten Nhan Vien: ");
        ql.setHten(sc.nextLine());
        System.out.print("Nhap ma so Nhan Vien: ");
        ql.setManv(sc.nextLine());
        System.out.print("Nhap luong co ban: ");
        ql.setLuongcoban(sc.nextDouble());
        System.out.print("Nhap ngay cong: ");
        ql.setNgaycong(sc.nextInt());
        ql.hienthi();
    }
}