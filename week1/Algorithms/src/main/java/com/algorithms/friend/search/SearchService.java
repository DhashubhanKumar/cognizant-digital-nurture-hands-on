package com.algorithms.friend.search;

public class SearchService {

    public static Product findProductLinear(Product[] products, String targetTitle) {
        if (products == null || targetTitle == null) return null;
        for (Product product : products) {
            if (product.getTitle().equalsIgnoreCase(targetTitle)) {
                return product;
            }
        }
        return null;
    }

    public static Product findProductBinary(Product[] sortedProducts, String targetTitle) {
        if (sortedProducts == null || targetTitle == null) return null;
        int low = 0;
        int high = sortedProducts.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int comp = sortedProducts[mid].getTitle().compareToIgnoreCase(targetTitle);

            if (comp == 0) {
                return sortedProducts[mid];
            } else if (comp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return null;
    }
}
