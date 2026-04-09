package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public String checkUsage(int age, int usageTime) {
        String status;

        if (age < 5 || age > 100) {
            status = "Dữ liệu tuổi không hợp lệ";
        }
        else if (usageTime < 1 || usageTime > 1440) {
            status = "Dữ liệu thời gian sử dụng không hợp lệ";
        }
        else if (age < 18) {
            if (usageTime <= 60) {
                status = "An toàn";
            } else {
                status = "Khóa trình duyệt";
            }
        }
        else {
            if (usageTime <= 180) {
                status = "An toàn";
            } else {
                status = "Yêu cầu nghỉ ngơi 15 phút";
            }
        }

        return status;
    }
}