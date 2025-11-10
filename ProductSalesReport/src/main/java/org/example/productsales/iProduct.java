package org.example.productsales;

public interface iProduct {
    int TotalSales(int[][] productSales);
    double AverageSales(int[][] productSales);
    int MaxSales(int[][] productSales);
    int MinSales(int[][] productSales);
    int MinSale(int[][] productSales);
}
