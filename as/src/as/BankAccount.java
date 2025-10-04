package as;

//Multi-threaded Bank Transaction System
class BankAccount {
 private int balance;

 public BankAccount(int initialBalance) {
     this.balance = initialBalance;
 }

 // synchronized deposit method
 public synchronized void deposit(int amount, String threadName) {
     balance += amount;
     System.out.println(threadName + " deposited: " + amount + " | Balance: " + balance);
 }

 // synchronized withdraw method
 public synchronized void withdraw(int amount, String threadName) {
     if (balance >= amount) {
         balance -= amount;
         System.out.println(threadName + " withdrew: " + amount + " | Balance: " + balance);
     } else {
         System.out.println(threadName + " tried to withdraw: " + amount + " | Insufficient Balance!");
     }
 }

 public int getBalance() {
     return balance;
 }
}

//Transaction thread
class Transaction extends Thread {
 private BankAccount account;
 private boolean isDeposit;
 private int amount;

 public Transaction(BankAccount account, boolean isDeposit, int amount, String name) {
     super(name);
     this.account = account;
     this.isDeposit = isDeposit;
     this.amount = amount;
 }

 public void run() {
     if (isDeposit) {
         account.deposit(amount, getName());
     } else {
         account.withdraw(amount, getName());
     }
 }


//Main class

 public static void main(String[] args) {
     BankAccount account = new BankAccount(1000); // Initial Balance

     // Creating multiple transaction threads
     Transaction t1 = new Transaction(account, true, 500, "Thread-1");
     Transaction t2 = new Transaction(account, false, 200, "Thread-2");
     Transaction t3 = new Transaction(account, false, 800, "Thread-3");
     Transaction t4 = new Transaction(account, true, 300, "Thread-4");

     // Start transactions
     t1.start();
     t2.start();
     t3.start();
     t4.start();

     // Wait for all threads to complete
     try {
         t1.join();
         t2.join();
         t3.join();
         t4.join();
     } catch (InterruptedException e) {
         e.printStackTrace();
     }

     System.out.println("Final Balance: " + account.getBalance());
 }
}
