import java.util.*;
import java.io.*;
/**
 * Write a description of class RegistrationMethods here.
 *
 * @author (your name)
 * @version (a version number or a date)
 * @since
 */
public class RegistrationMethods
{
    private String inputFileName;
    private String outputFileName;
    final static int REG_MONTH = 4;
    final static int REG_YEAR = 2025;

    /**
     * Prompts the user to provide the location of the csv file to be
     * processed (registration.csv).
     */
    public void setFileNames() {
        Scanner keyboard = new Scanner(System.in);
        File file;

        System.out.print("Enter the location of the csv file to be processed: ");
        inputFileName = keyboard.nextLine();
        file = new File(inputFileName);

        while(!file.exists()) {
            System.out.print("File not found. Input file location: ");
            inputFileName = keyboard.nextLine();
            file = new File(inputFileName);
        }
        System.out.print("Enter the location for the output file: ");
        outputFileName = keyboard.nextLine();
    }

    /**
     * This method returns an integer based on the number of lines in
     * the input file that has data. 
     */
    public int getArraySize () throws FileNotFoundException {
        int counter = 0;
        File file = new File(inputFileName);
        String line;
        Scanner input = new Scanner(file);
        line = input.nextLine();
        while(input.hasNextLine()) {
            counter++;
            line = input.nextLine();
        }
        input.close();
        return counter;
    }

    /**
     * Adds new CarOwner objects to the CarOwner inArray passed in. 
     * For each line of the registration.csv file, a
     * CarOwner object is added to inArray. 
     * @param inArray the Array CarOwners will be added to
     */
    public void processTextToArray (CarOwner[ ] inArray) throws IOException {
        int index = 0;
        File file = new File(inputFileName);
        Scanner input = new Scanner(file);
        String line = input.nextLine();
        while(input.hasNextLine()) {
            line = input.nextLine();
            String[] tokens = line.split(",");
            String last = tokens[0];
            String first = tokens[1];
            String license = tokens [2];
            int month = Integer.parseInt(tokens[3]);
            int year = Integer.parseInt(tokens[4]);
            inArray[index] = new CarOwner(first, last, license, month, year);
            index++;
        }
        input.close();
    }

    /**
     * Prints inMsg and inArray to a file.
     * Message Header is the inMsg passed in. 
     */
    public void printArrayToFile (String inMsg, CarOwner[] inArray) throws IOException {
        FileWriter file = new FileWriter(outputFileName);
        PrintWriter output = new PrintWriter(file);
        output.println(inMsg);
        for(CarOwner owner:inArray) {
            output.println(owner);
        }
        output.println();
        output.close();
    }
    
    /**
     * generates and returns an array for
     * vehicles whose registration have expired. This is defined as registrations that
     * are over 12 months old based on current REG_MONTH and REG_YEAR
     */
    public CarOwner[] flagOverdueOwners (CarOwner[] inArray) {
        int time = REG_YEAR * 12 + REG_MONTH;
        int counter = 0;
        int index = 0;
        for(int i=0; i<inArray.length; i++) {
            if(time - inArray[i].getYear() * 12 - inArray[i].getMonth() >12) {
                 counter ++;
            }
        }
        CarOwner[] temp = new CarOwner[counter];
        for(int i=0; i<inArray.length; i++) {
            if(time - inArray[i].getYear() * 12 - inArray[i].getMonth() >12) {
                 temp[index] = inArray[i];
                 index++;
            }
        }
        return temp;
    }
    
    /**
     *  Method that generates and returns
     * an array for vehicles whose registration will expire in three months or less
     * (months 10-12). The state of Looney Tunes sends a reminder three months out
     * to the car owner
     */
    public CarOwner[] flagAlmostDueOwners (CarOwner[] inArray) {
        int time = REG_YEAR * 12 + REG_MONTH;
        int counter = 0;
        int index = 0;
        for(int i=0; i<inArray.length; i++) {
            if(time - inArray[i].getYear() * 12 - inArray[i].getMonth() >= 10 && 
               time - inArray[i].getYear() * 12 - inArray[i].getMonth() <= 12) {
                 counter ++;
            }
        }
        CarOwner[] temp = new CarOwner[counter];
        for(int i=0; i<inArray.length; i++) {
            if(time - inArray[i].getYear() * 12 - inArray[i].getMonth() >= 10 && 
               time - inArray[i].getYear() * 12 - inArray[i].getMonth() <= 12) {
                 temp[index] = inArray[i];
                 index++;
            }
        }
        return temp;
    }
    
    /**
     * Getter that returns the path of the output file
     */
    public String getOutputFileName() {
        return outputFileName;
    }
}