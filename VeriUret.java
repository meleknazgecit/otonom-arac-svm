import java.util.*;

class VeriUret {
    static List<Nokta> uret(int adet) {
        List<Nokta> veri = new ArrayList<>();
        Random r = new Random();

        for (int i = 0; i < adet; i++) {
            double x = r.nextDouble() * 10;
            double y = r.nextDouble() * 10;

            if (x + y > 10) {
                veri.add(new Nokta(x, y, 1));
            } else {
                veri.add(new Nokta(x, y, -1));
            }
        }
        return veri;
    }
}