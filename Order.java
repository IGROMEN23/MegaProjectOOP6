import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Random;

public class Order extends Pay {
    private int orderNumber;
    private String ordersFile = "databaseOfOrders.txt";

    public Order() {

    }

    @Override
    public void receipt() {
        System.out.println("Ваш номер рахунку: " + orderNumber++);
    }

    @Override
    public void barcode() {
        Random rm = new Random();
        int random = rm.nextInt(0, 100000);
        System.out.println("Ваш штрих код: " + random);
    }

    @Override
    public void dataOfPay() {
        System.out.println(LocalDateTime.of(2025, 9, 23, 10, 54));
    }

    public void processOrder(String[] NameProducts, int[] countOfProduct, int cost) {
        int num = orderNumber++;
        System.out.println(num);
        ordersFile = "Номер замовлення: " + orderNumber;
        System.out.println("Номер замовлення: " + orderNumber);
        System.out.println("Список замовлення: " + Arrays.toString(NameProducts));;
        System.out.println("Ціна за всі товари: " + cost);
        processPayment();
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(int orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getOrdersFile() {
        return ordersFile;
    }

    public void setOrdersFile(String ordersFile) {
        this.ordersFile = ordersFile;
    }
}