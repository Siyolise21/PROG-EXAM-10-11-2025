public class ProductSales implements IProduct {
    private final int[][] productSales;
    private final int salesLimit = 500;

    public ProductSales(int[][] productSales) {
        this.productSales = productSales;
    }

    @Override
    public int[][] GetProductSales() {
        return productSales;
    }

    @Override
    public int GetTotalSales() {
        int total = 0;
        for (int[] yearSales : productSales) {
            for (int sales : yearSales) {
                total += sales;
            }
        }
        return total;
    }

    @Override
    public int GetSalesOverLimit() {
        int count = 0;
        for (int[] yearSales : productSales) {
            for (int sales : yearSales) {
                if (sales > salesLimit) {
                    count++;
                }
            }
        }
        return count;
    }

    @Override
    public int GetSalesUnderLimit() {
        int count = 0;
        for (int[] yearSales : productSales) {
            for (int sales : yearSales) {
                if (sales <= salesLimit) {
                    count++;
                }
            }
        }
        return count;
    }

    @Override
    public int GetProductsProcessed() {
        int count = 0;
        for (int[] yearSales : productSales) {
            count += yearSales.length;
        }
        return count;
    }

    @Override
    public double GetAverageSales() {
        int totalSales = GetTotalSales();
        int totalProducts = GetProductsProcessed();
        return totalProducts > 0 ? (double) totalSales / totalProducts : 0;
    }
}
