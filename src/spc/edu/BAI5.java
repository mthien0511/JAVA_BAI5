/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package spc.edu;
import java.util.Scanner;
import java.time.LocalDate;
/**
 *
 * @author Administrator
 */
public class BAI5 {
    public static void main(String[] args) {
       
        try ( 
                Scanner scanner = new Scanner(System.in)) {
            
            System.out.print("Nhập năm sinh của bạn (ví dụ: 1990): ");
            int namSinh = scanner.nextInt();
           
            int namHienTai = LocalDate.now().getYear();
           
            int tuoi = namHienTai - namSinh;
            
            System.out.println("Tuổi của bạn là: " + tuoi);
            
        }
    }
}
