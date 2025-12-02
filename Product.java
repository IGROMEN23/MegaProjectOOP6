import java.io.*;
import java.util.Scanner;

public class Product {
    private String productNames = "1.Iphone X\n" + "2.Ipad 4\n" + "3.Samsung S24\n" + "4.Oppo A53";
    private int quantityAvailable;
    protected int price;
    private String specifications;
    private byte rating;
    private String productsFile = "test.txt";

    public Product() {

    }
    public void product() {
        Client cl = new Client();
        Scanner sc = new Scanner(System.in);
        Scanner chose = new Scanner(System.in);
        System.out.println("Виберіть товар: ");
        byte prod = sc.nextByte();
        if(prod == 1) {
            System.out.println("Ви обрали: Iphone X");
            quantityAvailable = 15;
            price = 15000;
            specifications = "3000 mAh, 4/64 GB";
            rating = 6;
            System.out.println("В наявності: " + quantityAvailable + "\nЦіна: " + price + "\nХарактеристика: " + specifications + "\nОцінка товару: " + rating + " ");
            System.out.println("Хочете повернутися до назад до товарів: ");
            if(chose.nextLine().equals("Так")) {
                product();
            } else {
                cl.showClientActions();
            }
        } else if (prod == 2) {
            quantityAvailable = 10;
            price = 35000;
            specifications = "4000 mAh, 4/64 GB";
            rating = 7;
            System.out.println("В наявності: " + quantityAvailable + "\nЦіна: " + price + "\nХарактеристика: " + specifications + "\nОцінка товару: " + rating + " ");
            System.out.println("Хочете повернутися до назад до товарів: ");
            if(chose.nextLine().equals("Так")) {
                product();
            } else {
                cl.showClientActions();
            }
        } else if (prod == 3) {
            quantityAvailable = 7;
            price = 66000;
            specifications = "5500 mAh, 4/64 GB";
            rating = 8;
            System.out.println("В наявності: " + quantityAvailable + "\nЦіна: " + price + "\nХарактеристика: " + specifications + "\nОцінка товару: " + rating + " ");
            System.out.println("Хочете повернутися до назад до товарів: ");
            if(chose.nextLine().equals("Так")) {
                product();
            } else {
                cl.showClientActions();
            }
        } else if (prod == 4) {
            quantityAvailable = 4;
            price = 5000;
            specifications = "4000 mAh, 4/64 GB";
            rating = 1;
            System.out.println("В наявності: " + quantityAvailable + "\nЦіна: " + price + "\nХарактеристика: " + specifications + "\nОцінка товару: " + rating + " ");
            System.out.println("Хочете повернутися до назад до товарів: ");
            if(chose.nextLine().equals("Так")) {
                product();
            } else {
                cl.showClientActions();
            }
        } else {
            System.out.println("Такого продукту немає!");
        }
    }
    public void changeResponse() {
        Response rsp = new Response();
        rsp.addProductReview();
    }
    public void takeInBasket() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ви вже вибрали що хочете купити?: ");
        String chose1 = sc.nextLine();
        if(chose1.equals("Так")) {
            Basket bs = new Basket();
            bs.processBasket();
        }
    }
    public void aboutOfProduct(String nameproduct, int costproduct, String character, byte rating, int countproduct) {
        setProductNames(nameproduct);
        price = costproduct;
        setSpecifications(character);
        setRating(rating);
        setQuantityAvailable(countproduct);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(productsFile, true))){
            bw.newLine();
            bw.write("Назва товару: " + nameproduct + "\nЦіна за товар: " + costproduct + "\nХарактеристика товару: " + character + "\nРейтинг товару: " + rating + "\nКількість товару у наявності: " + countproduct);
            bw.newLine();
        }catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public String getProductNames() {
        return productNames;
    }

    public void setProductNames(String productNames) {
        this.productNames = productNames;
    }

    public int getQuantityAvailable() {
        return quantityAvailable;
    }

    public void setQuantityAvailable(int quantityAvailable) {
        this.quantityAvailable = quantityAvailable;
    }

    public String getSpecifications() {
        return specifications;
    }

    public void setSpecifications(String specifications) {
        this.specifications = specifications;
    }

    public byte getRating() {
        return rating;
    }

    public void setRating(byte rating) {
        this.rating = rating;
    }

    public String getProductsFile() {
        return productsFile;
    }

    public void setProductsFile(String productsFile) {
        this.productsFile = productsFile;
    }
}