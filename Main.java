class Bank {

    void transferUang(int jumlah, String rekeningTujuan) {
        System.out.println("Transfer " + jumlah + " ke rekening " + rekeningTujuan);
    }

    void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        System.out.println("Transfer " + jumlah + " ke " + rekeningTujuan + " Bank " + bankTujuan);
    }

    void transferUang(int jumlah, String rekeningTujuan, String bankTujuan, String berita) {
        System.out.println("Transfer " + jumlah + " ke " + rekeningTujuan +
                " Bank " + bankTujuan + " | Berita: " + berita);
    }

    void sukuBunga() {
        System.out.println("Suku bunga standar adalah 3%");
    }
}

class BankBNI extends Bank {

    @Override
    void sukuBunga() {
        System.out.println("Suku bunga BNI adalah 4%");
    }

    @Override
    void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        if(bankTujuan.equalsIgnoreCase("BNI")) {
            System.out.println("Transfer ke sesama BNI - Gratis");
        } else {
            System.out.println("Transfer ke bank lain - Biaya 6500");
        }
    }
}

class BankBCA extends Bank {

    @Override
    void sukuBunga() {
        System.out.println("Suku bunga BCA adalah 4.5%");
    }

    @Override
    void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        if(bankTujuan.equalsIgnoreCase("BCA")) {
            System.out.println("Transfer ke sesama BCA - Gratis");
        } else {
            System.out.println("Transfer ke bank lain - Biaya 6500");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Bank bank = new Bank();
        BankBNI bni = new BankBNI();
        BankBCA bca = new BankBCA();

        System.out.println("=== OVERLOADING ===");
        bank.transferUang(100000, "123456");
        bank.transferUang(200000, "123456", "BNI");
        bank.transferUang(300000, "123456", "BCA", "Bayar Kuliah");

        System.out.println("\n=== OVERRIDING ===");
        bni.sukuBunga();
        bca.sukuBunga();

        bni.transferUang(100000, "123456", "BNI");
        bni.transferUang(100000, "123456", "BCA");

        bca.transferUang(100000, "123456", "BCA");
        bca.transferUang(100000, "123456", "BNI");
    }
}