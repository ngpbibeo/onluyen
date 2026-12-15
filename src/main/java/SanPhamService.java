import java.util.*;

public class SanPhamService {
    private final List<SanPham> sp = new ArrayList<>();

    public List<SanPham> getSp() {
        return sp;
    }

    public boolean trong(String s){
        return s == null || s.trim().isEmpty();
    }

    public void validate(SanPham sp){
        if(sp == null){
            throw new IllegalArgumentException("Khong duoc bo trong");
        }
            if(trong(sp.getMaSP())){
                throw new IllegalArgumentException("MaSP khong hop le");
            }
            if(trong(sp.getTenSP())){
                throw new IllegalArgumentException("TenSP khong hop le");
            }
        if(trong(sp.getDanhMuc())){
            throw new IllegalArgumentException("DanhMuc khong hop le");
        }
        if(sp.getGia() < 10000f || sp.getGia() > 100000f){
            throw new IllegalArgumentException("Gia khong hop le");
        }
        if(sp.getSoLuong() <= 0 || sp.getSoLuong() >= 1000){
            throw new IllegalArgumentException("SoLuong khong hop le");
        }
        if(sp.getNamBaoHanh() < 0){
            throw new IllegalArgumentException("NamBaoHanh khong hop le");
        }
    }

    public SanPham timMaSp(String maSP){
        for(SanPham sv : sp ){
            if(sv.getMaSP().equals(maSP)){
                return sv;
            }
        }
        return null;
    }

    public void themSP(SanPham SP){
        validate(SP);
        sp.add(SP);
    }


    public boolean suaSP(SanPham SP){
        validate(SP);
        for (int i = 0; i < sp.size(); i++ ){
            if(sp.get(i).getMaSP().equals(SP.getMaSP())){
                sp.set(i, SP);
                return true;
            }
        }
        throw new IllegalArgumentException("Khong tim thay maSP de sua");
    }
}
