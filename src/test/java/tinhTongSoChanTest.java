import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class tinhTongSoChanTest {
    public tinhTongSoChan test;
    @BeforeEach
    public void setTest(){
        test = new tinhTongSoChan();
    }

    @Test
    public void HL_01(){
    int thucte = test.soChan(new int[]{2});
    int mongmuon = 2;
    assertEquals(mongmuon,thucte);
    }

    @Test
    public void HL_02(){
        int thucte = test.soChan(new int[]{499});
        int mongmuon = 0;
        assertEquals(mongmuon,thucte);
    }

    @Test
    public void HL_03(){
        int thucte = test.soChan(new int[] {1,2,3,4,500});
        int mongmuon = 506;
        assertEquals(mongmuon,thucte);
    }

    @Test
    public void KHL_01(){
    assertThrows(IllegalArgumentException.class, () -> test.soChan(new int[]{}));
    }

    @Test
    public void KHL_02(){
        assertThrows(IllegalArgumentException.class, () -> test.soChan(new int[]{0}));
    }

    @Test
    public void KHL_03(){
        assertThrows(IllegalArgumentException.class, () -> test.soChan(new int[]{501}));
    }

    @Test
    public void KHL_04(){
        assertThrows(IllegalArgumentException.class, () -> test.soChan(null));
    }
}