

import controller.ContactController;
import model.Contact;
import utils.ValidationUtils;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ContactController controller = new ContactController();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n---- CHƯƠNG TRÌNH QUẢN LÝ DANH BẠ ----");
            System.out.println("Chọn chức năng theo số (để tiếp tục):");
            System.out.println("1. Xem danh sách");
            System.out.println("2. Thêm mới");
            System.out.println("3. Cập nhật");
            System.out.println("4. Xoá");
            System.out.println("5. Tìm kiếm");
            System.out.println("6. Đọc từ file");
            System.out.println("7. Ghi vào file");
            System.out.println("8. Thoát");
            System.out.print("Chọn chức năng: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1": displayContacts(); break;
                case "2": addContact(); break;
                case "3": updateContact(); break;
                case "4": deleteContact(); break;
                case "5": searchContact(); break;
                case "6": readFromFile(); break;
                case "7": writeToFile(); break;
                case "8": System.exit(0);
                default: System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại.");
            }
        }
    }

    private static void displayContacts() {
        List<Contact> list = controller.getContactList();
        if (list.isEmpty()) {
            System.out.println("Danh bạ hiện đang trống.");
            return;
        }
        int count = 0;
        for (Contact c : list) {
            System.out.println(c.toString());
            count++;
            if (count % 5 == 0 && count < list.size()) {
                System.out.print("Nhấn Enter để xem tiếp...");
                scanner.nextLine();
            }
        }
    }

    private static void addContact() {
        System.out.println("\n--- Thêm mới danh bạ ---");
        String phone = inputField("Số điện thoại (10 số, bắt đầu bằng 0): ", true, "phone");
        if (controller.findByPhone(phone) != null) {
            System.out.println("Số điện thoại này đã tồn tại trong danh bạ!");
            return;
        }
        String group = inputField("Nhóm: ", true, "text");
        String name = inputField("Họ tên: ", true, "text");
        String gender = inputField("Giới tính: ", true, "text");
        String address = inputField("Địa chỉ: ", true, "text");
        String dob = inputField("Ngày sinh (dd/MM/yyyy): ", true, "text");
        String email = inputField("Email: ", true, "email");

        Contact newContact = new Contact(phone, group, name, gender, address, dob, email);
        controller.addContact(newContact);
        System.out.println("Thêm danh bạ thành công!");
    }

    private static void updateContact() {
        System.out.println("\n--- Cập nhật danh bạ ---");
        System.out.print("Nhập số điện thoại cần sửa (Enter để thoát): ");
        String phone = scanner.nextLine();
        if (phone.isEmpty()) return;

        Contact existing = controller.findByPhone(phone);
        if (existing == null) {
            System.out.println("Không tìm được danh bạ với số điện thoại trên.");
            return;
        }

        System.out.println("Nhập thông tin mới (nhập lại thông tin đầy đủ):");
        String group = inputField("Nhóm: ", true, "text");
        String name = inputField("Họ tên: ", true, "text");
        String gender = inputField("Giới tính: ", true, "text");
        String address = inputField("Địa chỉ: ", true, "text");
        String dob = inputField("Ngày sinh (dd/MM/yyyy): ", true, "text");
        String email = inputField("Email: ", true, "email");

        Contact updatedContact = new Contact(phone, group, name, gender, address, dob, email);
        controller.updateContact(phone, updatedContact);
        System.out.println("Cập nhật thành công!");
    }

    private static void deleteContact() {
        System.out.println("\n--- Xóa danh bạ ---");
        System.out.print("Nhập số điện thoại cần xóa (Enter để thoát): ");
        String phone = scanner.nextLine();
        if (phone.isEmpty()) return;

        if (controller.findByPhone(phone) == null) {
            System.out.println("Không tìm được danh bạ với số điện thoại trên.");
            return;
        }

        System.out.print("Bạn có chắc chắn muốn xóa? (Nhập 'Y' để xác nhận): ");
        String confirm = scanner.nextLine();
        if (confirm.equalsIgnoreCase("Y")) {
            controller.deleteContact(phone);
            System.out.println("Đã xóa danh bạ thành công.");
        }
    }

    private static void searchContact() {
        System.out.print("Nhập số điện thoại hoặc họ tên cần tìm: ");
        String keyword = scanner.nextLine();
        List<Contact> results = controller.searchContacts(keyword);
        if (results.isEmpty()) {
            System.out.println("Không tìm thấy kết quả phù hợp.");
        } else {
            for (Contact c : results) {
                System.out.println(c.toString());
            }
        }
    }

    private static void readFromFile() {
        System.out.print("Cảnh báo: Đọc từ file sẽ xóa toàn bộ danh bạ hiện tại trong bộ nhớ. Bạn có đồng ý? (Y/N): ");
        if (scanner.nextLine().equalsIgnoreCase("Y")) {
            controller.loadFromFile();
            System.out.println("Đã tải danh bạ từ file thành công.");
        }
    }

    private static void writeToFile() {
        System.out.print("Cảnh báo: Ghi vào file sẽ ghi đè nội dung file hiện tại. Bạn có đồng ý? (Y/N): ");
        if (scanner.nextLine().equalsIgnoreCase("Y")) {
            controller.saveToFile();
            System.out.println("Đã ghi danh bạ vào file thành công.");
        }
    }


    private static String inputField(String prompt, boolean required, String type) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (required && !ValidationUtils.isNotEmpty(input)) {
                System.out.println("Lỗi: Trường này là bắt buộc, không được để trống!");
                continue;
            }
            if (type.equals("phone") && !ValidationUtils.isValidPhone(input)) {
                System.out.println("Lỗi: Định dạng số điện thoại không hợp lệ!");
                continue;
            }
            if (type.equals("email") && !ValidationUtils.isValidEmail(input)) {
                System.out.println("Lỗi: Định dạng email không hợp lệ!");
                continue;
            }
            break;
        }
        return input;
    }
}