public class Lesson6 {
    public static void main(String[] args) {
        Account myAccount = new Account();
        myAccount.deposit(100);
        System.out.println("Balance: " + myAccount.getBalance());
        myAccount.deposit(200);
        System.out.println("Balance: " + myAccount.getBalance());
    }
}
class Account{
    private double balance;
    public double getBalance(){
        return this.balance;
    }
    public void deposit(double amount){
        this.balance = this.balance + amount;
    }
}
// คลาส CarV2 ที่ใช้ Encapsulation
class CarV2 {
    private String make;
    private String model;
    private int year;

    public CarV2(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public String getMake() {
        return this.make;
    }

    public void setMake(String make) {
        this.make = make;
    }
}
