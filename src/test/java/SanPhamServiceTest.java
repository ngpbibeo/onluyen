import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    public SanPhamService sv;
    @BeforeEach
    public void setSv(){
        sv = new SanPhamService();
        sv.themSP(new SanPham("TH001" ,"Long",2,30000f,1,"HocSinh"));
    }

    public SanPham giaSP(float giaMoi){
        return  new SanPham("TH001" ,"Long",2,giaMoi,1,"HocSinh");
    }

    @Test
    public void HL_01(){
        boolean thucte = sv.suaSP(giaSP(11000f));
        assertTrue(thucte);
        assertEquals(11000f, sv.timMaSp("TH001").getGia());
    }

    @Test
    public void HL_02(){
        boolean thucte = sv.suaSP(giaSP(99000f));
        assertTrue(thucte);
        assertEquals(99000f, sv.timMaSp("TH001").getGia());
    }

    @Test
    public void KHL_01(){
        assertThrows(IllegalArgumentException.class , () -> sv.suaSP(giaSP(9999f)));
    }

    @Test
    public void KHL_02(){
        assertThrows(IllegalArgumentException.class , () -> sv.suaSP(giaSP(101000f)));
    }

    @Test
    public void KHL_03(){
        SanPham spTenTrong = new SanPham("TH001" ,null,2,30000f,1,"HocSinh");
        assertThrows(IllegalArgumentException.class , () -> sv.suaSP(spTenTrong));
    }

    @Test
    public void KHL_04(){
        SanPham danhMucNull = new SanPham("TH001" ,"Long",2,30000f,1,null);
        assertThrows(IllegalArgumentException.class , () -> sv.suaSP(danhMucNull));
    }

    @Test
    public void KHL_05(){
        SanPham spSL = new SanPham("TH001" ,"Long",2,30000f,-1,"HocSinh");
        assertThrows(IllegalArgumentException.class , () -> sv.suaSP(spSL));
    }

    @Test
    public void KHL_06(){
        SanPham maKTT = new SanPham("TH999" ,"Long",2,30000f,1,"HocSinh");
        assertThrows(IllegalArgumentException.class , () -> sv.suaSP(maKTT));
    }
}