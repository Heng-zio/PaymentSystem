public class PaymentSystem {

    //Outer class method demonstrating a local inner class
    public void processPayment(String amount, String cardNumber, String cvv) {
        System.out.println("Starting payment processing for amount: $" + amount);

        //Local Inner Class - defined insided the method
        //Only accessible within processPayment()
        //Perfect for helper logic that has no use outside this method
        class ValidationHelper {

            //Can access final / effectively final variabless from enlosing method
            private final String transactionId;

            //Generate TXN 
            public ValidationHelper() {
                this.transactionId = "TXN-" + System.currentTimeMillis();
            }

            //Check amount
            public boolean validateAmount() {
                try {
                    double amt = Double.parseDouble(amount);
                    if (amt <= 0) {
                        System.out.println("Invalid amount: must be greater than zero. \n");
                        return false;
                    }
                    return true;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid amound format. \n");
                    return false;
                }
            }

            //Check cardNumber
            public boolean validateCardNumber() {
                if (cardNumber == null || cardNumber.length() != 16 || !cardNumber.matches("\\d+")) {
                    System.out.println("Invalid card number: must be 16 digits. \n");
                    return false;
                }
                return true;
            }

            //Check CVV 
            public boolean validateCVV() {
                if (cvv == null || cvv.length() != 3 || !cvv.matches("\\d{3}")) {
                    System.out.println("Invalid CVV: must be 3 digits. \n");
                    return false;
                }
                return true;
            }

            
            // public void logValidation(String status) {
            //     System.out.println("Transaction ID: [" + transactionId + "]\n");
            //     System.out.println("----------Validation "+ status +"--------------\n");
            // }
            //Print transaction Id of each transaction
            public void logValidation() {

                if (validateAmount() == true && validateCardNumber() == true && validateCVV() == true) {
                System.out.println("Transaction ID: [" + transactionId + "]\n");
                System.out.println("----------Validation started--------------\n");
                } else {
                System.out.println("Transaction ID: [" + transactionId + "]\n");
                System.out.println("----------Validation false--------------\n");
                }
                
            }
        }

        //Using the local inner class
        ValidationHelper validator = new ValidationHelper();
        validator.logValidation();

        if (validator.validateAmount() && validator.validateCardNumber() && validator.validateCVV()) {
            System.out.println("✅ Payment validated successfully!");
            System.out.println("Processing payment of $" + amount + " with card ending in ****" + cardNumber.substring(3,15) + "\n");

        } else {
            System.out.println("❌ Payment validation failed. transaction aborted. \n");
        }
    }
}