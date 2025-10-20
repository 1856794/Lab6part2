
/**
 * Write a description of class BankAccount here.
 *
 * @author Robert Padilla
 * @version v1.0
 * @since 10/19/2025
 */
public class BankAccount
{
    // instance variables 
    private double balance;
    private double deposit;
    private double withdraw;
    private double interest;
    private double monthlyIntRate;

    /**
     * Constructor for objects of class BankAccount with no params
     * sets other fields to 0 and interest rate to .044/12
     */
    public BankAccount()
    {
        // initialise instance variables
        monthlyIntRate = .044/12;
    }
    
    /**
     * Constructor for objects with a balance value and interst rate value
     * 
     * @param inBalance int - is the starting balance in the account
     * @param intRate int - interest yearly interest rate as a percent
     */
    public BankAccount(int inBalance, double intRate){
        monthlyIntRate = (intRate/100)/12;
        balance = inBalance;
    }
    
    /**
     * Constructor that does the same as previous one, except with doubles
     * for inputs
     * 
     * @param inBalance double - is the starting balance
     * @param inRate double - is the starting yearly interest rate
     */
    public BankAccount(double inBalance, double intRate){
        monthlyIntRate = (intRate/100)/12;
        balance = inBalance;
    }

    /**
     * Gets a deposit value and adds that value to the balance
     *
     * @param add double - the amount to be added to balance
     */
    public void makeDeposit(double add)
    {
        // put your code here
        deposit += add;
        balance += add;
    }
    
    /**
     * Also gets a deposit value and adds that value to the balance,
     * but as an int
     *
     * @param add int - amount to be added to balance
     */
    public void makeDeposit(int add)
    {
        // put your code here
        deposit += add;
        balance += add;
    }
    
    /**
     * Make withdrawal, subtracts from balance and assigns amount
     * withdrawn to withdraw as a double
     *
     * @param sub double - amount to withdrawn from the balance
     */
    public void makeWithdraw(double sub)
    {
        // put your code here
        withdraw += sub;
        balance -= sub;
    }
    
    /**
     * Make a withdrawal from your balance, gets withdrawal value
     * and subtracts that from the balance as an int
     *
     * @param sub int - amount to be withdrawn as an int
     */
    public void makeWidthdraw(int sub)
    {
        // put your code here
        withdraw += sub;
        balance -= sub;
    }
    
    /**
     * Calculates the amount of interest to be added to a balance.
     * only works if the balance is greater than 0
     *
     */
    public void calcInterest()
    {
        // put your code here
        if(balance > 0){
            balance += (monthlyIntRate*balance);
            interest += (monthlyIntRate*balance);
        }
        
    }
    
    /**
     * Returns the balance variable
     *
     * @return double - returns the balance variable
     */
    public double getBalance()
    {
        // put your code here
        return balance;        
    }
    
    /**
     * Returns the deposit variable
     *
     * @return double - returns the deposit variable
     */
    public double getDeposit()
    {
        // put your code here
        return deposit;
    }
    
    /**
     * returns the withdraw variable
     *
     * @return double - withdraw variable
     */
    public double getWithdraw()
    {
        // put your code here
        return withdraw;
    }
    
    /**
     * returns the interest variable
     *
     * @return double - interest variable
     */
    public double getInterest()
    {
        // put your code here
        return interest;
    }
}