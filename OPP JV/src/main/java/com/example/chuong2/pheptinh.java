package main.java.com.example.chuong2;
import java.util.Scanner;
public class pheptinh {
int x,y;
public pheptinh(){
}
public pheptinh(int x,int y){
    this.x=x;
    this.y=y;
}
int tong(){
    int tong=x+y;
    return tong;
}
void nhap(){
    Scanner sc=new Scanner(System.in);
    System.out.println("nhap x:");
    x=sc.nextInt();
    System.out.println("nhap y:");
    y=sc.nextInt();
}
public void xuat(){
    System.out.println("Tong: " + tong());
}
public static void main(String[] args) {
    pheptinh pt=new pheptinh();
    pt.nhap();
    pt.xuat();
}
}
