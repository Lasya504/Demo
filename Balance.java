/********
 Lab-7 >> Inlab-1 >> 
 */
package mybank;
//Create a simple package
public class Balance{
    public String name;
    public double bal;
    public Balance(String n, double b)
    {
        name = n;
        bal = b;
    }
    public void show()
    {
        if(bal<0)
        {
            System.out.print("Insufficient Balance!!");
        }
        System.out.println(name+ ": Rs. " +bal);
    }
}