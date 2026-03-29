import static org.junit.jupiter.api.Assertions.assertEquals;

import org.example.Main;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

public class DecisionTableTest {
    Main m = new Main();

    @Test
    @DisplayName("R1: Trẻ em, Thời gian < 1 -> Dữ liệu lỗi")
    void testR1() {
        assertEquals("Dữ liệu thời gian sử dụng không hợp lệ", m.checkUsage(10, 0)); //
    }

    @Test
    @DisplayName("R2: Trẻ em, 1 <= T <= 60 -> An toàn")
    void testR2() {
        assertEquals("An toàn",m.checkUsage(10, 30)); //
    }

    @Test
    @DisplayName("R3: Trẻ em, 60 < T <= 180 -> Khóa trình duyệt")
    void testR3() {
        assertEquals("Khóa trình duyệt",m.checkUsage(10, 100)); //
    }

    @Test
    @DisplayName("R4: Trẻ em, 180 < T <= 1440 -> Khóa trình duyệt")
    void testR4() {
        assertEquals("Khóa trình duyệt", m.checkUsage(10, 200)); //
    }

    @Test
    @DisplayName("R5: Trẻ em, T > 1440 -> Dữ liệu lỗi")
    void testR5() {
        assertEquals("Dữ liệu thời gian sử dụng không hợp lệ", m.checkUsage(10, 1441)); //
    }

    @Test
    @DisplayName("R6: Người lớn, T < 1 -> Dữ liệu lỗi")
    void testR6() {
        assertEquals("Dữ liệu thời gian sử dụng không hợp lệ", m.checkUsage(25, 0)); //
    }

    @Test
    @DisplayName("R7: Người lớn, 1 <= T <= 60 -> An toàn")
    void testR7() {
        assertEquals("An toàn",m.checkUsage(25, 45)); //
    }

    @Test
    @DisplayName("R8: Người lớn, 60 < T <= 180 -> An toàn")
    void testR8() {
        assertEquals("An toàn", m.checkUsage(25, 120)); //
    }

    @Test
    @DisplayName("R9: Người lớn, 180 < T <= 1440 -> Nghỉ ngơi 15p")
    void testR9() {
        assertEquals("Yêu cầu nghỉ ngơi 15 phút", m.checkUsage(25, 200)); //
    }

    @Test
    @DisplayName("R10: Người lớn, T > 1440 -> Dữ liệu lỗi")
    void testR10() {
        assertEquals("Dữ liệu thời gian sử dụng không hợp lệ", m.checkUsage(25, 1441)); //
    }
}