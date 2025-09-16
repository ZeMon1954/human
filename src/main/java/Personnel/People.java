package Personnel;

import java.util.ArrayList;
import java.util.List;

public abstract class People {
    // Counters สำหรับเก็บจำนวนแต่ละเพศ
    static int cntMale = 0;
    static int cntFemale = 0;

    // ฟิลด์เก็บข้อมูลแต่ละ object
    protected int year;
    protected String gender;   // Male / Female
    protected String idType;   // M / F
    protected String id;       // เก็บรหัสเต็ม แต่แสดงเพียงปี

    // List เก็บคนทั้งหมด (ถ้าต้องใช้จัดกลุ่ม)
    static List<People> allPeople = new ArrayList<>();

    // เมธอด abstract ให้ subclass implement
    public abstract int payTax(int income);
    public abstract int getWelfare(String type);

    // register: เก็บข้อมูลใน object และเพิ่ม counter
    public String register(int year, String gender) {
        this.year = year;
        this.gender = gender;

        if (gender.equalsIgnoreCase("Male")) {
            cntMale++;
            this.idType = "M";
        } else if (gender.equalsIgnoreCase("Female")) {
            cntFemale++;
            this.idType = "F";
        }

        allPeople.add(this);

        // คืนค่าเพียงปี (ตามที่คุณต้องการ)
        return String.valueOf(year);
    }

    // getter เพศ สำหรับใช้งานภายใน (ไม่ต้องแสดง)
    public String getGender() {
        return gender;
    }

    public int getYear() {
        return year;
    }
}
