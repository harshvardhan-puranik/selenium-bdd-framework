package com.training.context;

import com.training.pages.ProductsPage;
import java.util.ArrayList;
import java.util.List;

public class TestContext {
    private ProductsPage productsPage;
    private final List<String> cartItems = new ArrayList<>();

    public ProductsPage getProductsPage() { return productsPage; }
    public void setProductsPage(ProductsPage productsPage) { this.productsPage = productsPage; }
    public List<String> getCartItems() { return cartItems; }
}
