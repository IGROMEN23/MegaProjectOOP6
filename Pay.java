import java.util.Scanner;

public abstract class Pay extends Basket {
    public String paymentType;
    private double paymentAmount;
    public String bankType;
    private double paymentMultiplier = 1.20;

    public Pay() {

    }
    public void processPayment() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Виберіть тип оплати:");
        System.out.println("1.Оплата карткою.");
        System.out.println("2.Оплата готівкою.");
        byte chose = sc.nextByte();
        if(chose == 1) {
            paymentType = "Ви обрали оплата карткою";
            System.out.println(paymentType);
            System.out.println("Оберіть тип банку, яким будете розраховуватися: ");
            bankType = sc.nextLine();
            System.out.println(bankType);
            paymentAmount = basketTotalCost * paymentMultiplier;
            System.out.println("З урахуванням зборів та комісій: " + paymentAmount);
            Delivery del = new Delivery();
            del.delivery();
        } else if (chose == 2) {
            paymentType = "Ви обрали оплата готівкою";
            System.out.println(paymentType);
            Delivery del = new Delivery();
            del.delivery();
        }
    }
    public abstract void receipt();
    public abstract void barcode();
    public abstract void dataOfPay();
    public double getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(double paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public double getPaymentMultiplier() {
        return paymentMultiplier;
    }

    public void setPaymentMultiplier(double paymentMultiplier) {
        this.paymentMultiplier = paymentMultiplier;
    }
}