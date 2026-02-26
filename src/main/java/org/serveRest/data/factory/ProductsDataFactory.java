package org.serveRest.data.factory;

import net.datafaker.Faker;
import org.serveRest.client.ProductsClient;
import org.serveRest.model.ProductRequest;

public class ProductsDataFactory {

    Faker faker = new Faker();

    public ProductRequest newProductValid() {
        ProductRequest productRequest = new ProductRequest();



        return productRequest;
    }



}
