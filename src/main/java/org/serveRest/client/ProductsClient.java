package org.serveRest.client;

import io.restassured.response.Response;
import org.serveRest.model.ProductRequest;

import static io.restassured.RestAssured.*;

public class ProductsClient extends BaseClient{

    final String PRODUCTS = "/produtos";
    final String PRODUCTSID = "/produtos/{_id}";

    public Response getProducts() {
        return
                given()
                        .spec(super.set())
                        .get(PRODUCTS);
    }



    public Response getProductsById(String productId) {
        return
                given()
                        .spec(super.set())
                        .pathParams("_id", productId)
                        .get(PRODUCTSID)
                ;
    }

    public Response createProducts(ProductRequest productRequest) {
        return
                given()
                        .spec(super.set())
                        .when()
                        .body(productRequest)
                        .post(PRODUCTS)
                ;
    }

    public Response updateProduct(String idProduct, ProductRequest productRequest) {
        return
                given()
                        .spec(super.set())
                        .pathParams("_id", idProduct)
                        .when()
                        .body(productRequest)
                        .put()
                ;
    }

    public Response deleteProduct(String idProduct) {
        return
                given()
                        .spec(super.set())
                        .pathParams("_id",idProduct)
                        .when()
                        .delete()
                ;
    }
}
