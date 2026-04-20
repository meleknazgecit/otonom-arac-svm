import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<Nokta> veri = VeriUret.uret(100);

        SVMModel model = new SVMModel();
        model.egit(veri);

        int dogru = 0;

        for (Nokta n : veri) {
            int tahmin = model.tahmin(n);
            if (tahmin == n.etiket) {
                dogru++;
            }
        }

        System.out.println("Doğruluk: " + (dogru / (double) veri.size()));
        System.out.println("w1: " + model.w1);
        System.out.println("w2: " + model.w2);
        System.out.println("b: " + model.b);
    }
}