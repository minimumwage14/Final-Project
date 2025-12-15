
/**
 * creates Citizen Objects
 * Citizens have first and last names
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Citizen
{
    private String firstName;
    private String lastName;
    /**
     * No-arg constructor
     * sets first and last name to "No Name"
     */
    public Citizen() {
        firstName = "No Name";
        lastName = "No Name";
    }
    
    /**
     * Constructor
     * sets first and last name to provided strings
     * @param inFirst Citizen's first name
     * @param inLast Citizen's last name
     */
    public Citizen(String inFirst, String inLast) {
        firstName = inFirst;
        lastName = inLast;
    }
    
    /**
     * sets first name to provided string
     * @param inFirst Citizen's first name
     */
    public void setFirstName (String inFirst) {
        firstName = inFirst;
    }
    
     /**
     * sets last name to provided string
     * @param inLast Citizen's last name
     */
    public void setLastName (String inLast) {
        lastName = inLast;
    }
    
    /**
     * Getter for firstName
     * @return Citizen's first name
     */
    public String getFirstName () {
        return firstName;
    }
    
    /**
     * Getter for lastName
     * @return Citizen's last name
     */
    public String getLastName () {
        return lastName;
    }
    
    /**
     * @return citizen's first and last name
     */
    public String toString() {
        return firstName + " " + lastName;
    }
}