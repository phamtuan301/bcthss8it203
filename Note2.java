package JavaCore.Ss8;

import java.util.Arrays;

public class StudentManager {
    // Mảng lưu trữ danh sách sinh viên - sử dụng mảng tĩnh với kích thước cố định
    private Student[] danhSach;
    
    // Biến theo dõi số lượng sinh viên thực tế trong mảng (không phải kích thước mảng)
    private int soLuong;
    
    // Hằng số định nghĩa kích thước tối đa của mảng (100 sinh viên)
    // Đây là giới hạn cứng theo yêu cầu kỹ thuật của đề bài
    private static final int MAX = 100;

    // Constructor: Khởi tạo đối tượng StudentManager
    // LUỒNG THỰC THI: Khi tạo đối tượng StudentManager trong MainApp
    // mảng danhSach sẽ được cấp phát với 100 phần tử (toàn bộ là null)
    // soLuong = 0 vì chưa có sinh viên nào được thêm vào
    public StudentManager() {
        danhSach = new Student[MAX];  // Cấp phát bộ nhớ cho 100 phần tử Student
        soLuong = 0;  // Chưa có sinh viên nào trong danh sách
    }

    // [FR1] Thêm sinh viên mới vào danh sách
    // LUỒNG XỬ LÝ: 
    // 1. Kiểm tra xem mảng đã đầy chưa
    // 2. Kiểm tra mã sinh viên có bị trùng không
    // 3. Thêm vào cuối mảng và tăng số lượng
    // LOGIC: Thêm vào vị trí hiện tại của soLuong, sau đó tăng soLuong lên 1
    public boolean themSinhVien(Student sv) {
        // Kiểm tra 1: Mảng đã đầy chưa? (soLuong >= MAX)
        // Đây là xử lý trường hợp mảng đầy như yêu cầu trong "Definition of Done"
        if (soLuong >= MAX) {
            System.out.println("Danh sach day, khong the them!");
            return false;  // Trả về false khi không thể thêm
        }
        
        // Kiểm tra 2: Mã sinh viên đã tồn tại chưa?
        // Sử dụng phương thức timSinhVien() để kiểm tra trùng mã
        // Yêu cầu đề: "Kiểm tra mã sinh viên không được trùng"
        if (timSinhVien(sv.getMaSV()) != null) {
            System.out.println("Ma SV da ton tai!");
            return false;  // Không cho phép thêm nếu mã trùng
        }
        
        // Thực hiện thêm sinh viên:
        // - Gán đối tượng sv vào vị trí soLuong trong mảng
        // - Tăng soLuong lên 1 để chuẩn bị cho lần thêm tiếp theo
        danhSach[soLuong] = sv;  // Thêm vào cuối danh sách
        soLuong++;  // Tăng số lượng sinh viên thực tế
        return true;  // Trả về true khi thêm thành công
    }

    // [FR2] Hiển thị toàn bộ danh sách sinh viên dưới dạng bảng
    // LUỒNG XỬ LÝ:
    // 1. Kiểm tra nếu danh sách rỗng thì thông báo
    // 2. In tiêu đề bảng với định dạng cột
    // 3. Duyệt mảng và hiển thị từng sinh viên
    public void hienThiTatCa() {
        // Kiểm tra danh sách rỗng - xử lý trường hợp đặc biệt
        if (soLuong == 0) {
            System.out.println("Khong co sinh vien nao!");
            return;  // Kết thúc sớm nếu không có dữ liệu
        }
        
        // In tiêu đề bảng với định dạng cố định
        // %-10s: Căn trái, độ rộng 10 ký tự (cho mã SV)
        // %-20s: Căn trái, độ rộng 20 ký tự (cho họ tên)
        // Tương tự cho các cột khác
        System.out.printf("%-10s %-20s %-5s %-10s %-7s %-10s\n", 
                         "Ma SV", "Ho Ten", "Tuoi", "Gioi Tinh", "Diem TB", "Xep Loai");
        
        // Duyệt qua tất cả sinh viên trong mảng (từ 0 đến soLuong-1)
        // Sử dụng vòng lặp for truyền thống để truy cập theo index
        for (int i = 0; i < soLuong; i++) {
            // Giả định lớp Student đã override phương thức toString()
            // để hiển thị thông tin theo định dạng mong muốn
            System.out.println(danhSach[i]);
        }
    }

