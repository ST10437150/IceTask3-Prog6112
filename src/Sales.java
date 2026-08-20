public abstract class Sales implements ISales {
    private String shoeBrand;
    private int brandSales;

    public Sales(SalesModel model) {
        this.shoeBrand = model.ShoeBrand;
        this.brandSales = model.BrandSales;
    }

    @Override
    public String GetShoeBrand() {
        return shoeBrand;
    }

    @Override
    public int GetBrandSales() {
        return brandSales;
    }
}