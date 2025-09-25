class ShoppingCart{
    int cart=0;
    void addItem(String itemName){
        System.out.println(itemName + " added to shopping cart");
        cart++;
        System.out.println("Total items in cart: " + cart);
    }
    void addItem(String item1, String item2){
        System.out.println(item1 + " and " + item2 + " added to shopping cart");
        cart+=2;
        System.out.println("Total items in cart: " + cart);
    }
    void addItem(String item1, int qauntity, float discount){
        System.out.println(qauntity + " of " + item1 + " added to shopping cart with " + discount + "% discount");
        cart+=qauntity;
        System.out.println("Total items in cart: " + cart);
    }
}
public class EL6 {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("Laptop");
        cart.addItem("Phone", "Headphones");
        cart.addItem("Monitor", 2, 10.0f);
    }
}
