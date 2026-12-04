import java.io.*;
import java.util.*;
public class FlashCard
{
    public static void main(String[] args) throws IOException
    {
        // Create your map, you can assume it will always be <String, String>
        Map<String,String> cards = new HashMap<>();
        
        // Set up file reading   
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the name of a file you would like to practice");
        String fileName = scan.next();
        FileReader fin;
        Scanner info = null;
        boolean worked = false;
        while(!worked)
        {
            try
            {
                fin = new FileReader(fileName);
                info = new Scanner(fin);
                worked = true;
            }
            catch(FileNotFoundException e)
            {
                System.out.println("That was not a file that is found. Try again ");
            }        
        }
        
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("[#\\n\\r]");  
        
        // get information about the first key and value, 
        //which are the meanings of each <key, value> pair
        String keyInfo = info.next();
        String valueInfo = info.next();
        info.nextLine();

        
        String key;
        String value;

        boolean done = false;
        //replace false with the appropriate method call
        while (!done)   // Reads the key/value pairs from the file and puts them into the map   
        {
            if(info.hasNext())
            {
                 key = info.next();  
                value = info.next();
                cards.put(key,value);
            }
            else
            {
                done = true;
            }
        }
        info.close();
        int option = 0;
        while(option != 3)
        {
        option = 0;
        System.out.println("Welcome to the study room for " + keyInfo);
        System.out.println();
        System.out.println("Option 1: Practice terms Flashcard Style");
        System.out.println("Option 2: Get Quizzed");
        System.out.println("Option 3: Leave the study room");
        worked = false;
        while(!worked)
        {
            try
            {
                System.out.println("Choose an option ");
                option = scan.nextInt();
                scan.nextLine();
                worked = true;
            }
            catch(Exception e)
            {
                scan.nextLine();
                System.out.println("That was not a number");
                worked = false;
            }
            if(option == 0 || option > 3)
            {
                worked = false;
                System.out.println("That number is not an option");
            }
        }

        if(option == 1)
        {
            option1(cards,fileName,keyInfo,valueInfo,scan);
        }
        else if(option ==2)
        {
            option2(cards,keyInfo,valueInfo,scan);
        }
        else
        {
            System.out.println("Goodbye!");
        }
        }
        
      
} 
public static void option1(Map<String,String> cards, String fileName, String keyInfo, String valueInfo, Scanner scan) throws FileNotFoundException
{
        
        boolean playAgain = true;
        String current = "";
        while(playAgain)
        {
            boolean worked = false;
            while(!worked)
            {
                 try
                {
                    System.out.println("Enter a String ");
                    current = scan.next();
                    worked = true;
                }
                catch (Exception E)
                {
                    System.out.println("That was not a string");
                }
            }
           
            if(current == null || !cards.containsKey(current))
            {
                System.out.println("No information available");
                boolean b = false;
                boolean wantToAdd = false;
                String currKey = "";
                while(!b)
                {
                    try
                    {
                        System.out.println("Do you want to add this key? Respond true/false ");
                        wantToAdd = scan.nextBoolean();
                        scan.nextLine();
                        b = true;
                    }
                    catch(Exception e)
                    {
                        scan.nextLine();
                        System.out.println("That was not true/false. Try again. ");
                    }
                }
                b = false;
                if(wantToAdd)
                {
                    while(!b)
                    {
                        try
                        {
                            System.out.println("Enter the value associated with the key " + current);
                            currKey = scan.nextLine();
                            b = true;
                        }
                        catch(Exception e)
                        {
                            System.out.println("That was not a valid input ");
                        }
                    }
                    cards.put(current, currKey);

                }       
            }
            else
            {
                System.out.println(cards.get(current));
            }

            worked = false;
            while(!worked)
            {
                try
                {
                    System.out.println("Do you want to try again? true/false ");
                    playAgain = scan.nextBoolean();
                    scan.nextLine();
                    worked = true;
                }
                catch(Exception e)
                {
                    scan.nextLine();
                    System.out.println("That was not true or false");
                }
            }
            
        }
    
         PrintWriter writer = new PrintWriter(fileName);
         writer.println(keyInfo + "#" + valueInfo);
         //used safari to see implementation for traversing
         for(Map.Entry<String,String> entry : cards.entrySet())
         {
            writer.println(entry.getKey() + "#" + entry.getValue());
         }
         writer.close();
    }

    public static void option2(Map<String,String> cards, String keyInfo, String valueInfo, Scanner sc)
    {
        int attempts = 0;
        System.out.println("Time to do a practice quiz! I will give you a key of " + keyInfo + " and you will type the value associated with it that is " + valueInfo);
        System.out.println("You will practice until you get 5 correct answers. Let's begin!");
        int count = 0;
        ArrayList<String> keys = new ArrayList<>();
         for(Map.Entry<String,String> entry : cards.entrySet())
         {
            keys.add(entry.getKey());
         }
        while(count < 5)
        {
            String currentValue = "";
            String currentKey = "";
            int random = (int)(Math.random() * keys.size());
            try
            {
                currentKey = keys.get(random);
                System.out.println(currentKey);
                System.out.println("Enter associated value: ");
                currentValue = sc.nextLine();
                currentValue = currentValue.trim();
            }
            catch(Exception e)
            {
                System.out.println("That was not a proper input");
            }
            if(currentValue != null && currentValue.equalsIgnoreCase(cards.get(currentKey)))
            {
                System.out.println("Correct!");
                count++;
            }
            else
            {
                System.out.println("Incorrect");
            }
            attempts++;
        }
        System.out.println("Congrats! Your practice quiz is done. It took you " + attempts + " attempts to get 5 correct.");
    }
}