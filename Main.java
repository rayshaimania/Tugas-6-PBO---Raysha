import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== PILIH PERANGKAT ===");
        System.out.println("[1] Samsung");
        System.out.println("[2] Toshiba");
        System.out.println("[3] MacBook");
        System.out.print("Pilihan> ");
        int pilihanHP = input.nextInt();

        Phone myPhone;
        if (pilihanHP == 2) {
            myPhone = new Toshiba();
        } else if (pilihanHP == 3) {
            myPhone = new MacBook();
        } else {
            myPhone = new Samsung();
        }

        PhoneUser user = new PhoneUser(myPhone);
        String aksi;

        while (true) {
            System.out.println("\n=== APLIKASI INTERFACE ===");
            System.out.println("[1] Nyalakan HP");
            System.out.println("[2] Matikan HP");
            System.out.println("[3] Perbesar Volume");
            System.out.println("[4] Kecilkan Volume");
            System.out.println("[0] Keluar");
            System.out.println("--------------------------");
            System.out.print("Pilih aksi> ");
            aksi = input.next();

            if (aksi.equalsIgnoreCase("1")) {
                user.turnOnThePhone();
            } else if (aksi.equalsIgnoreCase("2")) {
                user.turnOffThePhone();
            } else if (aksi.equalsIgnoreCase("3")) {
                user.makePhoneLouder();
            } else if (aksi.equalsIgnoreCase("4")) {
                user.makePhoneSilent();
            } else if (aksi.equalsIgnoreCase("0")) {
                System.exit(0);
            } else {
                System.out.println("Aksi salah!");
            }
        }
    }
}