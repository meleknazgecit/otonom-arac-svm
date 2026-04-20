import java.util.*;

class SVMModel {
    double w1 = 0;
    double w2 = 0;
    double b = 0;

    double ogrenmeOrani = 0.01;
    double lambda = 0.01;
    int epoch = 1000;

    void egit(List<Nokta> veri) {
        for (int e = 0; e < epoch; e++) {
            for (Nokta n : veri) {

                double sonuc = w1 * n.x + w2 * n.y + b;

                if (n.etiket * sonuc >= 1) {
                    w1 -= ogrenmeOrani * (2 * lambda * w1);
                    w2 -= ogrenmeOrani * (2 * lambda * w2);
                } else {
                    w1 -= ogrenmeOrani * (2 * lambda * w1 - n.etiket * n.x);
                    w2 -= ogrenmeOrani * (2 * lambda * w2 - n.etiket * n.y);
                    b -= ogrenmeOrani * (-n.etiket);
                }
            }
        }
    }

    int tahmin(Nokta n) {
        double sonuc = w1 * n.x + w2 * n.y + b;
        return sonuc >= 0 ? 1 : -1;
    }
}