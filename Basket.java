import java.util.Arrays;
import java.util.Scanner;

public class Basket extends Product {
    public static String[] productNames = new String[10];
    public static int[] quantityInBasket = new int[100];
    protected int basketTotalCost;

    public Basket() {

    }
    public void processBasket() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введіть кількість продуктів:");
        int count = sc.nextInt();
        for (int i = 0; i < productNames.length; i++) {
            productNames[i] = getProductNames();
            quantityInBasket[i] = getQuantityAvailable();
            for (int j = 0; j <= count; j++) {
                price = price + price;
            }
            basketTotalCost = price;
            System.out.println(basketTotalCost);
        }
        System.out.println(Arrays.toString(productNames) + " " + Arrays.toString(quantityInBasket));
        Order order = new Order();
        order.processOrder(productNames, quantityInBasket, basketTotalCost);
    }
}
