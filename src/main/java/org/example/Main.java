package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
        public String checkUsage ( int age, int usageTime) {
            if (age < 5 || age > 100) {
                return "Dữ liệu tuổi không hợp lệ";
            }
            if(usageTime < 1 || usageTime > 1440){
                return "Dữ liệu thời gian sử dụng không hợp lệ";
            }
            if (age < 18) {
                return (usageTime <= 60) ? "An toàn" : "Khóa trình duyệt";
            } else {
                return (usageTime <= 180) ? "An toàn" : "Yêu cầu nghỉ ngơi 15 phút";
            }
        }
}