package main.java.com.example.chuong2;
import java.util.Scanner;
public class Student {
String ten;
float diemtoan, diemhoa;
public Student() {
}
public Student(String ten, float diemtoan, float diemhoa) {
    this.ten = ten;
    this.diemtoan = diemtoan;
    this.diemhoa = diemhoa;
}
public float diemTB() {
    float diemTB = (diemtoan + diemhoa) / 2;
    return diemTB;
}
public void nhap() {
    Scanner sc = new Scanner(System.in);
    System.out.println("Nhap ten:");
    ten = sc.nextLine();
    System.out.println("Nhap diem toan:");
    diemtoan = sc.nextFloat();
    System.out.println("Nhap diem hoa:");
    diemhoa = sc.nextFloat();
}
public void xuat() {
    System.out.println("Ten: " + ten);
    System.out.println("Diem toan: " + diemtoan);
    System.out.println("Diem hoa: " + diemhoa);
    System.out.println("Diem trung binh: " + diemTB());
}
public static void main(String[] args) {
    Student sv = new Student();
    sv.nhap();
    sv.xuat();
}
}