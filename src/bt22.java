import java.util.Scanner;
import java.util.regex.Pattern;

public class bt22 {
    static Scanner scanner = new Scanner(System.in);

    static String fullName = "";
    static String email = "";
    static String phone = "";
    static String password = "";
    public static void main(String[] args) {
        int choice;

        do {
            showMenu();
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    inputUserInfo();
                    break;
                case 2:
                    normalizeName();
                    break;
                case 3:
                    checkEmail();
                    break;
                case 4:
                    checkPhone();
                    break;
                case 5:
                    checkPassword();
                    break;
                case 6:
                    System.out.println("Kết thúc chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 6);
    }

    static void showMenu() {
        System.out.println("\n************* QUẢN LÝ NGƯỜI DÙNG *************");
        System.out.println("1. Nhập thông tin người dùng");
        System.out.println("2. Chuẩn hóa họ tên");
        System.out.println("3. Kiểm tra email hợp lệ");
        System.out.println("4. Kiểm tra số điện thoại hợp lệ");
        System.out.println("5. Kiểm tra mật khẩu hợp lệ");
        System.out.println("6. Thoát");
        System.out.println("*********************************************");
    }

    static void inputUserInfo() {
        System.out.print("Nhập họ và tên: ");
        fullName = scanner.nextLine();

        System.out.print("Nhập email: ");
        email = scanner.nextLine();

        System.out.print("Nhập số điện thoại: ");
        phone = scanner.nextLine();

        System.out.print("Nhập mật khẩu: ");
        password = scanner.nextLine();
    }

    static void normalizeName() {
        if (fullName.isEmpty()) {
            System.out.println("Chưa nhập họ tên!");
            return;
        }

        fullName = fullName.trim().replaceAll("\\s+", " ");
        String[] parts = fullName.split(" ");
        StringBuilder result = new StringBuilder();

        for (String p : parts) {
            result.append(Character.toUpperCase(p.charAt(0)))
                    .append(p.substring(1).toLowerCase())
                    .append(" ");
        }

        fullName = result.toString().trim();
        System.out.println("Họ tên sau chuẩn hóa: " + fullName);
    }

    static void checkEmail() {
        String regex = "^[a-zA-Z0-9._]+@[a-zA-Z0-9.]+\\.[a-zA-Z]{2,6}$";

        if (Pattern.matches(regex, email)) {
            System.out.println("Email hợp lệ");
        } else {
            System.out.println("Email không hợp lệ");
        }
    }

    static void checkPhone() {
        // Số điện thoại Việt Nam: 0 + (3|5|7|8|9) + 8 số
        String regex = "^0[35789][0-9]{8}$";

        if (Pattern.matches(regex, phone)) {
            System.out.println("Số điện thoại hợp lệ");
        } else {
            System.out.println("Số điện thoại không hợp lệ");
        }
    }

    static void checkPassword() {
        String regex =
                "^(?=.*[a-z])" +     // chữ thường
                        "(?=.*[A-Z])" +       // chữ hoa
                        "(?=.*\\d)" +         // chữ số
                        "(?=.*[@#$!%])" +     // ký tự đặc biệt
                        ".{8,}$";              // ít nhất 8 ký tự

        if (Pattern.matches(regex, password)) {
            System.out.println("Mật khẩu hợp lệ");
        } else {
            System.out.println("Mật khẩu không hợp lệ");
        }
    }
}
