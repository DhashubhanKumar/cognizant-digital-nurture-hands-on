package com.patterns.friend.mvc;

public class ProductController {
    private final Product model;
    private final ProductView view;

    public ProductController(Product model, ProductView view) {
        this.model = model;
        this.view = view;
    }

    public void setProductName(String name) {
        model.setName(name);
    }

    public String getProductName() {
        return model.getName();
    }

    public void setProductPrice(double price) {
        model.setPrice(price);
    }

    public double getProductPrice() {
        return model.getPrice();
    }

    public void updateView() {
        view.displayProductDetails(model.getId(), model.getName(), model.getPrice());
    }
}
