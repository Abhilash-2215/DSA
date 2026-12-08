
import java.util.ArrayList;
import java.util.Scanner;

class Product
{
    String name;double price;int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}
public class ShoppingCart{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> cart=new ArrayList<>();
        
        cart.add(new Product("Pen",10,2));
        cart.add(new Product("Book",50,1));

        System.out.println("Cart Items");
        for(Product p : cart)
        {
            System.out.println(p.name+ " "+p.price+" "+p.quantity);

        }
        cart.get(0).quantity=5;
        cart.remove(1);

        double total=0;
        System.out.println("\n updated cart");
        for(Product p : cart)
        {
            double amount = p.price*p.quantity;
            total+=amount;
           System.out.println(p.name+ " "+p.price+" "+p.quantity);

        }System.out.println("\n total amount="+total);


    }
}