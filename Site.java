import java.io.*;
import java.util.Scanner;


public class Site {
    private String clientsFile = "c.txt";
    private static String socialPlatforms = "Discord " + "Twitch " + "YouTube " + "Telegram " + "X" + "\n";
    public String clientName;
    protected String clientPassword;
    public Site() {

    }
    public void site() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Оберіть що хочете зробити: ");
        System.out.println("1.Реєстрація: ");
        System.out.println("2.Авторизація: ");
        byte chose = sc.nextByte();
        if(chose == 1) {
            registrationOnSite();
        } else {
            autorizationOnSite();
        }
    }
    public void autorizationOnSite() {
        Scanner scanner = new Scanner(System.in);
        Scanner sc = new Scanner(System.in);
        System.out.print(getSocialPlatforms());
        System.out.println("Введіть ім'я: ");
        clientName = scanner.nextLine();
        System.out.println("Введіть пароль: ");
        clientPassword = sc.nextLine();
        Product pr = new Product();
        System.out.println(pr.getProductNames());
        pr.product();
    }
    public void registrationOnSite() {
        Admin admin = new Admin();
        String[][] str = new String[1][2];
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть ім'я: ");
        clientName = scanner.nextLine();
        System.out.println("Введіть пароль: ");
        clientPassword = scanner.nextLine();
        for (int i = 0; i < str.length; i++) {
            for (int j = 0; j < str.length; j++) {
                str[i][j] = clientName + " " + clientPassword;
                autorizationOnSite();
            }
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(clientsFile, true))){
            bw.write(clientName + " " + clientPassword + "\n");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        setClientsFile(clientName + " " + clientPassword);
        if(clientName.equals(admin.NameAdmin)) {
            if(clientPassword.equals(admin.getPasswordAdmin())) {
                System.out.println("Ви увійшли як Адмін");
                admin.posibilities();
            } else {
                System.out.println("Пароль не вірний");
                autorizationOnSite();
            }
        }
    }
    public void checkdatabaseOfClients() {
        try (BufferedReader br = new BufferedReader(new FileReader(clientsFile))){
            String ln;
            while ((ln = br.readLine()) != null) {
                System.out.println(ln);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public String getClientsFile() {
        return clientsFile;
    }

    public void setClientsFile(String clientsFile) {
        this.clientsFile = clientsFile;
    }

    public String getSocialPlatforms() {
        return socialPlatforms;
    }

    public void setSocialPlatforms(String socialPlatforms) {
        Site.socialPlatforms = socialPlatforms;
    }
}
