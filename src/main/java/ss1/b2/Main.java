package ss1.b2;

public class Main {

//    @Component
//    public class PlaySession {
//        private double playTime = 0;
//
//        public void addTime(double time) {
//            this.playTime += time;
//        }
//    }
// Giải thích
//PlaySession là Bean mặc định dạng Singleton nên chỉ có 1 instance duy nhất trong toàn hệ thống
//Tất cả máy trạm đều dùng chung biến playTime nên khi 1 máy cộng giờ máy khác cũng bị ảnh hưởng
//  Dẫn đến tính tiền sai vì không tạo session riêng cho từng người dùng
}
