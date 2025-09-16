package Personnel;

// คลาส Person ใช้เป็นคลาสพื้นฐาน (Superclass)
// สำหรับเก็บข้อมูลทั่วไปของบุคคล เช่น id และ name
public abstract class Person {

    // ตัวแปร private (ห้ามเข้าถึงตรง ๆ จากภายนอก)
    private String id;   // เก็บรหัสของบุคคล (เช่น student id, employee id)
    private String name; // เก็บชื่อของบุคคล

    // เมธอด showInfo() (ตรงนี้ยังไม่ได้เขียนการทำงานจริง)
    // ตอนนี้คืนค่าเป็น null ตลอด
    // ใช้เป็นโครงไว้สำหรับ override ในคลาสลูก เช่น Alumni
    public String showInfo() {
        return null;
    }

    // setter สำหรับกำหนดค่า id
    public void setId(String id) {
        this.id = id;
    }

    // setter สำหรับกำหนดค่า name
    public void setName(String name) {
        this.name = name;
    }

    // getter สำหรับดึงค่า id
    public String getId() {
        return id;
    }

    // getter สำหรับดึงค่า name
    public String getName() {
        return name;
    }

    public abstract int getWelfare(String type);
}
