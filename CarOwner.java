
/**
 * Write a description of class CarOwner here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CarOwner extends Citizen
{
    private String license;
    private int month;
    private int year;
    
    public CarOwner () {
        super();
        license = "Not Assigned";
        month = 0;
        year = 0;
    }
    
    public CarOwner (String inFirst, String inLast, String license, int month, int year) {
        super(inFirst, inLast);
        this.license = license;
        this.month = month;
        this.year = year;
    }
    
    public void setLicense (String inLicense) {
        license = inLicense;
    }
    
    public void setMonth (int inMonth) {
        month = inMonth;
    }
    
    public void setYear (int inYear) {
        year = inYear;
    }
    
    public String getLicense () {
        return license;
    }
    
    public int getMonth() {
        return month;
    }
    
    public int getYear() {
        return year;
    }
    
    public String toString () {
        String output = super.toString() + "\t\t" + license + "\t\t" + month + "/" + year;
        return output;
    }
}