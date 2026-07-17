import java.util.Scanner; //imp input
import java.time.LocalTime; //imp time
import java.time.LocalDate;
import java.time.format.DateTimeFormatter; //imp DateTimeFormatter

public class Program {
     public static void main (String[] args) {
        //create obj
        PaymentSystem system = new PaymentSystem();
        Scanner input = new Scanner(System.in);
        LocalDate localDate = LocalDate.now(); 
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

        //Varaibles 
        String amount;
        String cardNumber;
        String cvv;

        System.out.print("Enter amount: ");
        amount = input.nextLine();

        System.out.print("Enter Card Number (16 digits): ");
        cardNumber = input.nextLine();

        System.out.print("Enter cvv (3 digits): ");
        cvv = input.nextLine();
        
        //new line
        System.out.println("");

        //Display TRANSACTION
        System.out.println("----------------------------------------");
        System.out.println("           TRANSACTION             ");
        System.out.print  ("----------------------------------------\n");
        //Date
        System.out.println("DATE " + localDate);
        System.out.println("TIME " + LocalTime.now().format(formatter));
        System.out.println("");
        system.processPayment(amount,cardNumber,cvv);

        //Type
        System.out.println("----------------------------------------");
        System.out.println("               VISA                   ");
        System.out.print  ("----------------------------------------\n");
        //close input
        input.close();
    }
}
