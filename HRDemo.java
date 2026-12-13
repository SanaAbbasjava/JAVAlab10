/**
 * The HRDemo class shows the
 * main method as it tests the Person, Employee,
 * FullTime, and Adjunct classes as it shows
 * inheritance, polymorphism and information of the employee.
 * @author Sana Abbas
 * @since 12/12/26
 * @version 21.0.6
 */
public class HRDemo
{
    /**
     * we created FullTime object callled fred as this 
     * has the name, the hiring year, the employee ID, 
     * and the salary.
     * @param args command-line arguments
     */
    public static void main(String[] args)
    {
        /**
         *1. Create a FullTime employee named fred
         *this employee has all the four things he needs
         *such as his name, hiring yr, id, salary
         */

        FullTime fred = new FullTime(
                "Flinstone, Fred", 2013, "BR-1", 75000.1234);

        /**
         * 2. Create an Adjunct  object thats stores
         *the employee informations regarding his
         *hrs and his hourly rates his name is barney
         */

        Adjunct barney = new Adjunct(
                "Rubble, Barney", 2014, "BR-2", 320, 60.55);

        /**
         * Wilma:
         * 3. now we are creating a default FullTime
         *employee named wilma as the default constructor 
         *initializes their information updating after it has 
         *been created including its salary belows are 
         *the four setters thats lists wilmas information
         */
        FullTime wilma = new FullTime();

        // 4. wilmas name
        wilma.setName("Flintstone, Wilma");

        // 5. Wilmas ID number
        wilma.setIdNum("BR-3");

        // 6. Wilmas year hired
        wilma.setHireYear(2016);

        // 7. Wilmas salary
        wilma.setSalary(78123.2468);

        //Betty
        //8. Create an Employee named betty 
        //but shes is a regular employee object
        //not FullTime or Adjunct

        Employee betty = new Employee(
                "Rubble, Betty", 2020, "BR-4");

        /**
         * 9. Now we make a FullTime employee object named wilma2
         * wilma2 is same as wilma in id number, hire yr, salary but just 
         * different names
         */
        FullTime wilma2 = new FullTime(
                "Slate, Wilma", 2016, "BR-3", 78123.2468);

        /**
         * 10. creating a Person array called staff
         * it is the highest superclass
         * an example of polymorphism 
         * putting all 5 objects into one array
         */
        Person[] staff = {fred, barney, wilma, betty, wilma2};

        /**
         * 11. Now we print all employees in staff.
         * "staff.length" returns the number of objects 
         * that is stored in the array
         * the loop runs 5 times as there are 5 objects
         * as we use below a process of dynamic binding
         * as we print staff[i] as java uses objects toString() method
         */


        for (int i = 0; i < staff.length; i++)
        {
            System.out.println("Employee " + (i + 1));
            System.out.println(staff[i]);
            System.out.println();
        }

        /**
         * 
         * 12.relate wilma and wilma2 using equals() method 
         * as this compares their ID numbers in order to determine
         * if they are equal if they match
         *
         */

        System.out.println("wilma and wilma2 are the same person: "
            + wilma.equals(wilma2));

        // 13. updating Wilmas name after making sure they are equal
        wilma.setName("Slate, Wilma");

        // 14. creates and initialize 2nd array named staff2 containing 4 objects
        Person[] staff2 = {fred, barney, wilma, betty};

        // 15. this prints all the employees as has the four objects within staff2
        System.out.println();
        

        for (int i = 0; i < staff2.length; i++)
        {
            System.out.println("Employee " + (i + 1));
            System.out.println(staff2[i]);
            System.out.println();
        }
    }
}
