/**
 * The Person class stores a persons and current year
 *
 * @author Sana Abbas
 * @since 12/12/26
 * @version 21.0.6
 */
public class Person
{
    //Variables
    
    private String name;
    
    /**
    *Our constant, needing it to calculate the number of years of work
    *at the year 2026
    **/

    public static final int CURRENT_YEAR = 2026;

    /**
     * No-argument constructor  
     * the default one used to create person 
     * without giving it a name
     * now we are seting the name to "No name yet"
     * 
     */
    public Person()
    {
        name = "No name yet";
    }

    /**
     * Constructor w/parameter
     * providing the name for the person
     * 
     * @param name the persons name
     *
     */
    public Person(String name)
    {
        this.name = name;
    }

    /**
     * this instance variable
     * used for the person's name
     * "name" is being passed into the constuctor
     * stored in the objects name variable
     * 
     * @param name the new name for the person
     */
    public void setName(String name)
    {
        this.name = name;
    }

    /**
     * this method returns the persons name thats stored
     * currently in the persons object as the getter below allows to
     * store the name inside the persons object
     *
     * @return the person's name
     */
    public String getName()
    {
        return name;
    }

    /**
     *the person's name in the given format to read
     *using @Override to replace the method 
     *to the given lab format version
     *
     * @return the person name with the "Name: " label
     */
    @Override
    public String toString()
    {
        return "Name: " + name;
    }
}
