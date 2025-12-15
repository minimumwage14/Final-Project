import java.io.IOException;
import java.util.Arrays;
/**
 * Prompts user to provide file input and output locations
 * prints list of car owners, which car owners have expired registration and which will soon expire
 *
 * @author Jacob Antonio
 * @version 1.0
 * @since 12/14/2025
 */
public class RegistrationDemo
{
    /**
     * lists all car owners
     * lists owners with expired registration
     * lists owners with almost expired registration
     */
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