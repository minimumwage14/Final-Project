
/**
 * Extension of Citizen
 * adds license, month, and year fields
 *
 * @author Jacob Antonio
 * @version 1.0
 * @since 12/14/2025
 */
public class CarOwner extends Citizen {
    private String license;
    private int month;
    private int year;
    /**
     * no arg constructor for CarOwner
     */
    public CarOwner () {
        super();
        license = "Not Assigned";
        month = 0;
        year = 0;
    }
    
    /**
     * constructor for CarOwner
     * @param inFirst CarOwner's first name
     * @param inLast CarOwner's last name
     * @param license CarOwner's license id
     * @param month CarOwner's registration month
     * @param year CarOwner's registration year
     */
    public CarOwner (String inFirst, String inLast, String license, int month, int year) {
        super(inFirst, inLast);
        this.license = license;
        this.month = month;
        this.year = year;
    }
    /**
     * sets license to inLicense
     * @param inLicense CarOwner's license id
     */
    public void setLicense (String inLicense) {
        license = inLicense;
    }
    
    /**
     * sets month to inMonth
     * @param inMonth month of CarOwner's registration
     */
    public void setMonth (int inMonth) {
        month = inMonth;
    }
    
    /**
     * sets year to inYear
     * @param inYear year of CarOwner's registration
     */
    public void setYear (int inYear) {
        year = inYear;
    }
    
    /**
     * getter for license
     */
    public String getLicense () {
        return license;
    }
    
    /**
     * getter for month
     */
    public int getMonth() {
        return month;
    }
    
    /**
     * getter for year
     */
    public int getYear() {
        return year;
    }
    
    /**
     * outputs details about CarOwner to a string
     */
    public String toString () {
        String output = super.toString() + "\t\t" + license + "\t\t" + month + "/" + year;
        return output;
    }
}