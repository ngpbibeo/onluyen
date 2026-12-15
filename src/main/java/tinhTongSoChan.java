public class tinhTongSoChan {
    public int soChan(int [] arr){
        if (arr == null || arr.length == 0){
            throw new IllegalArgumentException("Khong dc bo trong");
        }
        int tinhTong = 0;
        for (int x : arr){
            if(x < 1 || x > 500){
                throw new IllegalArgumentException("Khong hop le");
            }
            if (x%2 == 0) {
                tinhTong += x;
            }
        }
      return tinhTong;
    }
}
