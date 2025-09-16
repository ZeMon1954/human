package item;

public class Subject {
    private String id;     // รหัสวิชา
    private String name;   // ชื่อวิชา
    private int unit;      // หน่วยกิต

    // Constructor หลัก
    public Subject(String id, String name, int unit) {
        this.id = id;
        this.name = name;
        this.unit = unit;
    }

    // Constructor ว่าง (เผื่อสร้าง Object ก่อนแล้วตั้งค่าทีหลัง)
    public Subject() {
        this.id = "";
        this.name = "";
        this.unit = 0;
    }

    // Getter และ Setter
    public String getId() { return id; }
    public void setId(String id) { if(id != null) this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { if(name != null) this.name = name; }

    public int getUnit() { return unit; }
    public void setUnit(int unit) { if(unit >= 0) this.unit = unit; }

    // แสดงข้อมูลวิชาเป็น String
    @Override
    public String toString() {
        return String.format("[%s] %s - %d หน่วยกิต", id, name, unit);
    }
}
