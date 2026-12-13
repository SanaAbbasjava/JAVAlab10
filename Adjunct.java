/**
 * The Adjunct class represents an employee
 * who is paid according to hours they had worked
 *
 * @author Sana Abbas
 * @since 12/12/26
 * @version 21.0.6
 */
public class Adjunct extends Employee
{
    private double hours;
    private double hrRate;

    /**
     * a no-argument default constructor
     * initializes both variables to zeros
     * super() calls employees constructor
     * this adjunt class is an
     * extension of the employee as it 
     * repesents the salary from the hours worked
     * multiplied by the hourly rate 
     * as we need hours as a variables to store
     * the number of the hours of pay 
     * the employee has as hrRate stores
     * the amount paid per hr
     * 
     */
    public Adjunct()
    {
        super();
        hours = 0.0;
        hrRate = 0.0;
    }

    /**
     *constructor with parameters
     *accepting the 5 things needed:
     *name, hireYear, idNum, <- first 3 values passed to employee through super()
     *hours (hrs worked),
     *hrRate (pay per hr) <- last 2 are stored in adjunt
     * overall it constructs an Adjunct employee
     * 
     * @param name the employees name
     * @param hireYear the year the employee was hired
     * @param idNum the employees identification number
     * @param hours the number of hours worked
     * @param hrRate the employees hourly pay rate
     * 
     */
    public Adjunct(String name, int hireYear, String idNum,
                   double hours, double hrRate)
    {
        super(name, hireYear, idNum);
        this.hours = hours;
        this.hrRate = hrRate;
    }

    /**
     * this will be returning the employee's hours
     * this returns number of hours stored in the object
     * 
     * @return the number of hours worked
     * 
     */
    public double getHours()
    {
        return hours;
    }

    /**
     * this sets the number of hours
     * 
     * @param hours the new number of hours worked
     * 
     */
    public void setHours(double hours)
    {
        this.hours = hours;
    }

    /**
     * 
     * this returns the employees hourly rate
     *
     * @return the employees hourly pay rate
     *
     */
    public double getHrRate()
    {
        return hrRate;
    }

    /**
     * 
     * this changes the employees hourly rate
     *
     * @param hrRate the new hourly pay rate
     */
    public void setHrRate(double hrRate)
    {
        this.hrRate = hrRate;
    }

    /**
     * Calculates the employee's salary very important
     * 
     * @return the employees salary calculated
     * in hours and hourly rate
     */
    public double getSalary()
    {
        return hours * hrRate;
    }

    /**
     * Returns adjunct employee information.
     * this combines inherit employee information with adjunt information
     * and it adds the hours worked, hourly rate, and the calculated salary
     * we use getSalary so we dont have to repeat the calculation as
     * its already been done in one method
     * 
     * @return the employee's information, hours,
     * hourly rate, and salary, as a String
     * 
     */
    @Override
    public String toString()
    {
        String str = super.toString();

        str += "\nHours: " + hours;
        str += ", Hourly Rate: " + String.format("$%,.2f", hrRate);
        str += ", Salary: " + String.format("$%,.2f", getSalary());

        return str;
    }
}
