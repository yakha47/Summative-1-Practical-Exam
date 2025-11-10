package com.example.productsales;

import org.example.productsales.ProductSales;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductSalesTest {

    private final ProductSales ps = new ProductSales() {
        @Override
        public int MinSales(int[][] productSales) {
            return 0;
        }
    };
    private final int[][] sales = {
            {300, 150, 700},
            {250, 200, 600}
    };
    private ProductSales productSales;

    @Test
    void testTotalSales() {
        assertEquals(2200, ps.TotalSales(sales));
    }

    @Test
    void testAverageSales() {
        assertEquals(366.67, ps.AverageSales(sales), 0.01);
    }

    @Test
    void testMaxSale() {
        assertEquals(700, ps.MaxSales(sales));
    }

    @Test
    void testMinSale() {
        assertEquals(150, ps.MinSale(sales));
    }

    @Test
    void CalculateTotalSales_ReturnsTotalSales() {
        int expectedTotal = 2200; // 300 + 150 + 700 + 250 + 200 + 600
        int actualTotal = productSales.TotalSales(sales);
        assertEquals(expectedTotal, actualTotal,
                "TotalSales should correctly calculate the sum of all product sales.");
    }

    /**
     * Test Name: AverageSales_ReturnsAverage
     * Test Purpose:
     *   Supply product sales data to the AverageSales method.
     *   Verify that the correct average value is returned.
     */
    @Test
    void AverageSales_ReturnsAverage() {
        double expectedAverage = 2200.0 / 6; // total / number of entries
        double actualAverage = productSales.AverageSales(sales);
        assertEquals(expectedAverage, actualAverage, 0.001,
                "AverageSales should correctly calculate the average of all product sales.");
    }
}
