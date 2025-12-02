import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Mail extends Delivery {
    public String typeOfdelivery;
    public String typeOfcountry;
    public String regionOfClient;
    public String adress;

    public Mail() {}

    public void mail() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(getDatabaseOfDelivery(), true))){
            Scanner sc = new Scanner(System.in);
            typeOfdelivery = "Ви обрали поштою.";
            System.out.println(typeOfdelivery);
            System.out.println("Введіть назву країни: ");
            typeOfcountry = sc.nextLine();
            System.out.println("Введіть регіон куди доставити: ");
            regionOfClient = sc.nextLine();
            System.out.println("Введіть адресу куди доставити: ");
            adress = sc.nextLine();
            System.out.println(typeOfdelivery + "\nВаш регіон: " + regionOfClient + "\nВаша адреса: " + adress);
            bw.write("Тип доставки: " + typeOfdelivery + " Назва країни: " + typeOfcountry + " Регіон:" + regionOfClient + " Адреса: " + adress);
            bw.newLine();
            Sklad sk = new Sklad();
            sk.infosklad();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}