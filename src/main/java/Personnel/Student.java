package Personnel;

import java.util.ArrayList;
import item.Subject;


public class Student extends Person {

    private int score;
    private ArrayList<Subject> subjects = new ArrayList<>();

    // นับหน่วยกิตรวมทั้งหมดที่ลงทะเบียนแล้ว
    public int getTotalUnits() {
        int total = 0;
        for (Subject s : subjects) {
            total += s.getUnit();
        }
        return total;
    }

    // เพิ่มวิชาใหม่ (แต่ต้องไม่เกิน 8 หน่วยกิต)
    public boolean addSubject(Subject subject) {
        if (getTotalUnits() + subject.getUnit() <= 8) {
            return subjects.add(subject);
        } else {
            return false; // เกิน 8 หน่วยกิตแล้ว ลงเพิ่มไม่ได้
        }
    }

    // เพิ่มหลายวิชาอัตโนมัติจนเต็ม 8 หน่วยกิต
    public void addSubjectsUntilFull(ArrayList<Subject> newSubjects) {
        for (Subject s : newSubjects) {
            if (!addSubject(s)) {
                // ถ้าเพิ่มแล้วเกิน → หยุดเพิ่ม
                break;
            }
        }
    }

    @Override
    public int getWelfare(String type) {
        return 0;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getScore() {
        return score;
    }

    public String computeGrade() {
        if (score >= 80) return "A";
        else if (score >= 70) return "B";
        else if (score >= 60) return "C";
        else if (score >= 50) return "D";
        else return "F";
    }

    public String showInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append(getId()).append(" ").append(getName())
                .append(" หน่วยกิตที่ลง: ").append(getTotalUnits()).append("\nSubjects: ");
        for (Subject s : subjects) {
            sb.append("\n  ").append(s);
        }
        return sb.toString();
    }
}
