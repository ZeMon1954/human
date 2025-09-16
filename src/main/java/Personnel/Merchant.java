package Personnel;

public class Merchant extends People {

    // ตัวอย่างคำนวณภาษี: 10% ของรายได้
    @Override
    public int payTax(int income) {
        return income / 10;
    }

    // ตัวอย่างสวัสดิการ
    @Override
    public int getWelfare(String type) {
        if (type.equalsIgnoreCase("Health")) {
            return 500;
        } else if (type.equalsIgnoreCase("Transport")) {
            return 300;
        }
        return 0;
    }
}
