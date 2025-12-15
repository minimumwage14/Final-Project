import java.io.IOException;
import java.util.Arrays;
/**
 * Write a description of class RegistrationDemo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class RegistrationDemo
{
    public static void main (String[] args) throws IOException {
        RegistrationMethods dmv = new RegistrationMethods();
        dmv.setFileNames();
        int size = dmv.getArraySize();
        CarOwner[] ltState = new CarOwner[size];
        dmv.processTextToArray(ltState);
        dmv.printArrayToFile("List of Car Owners", ltState);
        CarOwner[] overdue = dmv.flagOverdueOwners(ltState);
        dmv.printArrayToFile("List of Owners with Expired Registration",overdue);
        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
        dmv.printArrayToFile("Owners with registration expiring in three months or less",almostDue);
        System.out.println("The output file can be found at: " + dmv.getOutputFileName());
    }
}