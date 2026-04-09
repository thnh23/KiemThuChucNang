import org.example.Main;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AllUsesCoverageTest {
    Main checker = new Main();

    @Test
    @DisplayName("Test 1: (age = 0)")
    void testCase1() {
        String expected = "Dữ liệu tuổi không hợp lệ";
        String actual = checker.checkUsage(0, 100);
        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Test 2: (usageTime = 0)")
    void testCase2() {
        String expected = "Dữ liệu thời gian sử dụng không hợp lệ";
        String actual = checker.checkUsage(10, 0);
        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Test 3: Trẻ em sử dụng trong giới hạn (15 tuổi, 30 phút)")
    void testCase3() {
        String expected = "An toàn";
        String actual = checker.checkUsage(15, 30);
        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Test 4: Trẻ em sử dụng quá giới hạn (15 tuổi, 80 phút)")
    void testCase4() {
        String expected = "Khóa trình duyệt";
        String actual = checker.checkUsage(15, 80);
        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Test 5: Người lớn sử dụng trong giới hạn (20 tuổi, 150 phút)")
    void testCase5() {
        String expected = "An toàn";
        String actual = checker.checkUsage(20, 150);
        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Test 6: Người lớn sử dụng quá giới hạn (20 tuổi, 260 phút)")
    void testCase6() {
        String expected = "Yêu cầu nghỉ ngơi 15 phút";
        String actual = checker.checkUsage(20, 260);
        assertEquals(expected, actual);
    }
}