    // [FR3 - Phần 1] Tìm sinh viên theo mã (tìm kiếm chính xác)
    // LUỒNG XỬ LÝ: Duyệt tuần tự mảng, so sánh mã SV
    // LOGIC: Sử dụng tìm kiếm tuyến tính (linear search) như yêu cầu kỹ thuật
    public Student timSinhVien(String maSV) {
        // Duyệt qua từng sinh viên trong danh sách
        for (int i = 0; i < soLuong; i++) {
            // So sánh mã SV: sử dụng equals() để so sánh chính xác
            // Yêu cầu đề: "Tìm theo mã: chính xác tuyệt đối"
            if (danhSach[i].getMaSV().equals(maSV)) {
                return danhSach[i];  // Trả về đối tượng sinh viên tìm thấy
            }
        }
        return null;  // Trả về null nếu không tìm thấy
    }

    // [FR3 - Phần 2] Tìm sinh viên theo tên (tìm kiếm mờ)
    // LUỒNG XỬ LÝ: Duyệt mảng, kiểm tra tên có chứa từ khóa không
    // LOGIC: Tìm kiếm mờ (fuzzy search) - tìm cả trong họ và tên
    public void timTheoTen(String ten) {
        boolean found = false;  // Cờ đánh dấu đã tìm thấy ít nhất một kết quả
        
        // Duyệt toàn bộ danh sách
        for (int i = 0; i < soLuong; i++) {
            // Chuyển cả tên sinh viên và từ khóa về chữ thường
            // để tìm kiếm không phân biệt hoa thường
            // Sử dụng contains() để tìm kiếm mờ (partial match)
            // Yêu cầu đề: "Tìm theo tên: tìm kiếm mờ (tìm cả trong họ và tên)"
            if (danhSach[i].getHoTen().toLowerCase().contains(ten.toLowerCase())) {
                System.out.println(danhSach[i]);  // Hiển thị sinh viên tìm thấy
                found = true;  // Đánh dấu đã tìm thấy
            }
        }
        
        // Kiểm tra nếu không tìm thấy sinh viên nào
        if (!found) {
            System.out.println("Khong tim thay!");
        }
    }

    // [FR4] Cập nhật thông tin sinh viên
    // LUỒNG XỬ LÝ:
    // 1. Tìm sinh viên theo mã
    // 2. Kiểm tra sinh viên có tồn tại không
    // 3. Cập nhật từng trường nếu có giá trị mới
    // THAM SỐ ĐẶC BIỆT: 
    // - String rỗng ("") hoặc int = -1 hoặc double = -1: không cập nhật
    // - Có giá trị hợp lệ: thực hiện cập nhật
    public boolean capNhat(String maSV, String hoTen, int tuoi, String gioiTinh, 
                          double diemToan, double diemLy, double diemHoa) {
        // Bước 1: Tìm sinh viên cần cập nhật
        Student sv = timSinhVien(maSV);
        if (sv == null) {
            System.out.println("Khong tim thay sinh viên!");
            return false;  // Không tìm thấy sinh viên
        }
        
        // Bước 2: Cập nhật từng trường với logic "chỉ cập nhật nếu có giá trị mới"
        // Ý tưởng: Người dùng nhập giá trị mới, nếu không muốn đổi thì để trống hoặc -1
        
        // Cập nhật họ tên: chỉ khi hoTen không rỗng
        if (!hoTen.isEmpty()) {
            sv.setHoTen(hoTen);
            // Yêu cầu đề: "Chỉ cho phép cập nhật các thông tin có thể thay đổi (tên, tuổi, điểm số)"
        }
        
        // Cập nhật tuổi: chỉ khi tuoi != -1 (giá trị mặc định cho "không đổi")
        if (tuoi != -1) {
            sv.setTuoi(tuoi);
        }
        
        // Cập nhật giới tính: chỉ khi gioiTinh không rỗng
        if (!gioiTinh.isEmpty()) {
            sv.setGioiTinh(gioiTinh);
        }
        
        // Cập nhật điểm các môn: chỉ khi điểm != -1
        // Lưu ý: Khi set điểm, phương thức setter trong Student sẽ tự động tính lại điểm TB và xếp loại
        // Yêu cầu đề: "Sau khi cập nhật điểm, tự động tính lại điểm TB và xếp loại"
        if (diemToan != -1) {
            sv.setDiemToan(diemToan);
        }
        if (diemLy != -1) {
            sv.setDiemLy(diemLy);
        }
        if (diemHoa != -1) {
            sv.setDiemHoa(diemHoa);
        }
        
        return true;  // Cập nhật thành công
    }

