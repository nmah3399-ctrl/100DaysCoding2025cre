import java.util.Scanner;

public class Day79 {

    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        System.out.print("buat username: ");
        String username = n.nextLine();
        System.out.print("buat password: ");
        int password = n.nextInt();
        n.nextLine();

        System.out.println("\nAkun berhasil dibuat!");

        System.out.println("=== Login Ke Akun ===");
        while (true) {
            System.out.print("Username: ");
            String ulogin = n.nextLine();
            System.out.print("Password: ");
            int pLogin = n.nextInt();
            if (ulogin.equals(username) && pLogin==password) {
                System.out.println("Login Berhasil! ");
                break; // 
            } else {
                System.out.println("Username atau password salah! Coba lagi");
            }
        }
    }
    
}
