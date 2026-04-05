package ss1.b1;

public class Main {


//    public RechargeService() {
// lỗi ở đây
//        this.gateway = new InternalPaymentGateway();
//    }
// Giải thích
//    RechargeService tự tạo dependency gây phụ thuộc chặt (tight coupling)
//    Vi phạm IoC vì không cho bên ngoài inject dependency
//    Khó mở rộng (không dễ thêm Momo, ZaloPay mà không sửa code)

}
