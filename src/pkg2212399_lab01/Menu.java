/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nguye
 */
package pkg2212399_lab01;

import java.util.Scanner;

public class Menu { 
    public static void XuatMenu() {
        System.out.println("+-----------+--------------------+----------+");
        System.out.println("| NGAN HANG SO | 2212399@v1.0.0             |");
        System.out.println("+-----------+--------------------+----------+");
        System.out.println("| 1. Nhap CCCD                              |");
        System.out.println("| 0. Thoat                                  |");
        System.out.println("+-----------+--------------------+----------+");
    }

    public static int ChonMenu(int soMenu) {
        int chon = -1;
        Scanner sc = new Scanner(System.in);

        while (true) {
            XuatMenu();
            System.out.print("Chuc nang = ");
            chon = sc.nextInt();

            if (0 <= chon && chon <= soMenu) {
                break;
            } else {
                System.out.println("Gia tri khong hop le, vui long nhap lai!");
            }
        }
        return chon;
    }

    public static void XuLyMenu(int menu, Scanner sc) {      
        
        switch (menu) {
            case 0:
                System.out.println("0. Thoat chuong trinh");
                break;
            case 1:
                System.out.println("1. Nhap CCCD");
                ThuVien.XacThucMa(sc);
                ThuVien.KiemTraCCCD(sc);
                break;
            default:
                System.out.println("Chuc nang khong ton tai.");
                break;
        }
    }
}
