import static org.junit.jupiter.api.Assertions.assertEquals;

import org.example.Main;
import org.junit.jupiter.api.Test;

public class BoudaryTest {
    Main m = new Main();

    //Trường hợp Nhóm Trẻ em (Age < 18)
    @Test void testTC1() { assertEquals("Dữ liệu thời gian sử dụng không hợp lệ", m.checkUsage(10, 0)); }
    @Test void testTC2() { assertEquals("An toàn", m.checkUsage(10, 1)); }
    @Test void testTC3() { assertEquals("An toàn", m.checkUsage(10, 2)); }
    @Test void testTC4() { assertEquals("An toàn", m.checkUsage(10, 59)); }
    @Test void testTC5() { assertEquals("An toàn", m.checkUsage(10, 60)); }
    @Test void testTC6() { assertEquals("Khóa trình duyệt", m.checkUsage(10, 61)); }
    @Test void testTC7() { assertEquals("Khóa trình duyệt", m.checkUsage(10, 120)); }
    @Test void testTC8() { assertEquals("An toàn", m.checkUsage(17, 60)); }
    @Test void testTC9() { assertEquals("Khóa trình duyệt", m.checkUsage(17, 61)); }

    //Trường hợp Nhóm Người lớn (Age >= 18)
    @Test void testTC10() { assertEquals("An toàn", m.checkUsage(18, 60)); }
    @Test void testTC11() { assertEquals("An toàn", m.checkUsage(18, 180)); }
    @Test void testTC12() { assertEquals("Yêu cầu nghỉ ngơi 15 phút", m.checkUsage(18, 181)); }
    @Test void testTC13() { assertEquals("Yêu cầu nghỉ ngơi 15 phút", m.checkUsage(19, 181)); }
    @Test void testTC14() { assertEquals("An toàn", m.checkUsage(40, 179)); }
    @Test void testTC15() { assertEquals("An toàn", m.checkUsage(40, 180)); }
    @Test void testTC16() { assertEquals("Yêu cầu nghỉ ngơi 15 phút", m.checkUsage(40, 181)); }
    @Test void testTC17() { assertEquals("Yêu cầu nghỉ ngơi 15 phút", m.checkUsage(40, 1439)); }
    @Test void testTC18() { assertEquals("Yêu cầu nghỉ ngơi 15 phút", m.checkUsage(40, 1440)); }
    @Test void testTC19() { assertEquals("Dữ liệu thời gian sử dụng không hợp lệ", m.checkUsage(40, 1441)); }

    // Trường hợp Kiểm thử biên của biến Age (Miền [5, 100])
    @Test void testTC20() { assertEquals("Dữ liệu tuổi không hợp lệ", m.checkUsage(4, 30)); }
    @Test void testTC21() { assertEquals("An toàn", m.checkUsage(5, 30)); }
    @Test void testTC22() { assertEquals("An toàn", m.checkUsage(6, 30)); }
    @Test void testTC23() { assertEquals("An toàn",m.checkUsage(99, 30)); }
    @Test void testTC24() { assertEquals("An toàn", m.checkUsage(100, 30)); }
    @Test void testTC25() { assertEquals("Dữ liệu tuổi không hợp lệ",m.checkUsage(101, 30)); }
}