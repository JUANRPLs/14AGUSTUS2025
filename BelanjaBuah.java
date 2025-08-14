import java.util.Scanner;

public class BelanjaBuah {
    public static void main(String[] args) {
        int Kaca=6,Pintu=4;
        double hargakaca=200000, hargaPintu=110000;
        double total, bayar, kembalian;

        total=(Kaca*hargakaca)+(Pintu*hargaPintu);
        System.out.println("total kaca yang di beli: "+Kaca+ " dan  Pintu . "+Pintu);
        System.out.println("total pembayaran: "+total);
        Scanner input = new Scanner(System.in);
        System.out.println("Masukan pembayaran: ");
        bayar = input.nextDouble();
        kembalian = bayar - total;
        System.out.println("Kembalian: " + kembalian);


    

        
    }
}
