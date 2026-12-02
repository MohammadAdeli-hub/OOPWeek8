package ie.atu.oop.week8;

import java.util.ArrayList;

public class ProductService {
    private ArrayList<Product> products=new ArrayList<>();
    public void addProduct(Product product){
        products.add(product);

    }
    public void  displayProducts(){
        for(Product product:products){
            System.out.println(product);
            System.out.printf("Final price: %.2f%n",
                    product.calculatePrice());
        }
    }
    public double calculatTotalPrice(){
        double totalPrice=0;
        for(Product product:products){
            totalPrice+=product.calculatePrice();
        }
        return totalPrice;
    }
}
