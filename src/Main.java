public class Main {
    public static void main(String[] args) {
        double[] sales = DataSet.getSales(); // Y
        double[] advertising = DataSet.getAdvertising(); // X

        LinearRegression model = new LinearRegression(advertising, sales);

        Print.printEquation(model.getB0(), model.getB1());

        double[] newX = {20, 35, 50, 65, 80};

        Print.printPredictions(model, newX);
    }
}
