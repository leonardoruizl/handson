public class Print {
    public static void printEquation(double b0, double b1) {
        System.out.printf("Ecuación de Regresión: y = %.4f + %.4f * x%n\n", b0, b1);
    }

    public static void printPredictions(LinearRegression modelo, double[] newX) {
        System.out.println("Predicciones:");
        for (double x : newX) {
            double yPrediction = modelo.predecir(x);
            System.out.printf("Advertising = %.0f -> Predicted Sales = %.2f%n", x, yPrediction);
        }
    }
}