    // [FR5] Xóa sinh viên khỏi danh sách
    // LUỒNG XỬ LÝ:
    // 1. Tìm vị trí của sinh viên trong mảng
    // 2. Dịch chuyển các phần tử phía sau lên trước
    // 3. Xóa phần tử cuối và giảm số lượng
    // THIẾU: Xác nhận trước khi xóa (yêu cầu đề: "Yêu cầu xác nhận trước khi xóa")
    public boolean xoaSinhVien(String maSV) {
        // Duyệt mảng để tìm vị trí của sinh viên cần xóa
        for (int i = 0; i < soLuong; i++) {
            if (danhSach[i].getMaSV().equals(maSV)) {
                // Tìm thấy sinh viên, thực hiện xóa bằng cách dịch chuyển
                // Yêu cầu đề: "Xóa bằng cách dịch chuyển các phần tử trong mảng"
                
                // Dịch các phần tử từ vị trí i+1 về trước 1 vị trí
                for (int j = i; j < soLuong - 1; j++) {
                    danhSach[j] = danhSach[j + 1];
                }
                
                // Gán null cho phần tử cuối cùng (tránh memory leak)
                danhSach[soLuong - 1] = null;
                
                // Giảm số lượng sinh viên
                soLuong--;
                
                return true;  // Xóa thành công
            }
        }
        
        // Không tìm thấy sinh viên với mã đã cho
        System.out.println("Khong tim thay!");
        return false;  // Xóa thất bại
    }

    // [FR6] Tính điểm trung bình và xếp loại
    // LƯU Ý: Chức năng này đã được thực hiện trong lớp Student
    // thông qua phương thức tínhDiemTB() và xepLoai()
    // Phương thức này chỉ cần gọi getDiemTB() và getXepLoai() của sinh viên

    // [FR7 - Phần 1] Sắp xếp sinh viên theo điểm TB giảm dần
    // THUẬT TOÁN: Bubble Sort (sắp xếp nổi bọt)
    // Yêu cầu đề: "Sử dụng bubble sort" cho sắp xếp theo điểm
    // LOGIC: So sánh và đổi chỗ các phần tử liền kề nếu không đúng thứ tự
    public void sapXepTheoDiemTB() {
        // Vòng lặp ngoài: số lần duyệt qua mảng
        for (int i = 0; i < soLuong - 1; i++) {
            // Vòng lặp trong: so sánh các cặp liền kề
            // soLuong - i - 1: vì sau mỗi vòng, phần tử lớn nhất đã "nổi" lên cuối
            for (int j = 0; j < soLuong - i - 1; j++) {
                // So sánh điểm TB của 2 sinh viên liền kề
                // Sắp xếp GIẢM DẦN: phần tử trước < phần tử sau thì đổi chỗ
                if (danhSach[j].getDiemTB() < danhSach[j + 1].getDiemTB()) {
                    // Hoán đổi vị trí 2 sinh viên
                    Student temp = danhSach[j];
                    danhSach[j] = danhSach[j + 1];
                    danhSach[j + 1] = temp;
                }
            }
        }
        // Sau khi kết thúc: danhSach[0] có điểm TB cao nhất
        // danhSach[soLuong-1] có điểm TB thấp nhất
    }

    // [FR7 - Phần 2] Sắp xếp sinh viên theo tên A-Z
    // THUẬT TOÁN: Selection Sort (sắp xếp chọn)
    // Yêu cầu đề: "Sử dụng selection sort" cho sắp xếp theo tên
    // LOGIC: Tìm phần tử nhỏ nhất trong đoạn chưa sắp xếp, đổi chỗ với phần tử đầu đoạn
    public void sapXepTheoTen() {
        // Vòng lặp ngoài: duyệt từ đầu đến áp cuối
        for (int i = 0; i < soLuong - 1; i++) {
            int minIdx = i;  // Giả sử phần tử tại i là nhỏ nhất
            
            // Vòng lặp trong: tìm phần tử thực sự nhỏ nhất trong đoạn [i+1, soLuong-1]
            for (int j = i + 1; j < soLuong; j++) {
                // So sánh tên (không phân biệt hoa thường)
                // compareToIgnoreCase() trả về:
                // - số âm nếu danhSach[j] < danhSach[minIdx]
                // - 0 nếu bằng nhau
                // - số dương nếu danhSach[j] > danhSach[minIdx]
                if (danhSach[j].getHoTen().compareToIgnoreCase(danhSach[minIdx].getHoTen()) < 0) {
                    minIdx = j;  // Cập nhật vị trí phần tử nhỏ nhất
                }
            }
            
            // Hoán đổi phần tử nhỏ nhất tìm được với phần tử tại vị trí i
            Student temp = danhSach[minIdx];
            danhSach[minIdx] = danhSach[i];
            danhSach[i] = temp;
        }
        // Sau khi kết thúc: tên sinh viên được sắp xếp tăng dần A-Z
    }

