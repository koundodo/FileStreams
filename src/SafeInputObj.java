
import java.util.Scanner;

public class SafeInputObj
{
    private Scanner pipe;
    public SafeInputObj() {
        pipe = new Scanner(System.in);
    }

    public SafeInputObj(Scanner scanner) {
        pipe = scanner;
    }
    /**
     * Prompts the user for a non-empty string.
     * @param prompt The message displayed to the user
     * @return A non-empty string entered by the user
     */
   public String getNonZeroLenString(String prompt)
   {
       String retString;
       do
       {
           System.out.print("\n" + prompt + ": ");
           retString = pipe.nextLine();
       }while(retString.length() == 0);
       
       return retString;
       
   }
    /**
     * Prompts the user for an integer in a specified range of numbers.
     * @param prompt The message displayed to the user
     * @param low The lowest acceptable value
     * @param high The highest acceptable value
     * @return integer entered by the user that is in the range
     */
    public int getRangedInt(String prompt, int low, int high)
    {
       int retVal = 0;
       String trash = "";
       boolean done = false;
       
       do
       {
           System.out.print("\n" + prompt + "[" + low + "-" + high + "]: ");
           if(pipe.hasNextInt())
           {
               retVal = pipe.nextInt();
               pipe.nextLine();
               if(retVal >= low && retVal <= high)
               {
                  done = true;
               }
               else
               {
                   System.out.println("\nNumber is out of range [" + low + "-" + high + "]: " + retVal);
               }
           }
           else
           {
               trash = pipe.nextLine();
               System.out.println("You must enter an int: " + trash);
           }
       }while(!done);
       
       return retVal;
    }

    /**
     * Prompts the user for an integer.
     * @param prompt The message displayed to the user
     * @return A integer entered by the user
     */
    public int getInt(String prompt)
    {
       int retVal = 0;
       String trash = "";
       boolean done = false;
       
       do
       {
           System.out.print("\n" + prompt + ": ");
           if(pipe.hasNextInt())
           {
               retVal = pipe.nextInt();
               pipe.nextLine();
               done = true;               
           }
           else
           {
               trash = pipe.nextLine();
               System.out.println("You must enter an int: " + trash);
           }
       }while(!done);
       
       return retVal;
    }

    /**
     * Prompts the user for a decimal/double in a specified range of numbers.
     * @param prompt The message displayed to the user
     * @param low The lowest acceptable value
     * @param high The highest acceptable value
     * @return A decimal/double entered by the user that is in the range
     */

    public double getRangedDouble(String prompt, double low, double high)
    {
       double retVal = 0;
       String trash = "";
       boolean done = false;
       
       do
       {
           System.out.print("\n" + prompt + "[" + low + "-" + high + "]: ");
           if(pipe.hasNextDouble())
           {
               retVal = pipe.nextDouble();
               pipe.nextLine();
               if(retVal >= low && retVal <= high)
               {
                  done = true;
               }
               else
               {
                   System.out.println("\nNumber is out of range [" + low + "-" + high + "]: " + retVal);
               }
           }
           else
           {
               trash = pipe.nextLine();
               System.out.println("You must enter a double: " + trash);
           }
       }while(!done);
       
       return retVal;
    }

    /**
     * Prompts the user for a decimal/double.
     * @param prompt The message displayed to the user
     * @return A double entered by the user
     */
    public double getDouble(String prompt)
    {
       double retVal = 0;
       String trash = "";
       boolean done = false;
       
       do
       {
           System.out.print("\n" + prompt + ": ");
           if(pipe.hasNextDouble())
           {
               retVal = pipe.nextDouble();
               pipe.nextLine();
               done = true;
           }
           else
           {
               trash = pipe.nextLine();
               System.out.println("You must enter a double: " + trash);
           }
       }while(!done);
       
       return retVal;
    }
    /**
     * Prompts the user asking if they are done.
     * @param prompt The message displayed to the user
     * @return A yes or no in the form of an initial (y/n) regardless of case, entered by the user
     */

    public boolean getYNConfirm(String prompt)
    {
        boolean retVal = true;
        String response = "";
        boolean gotAVal = false;
        
        do
        {
            System.out.print("\n" + prompt + " [Y/N] ");
            response = pipe.nextLine();
            if(response.equalsIgnoreCase("Y"))
            {
                gotAVal = true;
                retVal = true;
            }
            else if(response.equalsIgnoreCase("N"))
            {
                gotAVal = true;
                retVal = false;
            }
            else
            {
                System.out.println("You must answer [Y/N]! " + response );
            }
            
        }while(!gotAVal);
        
        return retVal;
    }

    /**
     * Prompts the user for a string that must match a specific pattern.
     * @param prompt The message displayed to the user
     * @param regExPattern The regular expression pattern the input must match
     * @return A string entered by the user that matches the required pattern
     */
    public String getRegExString(String prompt, String regExPattern)
    {
        String response = "";
        boolean gotAVal = false;
        
        do
        {
            System.out.print("\n" + prompt + ": ");
            response = pipe.nextLine();
            if(response.matches(regExPattern))
            {
                gotAVal = true;                
            }
            else
            {
                System.out.println("\n" + response + " must match the pattern " + regExPattern);
                System.out.println("Try again!");
            } 
            
        }while(!gotAVal);
        
        return response;
    }
}
