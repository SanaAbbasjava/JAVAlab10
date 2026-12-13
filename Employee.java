/**
 * The Employee class adds more to the Person class and stores
 * employee identification and hiring information
 *
 * @author Sana Abbas
 * @since 12/12/26
 * @version 21.0.6
 */
public class Employee extends Person
{
    //variables
    private int hireYear;
    private String idNum;

    /**
     * No-argument constructor used to create
     * employee object with values as super() calls
     * the constuctor of the parent class which is "Person"
     * as we need to initialize first 
     * before doing the subclass portion
     * setting the hire year to 0 and ID to Onboarding
     * 
     */
    public Employee()
    {
        super();
        hireYear = 0;
        idNum = "Onboarding";
    }

    /**
     * Constructor with 3 parameters
     * this is an Employee with 
     * the given information when object is created
     *
     * super(name): sends name to person constructor
     * as it name the employee's name
     * this.hireYear: hireYear is storing hiring year
     * as it is the year the employee was hired
     * this.idNum: idNum stores the employees ID 
     * (the employee's identification number)
     * 
     * @param name the employees name
     * @param hireYear the year the employee was hired
     * @param idNum the employee's identification number
     * 
     */
    public Employee(String name, int hireYear, String idNum)
    {
        super(name);
        this.hireYear = hireYear;
        this.idNum = idNum;
    }

    /**
     * this returns the employees hire year
     * 
     * @return the employees hiring year
     */
    public int getHireYear()
    {
        return hireYear;
    }

    /**
     * this sets/updates the hire year
     * parameter hireYear -> new hire year
     * 
     * @param hireYear the new hiring year
     */
    public void setHireYear(int hireYear)
    {
        this.hireYear = hireYear;
    }

    /**
     * returning the employees ID number
     * 
     * @return the employees ID number
     */
    public String getIdNum()
    {
        return idNum;
    }

    /**
     * this parameter changes the ID number
     *
     * @param idNum the new employee ID number
     */
    public void setIdNum(String idNum)
    {
        this.idNum = idNum;
    }

    /**
     * Calculates the amount of 
     * years the employee worked
     * 
     * @return the number of years the employee worked
     */
    public int getServiceYears()
    {
        return CURRENT_YEAR - hireYear;
    }

    /**
     * Compares employees using their ID numbers.
     * ID in fictional database
     * "boolean isEqual = false;" method assumes obj are not equal
     * "if (o != null && getClass() == o.getClass())" this checks
     * the following conditions: 
     * 1. "o != null" : obj compared if exists&
     * 2. "getClass() == o.getClass()" : both class have the same class 
     * as "&&" must be true.
     * 3. "Employee copy = (Employee)o;": this is a cast, it tells us the
     * specific information of the Employee.
     * 4. "if (idNum.equalsIgnoreCase(copy.idNum))" : compares 2 id numbers,
     * treats upper/lower case equal. 
     * 5. "return isEqual;" method returns a boolean
     * 
     * @param o the object being compared with this Employee
     * @return true if both objects are Employees with matching
     * ID numbers, if not then it is false 
     * 
     */
    @Override
    public boolean equals(Object o)
    {
        boolean isEqual = false;

        if (o != null && getClass() == o.getClass())
        {
            Employee copy = (Employee)o;

            if (idNum != null && copy.idNum != null
                && idNum.equalsIgnoreCase(copy.idNum))
            {
                isEqual = true;
            }
        }

        return isEqual;
    }

    /**
     * this returns the employees information
     * it has the persons class toString(), it also 
     * adds the employees ID, the hiring year, and the
     * years the employee worked as this method returns this 
     * completed String in this format 
     * 
     * @return the employees information as a String
     *
     */
    @Override
    public String toString()
    {
        String str = super.toString();

        str += "\nID Number: " + idNum;
        str += "\nYear Hired: " + hireYear;
        str += ", Years Of Service: " + getServiceYears();

        return str;
    }
}
