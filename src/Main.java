import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Unesite broj:");
        Scanner input = new Scanner(System.in);
        String uneseniBroj = input.nextLine();
        double broj = Double.parseDouble(uneseniBroj);
        double[] novcanice = new double[] {500,200,100,50,20,10,5,2,1,0.50,0.20,0.1,0.05,0.02,0.01};
        for(double novcanica : novcanice) {
            int kolicina = (int)(broj / novcanica);
            System.out.println("Trgovkinja treba " + kolicina + " novcanica od " + novcanica);
            broj %= novcanica;
        }
    }
}
