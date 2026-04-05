package ss1.b3;

public class Main {

//1. INPUT:
//- username: tên người dùng
//- foodName: tên món ăn
//- quantity: số lượng
//
//2. OUTPUT:
//- "Đặt món thành công"
//- "Hết hàng" (nếu kho không đủ)
//- "Không đủ tiền" (nếu tài khoản không đủ)
//
//3. LUỒNG XỬ LÝ LOGIC:
//
//B1: Lấy số lượng tồn kho từ InventoryRepository
//B2: Nếu quantity > stock trả về "Hết hàng"
//
//B3: Lấy số dư tài khoản từ UserAccountRepository
//B4: Nếu balance < totalPrice trả về "Không đủ tiền"
//
//B5: Nếu hợp lệ:
//    - Trừ số lượng trong kho
//    - Trừ tiền tài khoản
//
//B6: Trả về "Đặt món thành công"
//

}
