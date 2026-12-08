package Connection;

public class Customer {

        private String customerID;
        private String cardNO;
        private double balance;
        private String type;
        private String bank;
        private static String finCode;

      public Customer(String customerID,String cardNO,double balance,String type,String bank) {
          this.balance = balance;
          this.bank = bank;
          this.cardNO = cardNO;
          this.customerID = customerID;

      }
      public Customer(){}

        public void commisson (double amount) {

                balance = balance - amount;
        }
        public void returnPR (double amonut){

                balance = balance + amonut;
        }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public String getCardNO() {
        return cardNO;
    }

    public void setCardNO(String cardNO) {
        this.cardNO = cardNO;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }
}