    // [FR8] Thống kê thông tin sinh viên
    // LUỒNG XỬ LÝ:
    // 1. Kiểm tra danh sách rỗng
    // 2. Khởi tạo biến đếm và tìm kiếm
    // 3. Duyệt mảng để thu thập thông tin thống kê
    // 4. Hiển thị kết quả
    public void thongKe() {
        // Kiểm tra nếu không có sinh viên nào
        if (soLuong == 0) {
            System.out.println("Khong co du lieu!");
            return;
        }
        
        // Khởi tạo các biến thống kê
        int gioi = 0, kha = 0, tb = 0, yeu = 0;  // Biến đếm theo xếp loại
        double tongTB = 0;  // Tổng điểm TB để tính điểm TB chung
        
        // Khởi tạo sinh viên có điểm cao nhất và thấp nhất
        // Giả định ban đầu: sinh viên đầu tiên là cả cao nhất và thấp nhất
        Student maxSV = danhSach[0];
        Student minSV = danhSach[0];
        
        // Duyệt qua toàn bộ danh sách sinh viên
        for (int i = 0; i < soLuong; i++) {
            Student sv = danhSach[i];  // Lấy sinh viên thứ i
            
            // 1. Cộng dồn điểm TB để tính điểm TB chung sau này
            tongTB += sv.getDiemTB();
            
            // 2. Đếm số lượng sinh viên theo xếp loại
            // Yêu cầu đề: "Thống kê số lượng sinh viên theo xếp loại"
            switch (sv.getXepLoai()) {
                case "Gioi": 
                    gioi++; 
                    break;
                case "Kha": 
                    kha++; 
                    break;
                case "Trung binh": 
                    tb++; 
                    break;
                case "Yeu": 
                    yeu++; 
                    break;
            }
            
            // 3. Tìm sinh viên có điểm cao nhất
            // Yêu cầu đề: "tìm sinh viên có điểm cao nhất/thấp nhất"
            if (sv.getDiemTB() > maxSV.getDiemTB()) {
                maxSV = sv;
            }
            
            // 4. Tìm sinh viên có điểm thấp nhất
            if (sv.getDiemTB() < minSV.getDiemTB()) {
                minSV = sv;
            }
        }
        
        // Hiển thị kết quả thống kê
        System.out.println("Thong ke:");
        System.out.println("Gioi: " + gioi);
        System.out.println("Kha: " + kha);
        System.out.println("Trung binh: " + tb);
        System.out.println("Yeu: " + yeu);
        
        // Hiển thị sinh viên có điểm cao nhất và thấp nhất
        // String.format("%.2f"): định dạng số với 2 chữ số thập phân
        System.out.println("Sinh vien diem cao nhat: " + maxSV.getHoTen() + 
                          " (" + String.format("%.2f", maxSV.getDiemTB()) + ")");
        System.out.println("Sinh vien diem thap nhat: " + minSV.getHoTen() + 
                          " (" + String.format("%.2f", minSV.getDiemTB()) + ")");
        
        // Tính và hiển thị điểm trung bình chung
        // Yêu cầu đề: "Điểm trung bình chung của tất cả sinh viên"
        System.out.println("Diem TB chung: " + String.format("%.2f", tongTB / soLuong));
    }
}
TỔNG KẾT LUỒNG CHẠY TOÀN BỘ CHƯƠNG TRÌNH:
1. Khởi động:
text
MainApp.main() → tạo StudentManager → khởi tạo mảng 100 phần tử → hiển thị menu
2. Vòng lặp chính:
text
Người dùng chọn chức nùng (1-9)
    ↓
Gọi phương thức tương ứng trong StudentManager
    ↓
Thao tác với mảng danhSach và biến soLuong
    ↓
Hiển thị kết quả
    ↓
Quay lại menu
3. Luồng dữ liệu trong mảng:
text
THÊM: danhSach[soLuong] = sv; soLuong++;
XÓA: dịch phần tử, danhSach[soLuong-1] = null; soLuong--;
CẬP NHẬT: tìm đối tượng → gọi setter
TÌM KIẾM: duyệt mảng → so sánh → trả kết quả
SẮP XẾP: thay đổi vị trí các đối tượng trong mảng
4. Điểm mạnh của code hiện tại:
Đầy đủ chức năng CRUD (1-8)

Sử dụng đúng thuật toán yêu cầu (Bubble Sort, Selection Sort)

Xử lý được trường hợp mảng đầy

Có kiểm tra mã trùng

Định dạng đầu ra rõ ràng

5. Hạn chế cần khắc phục:
Thiếu validate dữ liệu (tuổi 18-30, điểm 0-10)

Không có xác nhận trước khi xóa

Chưa xử lý ngoại lệ nhập liệu

Sử dụng mảng tĩnh thay vì ArrayList linh hoạt

Không có chức năng lưu/đọc file