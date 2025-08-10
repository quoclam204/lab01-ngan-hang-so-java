/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg2212399_lab01;

import java.util.Scanner;

/**
 *
 * @author nguye
 */
public class Main {
    
    public static void main(String[] args) {
        
        try (Scanner sc = new Scanner(System.in)) {
            int soMenu = 2, menu;
            do {
                menu = Menu.ChonMenu(soMenu);
                Menu.XuLyMenu(menu, sc);
                
            } while (menu != 0); // Duy trì vòng lặp cho đến khi người dùng chọn thoát (menu == 0)
        }        
       
    }
}
