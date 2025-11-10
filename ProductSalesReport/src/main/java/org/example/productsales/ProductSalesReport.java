package org.example.productsales;

public class ProductSalesReport {
    public static void main(String[] args) {

        int [][] sales =
                {{300, 150, 700},
                {250, 200, 600}};

        ProductSales ps = new ProductSales() {
            @Override
            public int MinSales(int[][] productSales) {
                return 0;
            }
        };

        int total = ps.TotalSales(sales);
        double average = ps.AverageSales(sales);
        int max = ps.MaxSales(sales);
        int min = ps.MinSales(sales);

        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("____________________________");
        System.out.println("Total sales: " + total);
        System.out.println("Average sales: " + average);
        System.out.println("Max sales: " + max);
        System.out.println("Min sales: " + min);
        System.out.println("____________________________");

    }
}