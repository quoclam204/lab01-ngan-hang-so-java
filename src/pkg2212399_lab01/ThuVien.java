/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author nguye
 */
package pkg2212399_lab01;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ThuVien {

    // Tạo mã xác thực nâng cao
    public class RandomString {

        static String getAlphaNumericString(int n) {

            String AlphaNumericString = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                    + "0123456789"
                    + "abcdefghijklmnopqrstuvxyz";

            StringBuilder sb = new StringBuilder(n);

            for (int i = 0; i < n; i++) {

                int index
                        = (int) (AlphaNumericString.length()
                        * Math.random());

                sb.append(AlphaNumericString
                        .charAt(index));
            }

            return sb.toString();

        }
    }

    // Xử lý xác thực 
    public static void XacThucMa(Scanner sc) {
        //size
        String ma = RandomString.getAlphaNumericString(6);

        System.out.println("Ma xac thuc: " + ma);
        while (true) {
            System.out.print("Nhap ma xac thuc: ");
            if (sc.hasNextLine()) {
                String nhapMa = sc.nextLine();
                if (nhapMa.equals(ma)) {
                    System.out.println("Xac thuc thanh cong!");
                    break;
                } else {
                    System.out.println("Ma xac thuc khong dung. Vui long thu lai.");
                }
            }
        }
    }

    // Hàm kiểm tra CCCD
    public static void KiemTraCCCD(Scanner sc) {
        while (true) {
            System.out.print("Vui long nhap CCCD (12 so): ");
            String cccd = sc.nextLine();

            // Kiểm tra nếu người dùng nhập "No"
            if (cccd.equalsIgnoreCase("No")) {
                System.out.println("Thoat chuong trinh. Cam on ban da su dung!");
                return;
            }

            // Kiểm tra xem CCCD có hợp lệ không (gồm đúng 12 chữ số)
            if (cccd.matches("\\d{12}")) {
                System.out.println("\tCCCD hop le: " + cccd);

                while (true) {
                    System.out.println("\t| 1. Kiem tra noi sinh");
                    System.out.println("\t| 2. Kiem tra tuoi");
                    System.out.println("\t| 3. Kiem tra so ngau nhien");
                    System.out.println("\t| 0. Thoat");
                    System.out.print("Chuc nang: ");

                    if (!sc.hasNextInt()) { 
                        System.out.println("Vui long nhap mot so nguyen.");
                        sc.nextLine(); 
                        continue; 
                    }

                    int chucNang = sc.nextInt(); // Lấy chức năng người dùng chọn
                    sc.nextLine(); // Loại bỏ dòng còn sót lại

                    // Xử lý theo lựa chọn của người dùng
                    switch (chucNang) {
                        case 1:
                            String maTinh = cccd.substring(0, 3);
                            Map<String, String> thongTinTinh = bangThongTinTinh();
                            String noiSinh = thongTinTinh.getOrDefault(maTinh, "Khong xac dinh");
                            System.out.println("Noi sinh: " + noiSinh);
                            break;

                        case 2:
                            char maGioiTinh = cccd.charAt(3);
                            String maNamSinh = cccd.substring(4, 6);
                            System.out.println(KiemTraGioiTinh(maGioiTinh, maNamSinh));
                            break;

                        case 3:
                            String soNgauNhien = cccd.substring(6);
                            System.out.println("So ngau nhien: " + soNgauNhien);
                            break;

                        case 0:
                            System.out.println("Thoat chuong trinh");
                            return; // Kết thúc hàm

                        default:
                            System.out.println("Lua chon khong hop le, vui long thu lai.");
                            break;
                    }
                }
            } else {
                // Thông báo CCCD không hợp lệ
                System.out.println("So CCCD khong hop le! Vui long nhap lai hoac 'No' de thoat.");
            }
        }
    }

    // Hàm kiểm tra nơi sinh
    public static Map<String, String> bangThongTinTinh() {
        Map<String, String> mapThongTinTinh = new HashMap<String, String>();

        mapThongTinTinh.put("001", "Ha Noi");
        mapThongTinTinh.put("002", "Ha Giang");
        mapThongTinTinh.put("004", "Cao Bang");
        mapThongTinTinh.put("006", "Bac Kan");
        mapThongTinTinh.put("008", "Tuyen Quang");

        mapThongTinTinh.put("010", "Lao Cai");
        mapThongTinTinh.put("011", "Dien Bien");
        mapThongTinTinh.put("012", "Lai Chau");
        mapThongTinTinh.put("014", "Son La");
        mapThongTinTinh.put("015", "Yen Bai");

        mapThongTinTinh.put("017", "Hoa Binh");
        mapThongTinTinh.put("019", "Thai Nguyen");
        mapThongTinTinh.put("020", "Lang Son");
        mapThongTinTinh.put("022", "Quang Ninh");
        mapThongTinTinh.put("024", "Bac Giang");

        mapThongTinTinh.put("025", "Phu Tho");
        mapThongTinTinh.put("026", "Vinh Phuc");
        mapThongTinTinh.put("027", "Bac Ninh");
        mapThongTinTinh.put("030", "Hai Duong");
        mapThongTinTinh.put("031", "Hai Phong");

        mapThongTinTinh.put("033", "Hung Yen");
        mapThongTinTinh.put("034", "Thai Binh");
        mapThongTinTinh.put("035", "Ha Nam");
        mapThongTinTinh.put("036", "Nam Dinh");
        mapThongTinTinh.put("037", "Ninh Binh");

        mapThongTinTinh.put("038", "Thanh Hoa");
        mapThongTinTinh.put("040", "Nghe An");
        mapThongTinTinh.put("042", "Ha Tinh");
        mapThongTinTinh.put("044", "Quang Binh");
        mapThongTinTinh.put("045", "Quang Tri");

        mapThongTinTinh.put("046", "Thua Thien Hue");
        mapThongTinTinh.put("048", "Da Nang");
        mapThongTinTinh.put("049", "Quang Nam");
        mapThongTinTinh.put("051", "Quang Ngai");
        mapThongTinTinh.put("052", "Binh Dinh");

        mapThongTinTinh.put("054", "Phu Yen");
        mapThongTinTinh.put("056", "Khanh Hoa");
        mapThongTinTinh.put("058", "Ninh Thuan");
        mapThongTinTinh.put("060", "Binh Thuan");
        mapThongTinTinh.put("062", "Kon Tum");

        mapThongTinTinh.put("064", "Gia Lai");
        mapThongTinTinh.put("066", "Dak Lak");
        mapThongTinTinh.put("067", "Dak Nong");
        mapThongTinTinh.put("068", "Lam Dong");
        mapThongTinTinh.put("070", "Binh Phuoc");

        mapThongTinTinh.put("072", "Tay Ninh");
        mapThongTinTinh.put("074", "Binh Duong");
        mapThongTinTinh.put("075", "Dong Nai");
        mapThongTinTinh.put("077", "Ba Ria - Vung Tau");
        mapThongTinTinh.put("079", "Ho Chi Minh");

        mapThongTinTinh.put("080", "Long An");
        mapThongTinTinh.put("082", "Tien Giang");
        mapThongTinTinh.put("083", "Ben Tre");
        mapThongTinTinh.put("084", "Tra Vinh");
        mapThongTinTinh.put("086", "Vinh Long");

        mapThongTinTinh.put("087", "Dong Thap");
        mapThongTinTinh.put("089", "An Giang");
        mapThongTinTinh.put("091", "Kien Giang");
        mapThongTinTinh.put("092", "Can Tho");
        mapThongTinTinh.put("093", "Hau Giang");
        mapThongTinTinh.put("094", "Soc Trang");
        mapThongTinTinh.put("095", "Bac Lieu");
        mapThongTinTinh.put("096", "Ca Mau");

        return mapThongTinTinh;
    }

    // Hàm kiểm tra giới tính
    public static String KiemTraGioiTinh(char maGioiTinh, String maNamSinh) {
        int namSinh = Integer.parseInt(maNamSinh);
        switch (maGioiTinh) {
            case '0': case '1':
                System.out.print("Gioi tinh: ");
                return (maGioiTinh == '0' ? "Nam" : "Nu") + " | Nam sinh: 19" + namSinh;
            case '2': case '3':
                System.out.print("Gioi tinh: ");
                return (maGioiTinh == '2' ? "Nam" : "Nu") + " | Nam sinh: 20" + namSinh;
            case '4': case '5':
                System.out.print("Gioi tinh: ");
                return (maGioiTinh == '4' ? "Nam" : "Nu") + " | Nam sinh: 21" + namSinh;
            case '6': case '7':
                System.out.print("Gioi tinh: ");
                return (maGioiTinh == '6' ? "Nam" : "Nu") + " | Nam sinh: 22" + namSinh;
            case '8': case '9':
                System.out.print("Gioi tinh: ");
                return (maGioiTinh == '8' ? "Nam" : "Nu") + " | Nam sinh: 23" + namSinh;
            default:
                return null;
        }
    }
}
