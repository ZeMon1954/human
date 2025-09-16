// Lecturer.java
package HR;

import Personnel.Person;

public class Lecturer extends Person implements HR, Special {
    private int salary;

    // Constructor
    public Lecturer() {}

    public Lecturer(String id, String name, int salary) {
        setId(id);     // เรียก setter ของ Person
        setName(name); // เรียก setter ของ Person
        this.salary = salary;
    }

    // Getter & Setter สำหรับ salary
    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    // Override showInfo() จาก Person
    @Override
    public String showInfo() {
        return "ID: " + getId() + ", Name: " + getName() + ", Salary: " + salary;
    }

    // Implement abstract method getWelfare() จาก Person
    @Override
    public int getWelfare(String type) {
        switch(type.toLowerCase()) {
            case "health": return 1000;
            case "transport": return 500;
            default: return 0;
        }
    }

    // Implement method computeOT() จาก HR
    @Override
    public double computeOT(int hrs) {
        double ratePerHour = (double) salary / (30 * 8); // เงินเดือน ÷ (30*8 ชั่วโมง)
        return ratePerHour * hrs;
    }

    // Implement method increaseSalary() จาก Special
    @Override
    public void increaseSalary(int fstHrs, int scdHrs) {
        if(fstHrs > 10 && scdHrs > 1) {
            int flatIncrease = 50;
            int percentageIncrease = (int)(salary * 0.04);
            int increase = Math.max(flatIncrease, percentageIncrease);
            this.salary += increase;

            System.out.println("Salary increased by: " + increase +
                    " (Teaching: " + fstHrs + " hrs/week, Research: " + scdHrs + " units)");
            System.out.println("New salary: " + this.salary);
        } else {
            System.out.println("No salary increase. Requirements: Teaching > 10 hrs/week AND Research > 1 unit");
        }
    }
}
