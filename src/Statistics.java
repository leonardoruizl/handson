public class Statistics {
    public static double media(double[] valores) {
        double suma = 0;
        for (double v : valores) {
            suma += v;
        }
        return suma / valores.length;
    }

    public static double pendiente(double[] x, double[] y, double meanX, double meanY) {
        double num = 0;
        double den = 0;

        for (int i = 0; i < x.length; i++) {
            num += (x[i] - meanX) * (y[i] - meanY);
            den += (x[i] - meanX) * (x[i] - meanX);
        }
        return num / den;
    }
}
