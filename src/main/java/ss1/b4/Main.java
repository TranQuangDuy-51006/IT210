package ss1.b4;

public class Main {
    //        | Tiêu chí                           | Constructor Injection    | Field Injection   | Setter Injection                |
//            | ---------------------------------- | ------------------------ | ----------------- | ------------------------------- |
//            | Độ rõ ràng dependency              | Rất rõ                   | Kém rõ            | Tương đối rõ                    |
//            | Đảm bảo object hợp lệ ngay khi tạo | Rất tốt                  | Phụ thuộc Spring  | Kém hơn                         |
//            | Khả năng test unit                 | Rất tốt                  | Kém               | Tốt                             |
//            | Tính bất biến (immutable)          | Tốt                      | Kém               | Kém                             |
//            | Dễ viết nhanh                      | Trung bình               | Nhanh nhất        | Trung bình                      |
//            | Dễ bảo trì lâu dài                 | Rất tốt                  | Kém               | Khá                             |
//            | Hỗ trợ dependency optional         | Không tối ưu bằng setter | Không rõ optional | Tốt                             |
//            | Rủi ro Null                        | Thấp                     | Trung bình        | Cao hơn                         |
//            | Phù hợp hệ thống production        | Rất phù hợp              | Ít khuyến khích   | Phù hợp với optional dependency |
}
