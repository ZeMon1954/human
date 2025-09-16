package Personnel;

public class Alumni extends People {

    private String name;
    private int salary;

    // constructor
    public Alumni() {}

    public Alumni(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    // เมธอด register: ใช้งานของ People ได้เลย หรือ override ถ้าต้องการปรับ
    @Override
    public String register(int year, String gender) {
        // เรียก register ของ People เพื่อสร้าง id
        String myId = super.register(year, gender);
        return myId;
    }

    // แสดงข้อมูลศิษย์เก่า
    public String showInfo() {
        return "ID: " + id + ", Name: " + name + ", Salary: " + salary;
    }

    // getter / setter
    public int getSalary() { return salary; }
    public void setSalary(int salary) { this.salary = salary; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    // คำนวณโบนัส
    public int computeBonus(int percent) {
        return (salary * percent) / 100;
    }

    // แสดงอาชีพตามเงินเดือน
    public String showOccupation() {
        if (salary > 15000 && salary < 40000) return "Developer";
        else if (salary >= 40000) return "System analyst";
        else return "Administrator";
    }

    // คำนวณภาษี
    @Override
    public int payTax(int income) {
        if (income < 150000) return (int)((income * 0.03) + 1000);
        else return (int)((income * 0.05) + 1000);
    }

    // สวัสดิการ
    @Override
    public int getWelfare(String type) {
        if (type.equalsIgnoreCase("ถอนฟัน")) return 400;
        else if (type.equalsIgnoreCase("คลอดบุตร")) return 10000;
        else if (type.equalsIgnoreCase("ตกงาน")) return 15000;
        else return 0;
    }
}
