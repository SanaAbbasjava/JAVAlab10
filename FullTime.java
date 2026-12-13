/**
 * The FullTime class represents an employee
 * who receives an annual salary
 *
 * @author Sana Abbas
 * @since 12/12/26
 * @version 21.0.6
 */
public class FullTime extends Employee
{
    private double salary;

    /**
     * No-argument constructor this will inherit information
     * from the employee and person class, but now we need this class
     * in order to add the salary information, we put it in "double" in order
     * to store decimal numbers so the salary can store amounts with cents
     * if needed. We have FullTime calls the employees and employee calls
     * person (defaulted constuctor) (which is person).
     *  
     */
    public FullTime()
    {
        super();
        salary = 0.0;
    }

    /**
     * then we have constuctors
     * with parameters creating a FullTime employee
     * with the following information needed:
     * 1. the employee's name
     * 2. the hireYear (year hired)
     * 3. the idNum -the employee's ID
     * 4. the employees salary
     * 
     * @param name the employees name
     * @param hireYear the year the employee was hired
     * @param idNum the employees identification number
     * @param salary the employee's annual salary
     * 
     */
    public FullTime(String name, int hireYear,
                    String idNum, double salary)
    {
        super(name, hireYear, idNum);
        this.salary = salary;
    }

    /**
     * now this returns the employees salary
     * that stored in the FullTime object
     * 
     * @return the employees salary
     */
    public double getSalary()
    {
        return salary;
    }

    /**
     * this sets the employees salary
     *
     * @param salary the employees new salary
     */
    public void setSalary(double salary)
    {
        this.salary = salary;
    }

    /**
     *method uses employees toString() adding
     *it to the salary information
     *inherited from the employee
     *as it returns the information
     * and using String.format
     * 
     * @return the employees information, like salary turning
     * it into a String
     * 
     */
    @Override
    public String toString()
    {
        String str = super.toString();

        str += "\nSalary: " + String.format("$%,.2f", salary);

        return str;
    }
}
