public class RunApplication {
    public static void main(String[] args) {
        SalesModel model = new SalesModel();
        model.ShoeBrand = "NIKE";
        model.BrandSales = 100;

        PrintSales printSales = new PrintSales(model);
        printSales.Print();
    }
}