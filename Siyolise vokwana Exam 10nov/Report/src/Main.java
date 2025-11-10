//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String[] productQuarter ={"Quarter1","Quarter2","Quarter3"};
        String[] duration ={"Year1","Year2"};
        int[][] ProductSales ={
                {300,150,700},
                {250,200,600}
        };
        ProductSales s = new ProductSales(); //

        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("---------------------------");

        int total = s.TotalSales(ProductSales);//stores the total sales answer
        double average = s.AverageSales(ProductSales);//stores the average answer
        int max = s.MaxSale(ProductSales); //stores the max answer
        int min = s.MinSale(ProductSales); //stores the min answer

        System.out.println("Total sales: " + total);
        System.out.printf("Average sales: %.0f%n", average);
        System.out.println("Maximum sale: " + max);
        System.out.println("Minimum sale: " + min);

    }
}




