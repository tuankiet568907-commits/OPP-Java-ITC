package com.example.chuong2.QuangLySinhVien;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

public class SinhVien {
Scanner sc = new Scanner(System.in);
    private ArrayList<String> list;
    public SinhVien(){
        this.list = new ArrayList<>();
    }
    public SinhVien(ArrayList<String> list){
        this.list = list;
    }
    public ArrayList<String> getList() {
        return list;
    }
    public void setList(ArrayList<String> list) {
        this.list = list;
    }
    public void nhap(){
        System.out.print("Nhap so luong: ");
        int n = sc.nextInt();
        sc.nextLine();
        for( int i=0;i<n;i++){
            System.out.println("Nhap ho ten thu ["+i+1+"]: ");
            String hoten = sc.nextLine();
            list.add(hoten);
        }
    }
    public void xuat(){
        for(int i=0; i<list.size();i++){
            System.out.println(list.get(i));
        }
    }
    public void ngaunhien(){
        Collections.shuffle(list);
        xuat();
    }
    public void sapxep() {
    Collections.sort(list);
    Collections.reverse(list);
    xuat();
}
public void xoa(){
    System.out.print("Nhap ho ten can xoa: ");
    String hoten = sc.nextLine();
    boolean timthay = false;
    for(int i=0; i<list.size();i++){
        if(list.get(i).equalsIgnoreCase(hoten)){
            list.remove(i);
            timthay=true;
            System.out.println("Da xoa phan tu: "+i);
            break;
        }
    }
    if (timthay=false) {
    System.out.println("Khong tim thay pahn tu co ten: "+hoten);   
    }
}
public void  menu(){
    int chon;
    do{
        System.out.println("========== MENU ==========");
        System.out.println("1. Nhap danh sach");
        System.out.println("2. Xuat danh sach");
        System.out.println("3. Xuat ngau nhien");
        System.out.println("4. Sap xep giam dan");
        System.out.println("5. Tim va xoa ho ten");
        System.out.println("6. Ket thuc");
        System.out.print("Nhap lua chon: ");
        chon = sc.nextInt();
        sc.nextLine();
        switch (chon) {
            case 1:
                nhap();
                break;
            case 2:
                xuat();
                break;
            case 3:
                ngaunhien();
                break;
            case 4:
                sapxep();
                break;
            case 5:
                xoa();
                break;
            case 6:
                System.out.println("Ket thuc");
            default:
                System.out.println("Lua chon sai vui long nhap lai");
        }
    }
    while(chon!=6);
}
}