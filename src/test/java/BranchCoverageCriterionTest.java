import org.example.Main;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions; // Sử dụng thay cho static import

public class BranchCoverageCriterionTest  {
    Main m = new Main();

    @Test
    void testPath1() {
        // Path 1: Age < 5 -> Dữ liệu không hợp lệ [cite: 82]
        Assertions.assertEquals("Dữ liệu tuổi không hợp lệ", m.checkUsage(4, 20));
    }

    @Test
    void testPath2() {
        // Path 2: UsageTime < 1 -> Dữ liệu không hợp lệ
        Assertions.assertEquals("Dữ liệu thời gian sử dụng không hợp lệ", m.checkUsage(10, 0));
    }

    @Test
    void testPath3() {
        // Path 3: Trẻ em, UsageTime > 60 -> Khóa trình duyệt
        Assertions.assertEquals("Khóa trình duyệt", m.checkUsage(10, 80));
    }

    @Test
    void testPath4() {
        // Path 4: Trẻ em, UsageTime <= 60 -> An toàn
        Assertions.assertEquals("An toàn", m.checkUsage(10, 30));
    }

    @Test
    void testPath5() {
        // Path 5: Người lớn, UsageTime > 180 -> Yêu cầu nghỉ ngơi 15 phút
        Assertions.assertEquals("Yêu cầu nghỉ ngơi 15 phút", m.checkUsage(20, 240));
    }

    @Test
    void testPath6() {
        // Path 6: Người lớn, UsageTime <= 180 -> An toàn
        Assertions.assertEquals("An toàn", m.checkUsage(20, 120));
    }
}