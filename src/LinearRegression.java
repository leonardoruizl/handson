public class LinearRegression {
    private final double b0;
    private final double b1;

    public LinearRegression(double[] x, double[] y) {
        double meanX = Statistics.media(x);
        double meanY = Statistics.media(y);

        this.b1 = Statistics.pendiente(x, y, meanX, meanY);
        this.b0 = meanY - (b1 * meanX);
    }

    public double predecir(double x) {
        return b0 + (b1 * x);
    }

    public double getB0() {
        return b0;
    }

    public double getB1() {
        return b1;
    }
}
