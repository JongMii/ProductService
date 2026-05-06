package io.github.productservice.productservice.application.response;

public record productsResponse (
        String message,
        Product products
) {
    public record Product (
            String name
    ) {
//dwdw
    }
}
