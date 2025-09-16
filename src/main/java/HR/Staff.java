package HR;

public class Staff implements HR {
    private String id;
    private String name;
    private int salary;

    // Constructor
    public Staff() {}

    public Staff(String id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Getter & Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public double computeOT(int hrs) {
        return hrs * 200.0;  // OT ชั่วโมงละ 200
    }

    @Override
    public void increaseSalary(int fstHrs, int scdHrs) {
        // ตัวอย่างเพิ่มเงินเดือน: ชั่วโมงทำงาน fstHrs > 40 ต่อสัปดาห์, โบนัส scdHrs > 1 ปี
        if (fstHrs > 40 && scdHrs > 1) {
            int flatIncrease = 1000;
            int percentageIncrease = (int)(salary * 0.05);
            int increase = Math.max(flatIncrease, percentageIncrease);
            this.salary += increase;
            System.out.println("Staff salary increased by: " + increase);
            System.out.println("New salary: " + this.salary);
        } else {
            System.out.println("No salary increase for Staff.");
        }
    }
}
