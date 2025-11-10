package org.example.productsales;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductSalesTest {

    @Test
    public void GetSalesOverLimit_ReturnsNumberOfSales() {
        ProductSales ps = new ProductSales();
        int result = ps.GetSalesOverLimit();
        assertEquals(2, result, "There should be 2 sales over the limit of 500");
    }

    @Test
    public void GetSalesUnderLimit_ReturnsNumberOfSales() {
        ProductSales ps = new ProductSales();
        int result = ps.GetSalesUnderLimit();
        assertEquals(4, result, "There should be 4 sales under the limit of 500");
    }
}
