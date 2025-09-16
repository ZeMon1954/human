package Personnel;

import java.util.Scanner;
import item.Subject;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // สร้าง student 1 คน
        Student std1 = new Student();
        System.out.print("Enter Student ID: ");
        std1.setId(scan.next());
        System.out.print("Enter Student Name: ");
        std1.setName(scan.next());

        System.out.println("---------- Register System ----------");

        while (std1.getTotalUnits() < 8) {
            System.out.println("Current Total Units: " + std1.getTotalUnits() + " / 8");

            Subject sub = new Subject(); // constructor ว่าง

            System.out.print("Enter Subject ID: ");
            sub.setId(scan.next());

            System.out.print("Enter Subject Name: ");
            sub.setName(scan.next());

            System.out.print("Enter Subject Unit: ");
            int unit = scan.nextInt();

            // ตรวจว่าเพิ่มแล้วเกิน 8 หน่วยกิตหรือไม่
            if (std1.getTotalUnits() + unit > 8) {
                System.out.println("Cannot register this subject. It will exceed 8 units.");
                continue; // กลับไปลูปรับวิชาใหม่
            }

            sub.setUnit(unit);

            if (std1.addSubject(sub)) {
                System.out.println("Register " + sub.getId() + " " + sub.getName() + " = success");
            }
        }

        System.out.println("---------- Registration Complete ----------");
        System.out.println(std1.showInfo());
        scan.close();
    }
}
