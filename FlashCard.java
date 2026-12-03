import java.io.*;
import java.util.*;
public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        // Create your map, you can assume it will always be <String, String>
        Map<String,String> cards = new HashMap<>();
        
        // Set up file reading   
        String fileName = "data/numbers.txt";
        FileReader fin = new FileReader(fileName);
        Scanner info = new Scanner(fin);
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
                info.nextLine();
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
      
} 
public static void option1(HashMap<String,String> cards, String fileName, String keyInfo, String valueInfo) throws FileNotFoundException
{
        Scanner scan = new Scanner(System.in);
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
                    scan.nextLine();
                    try
                    {
                        System.out.println("Do you want to add this key? Respond true/false ");
                        wantToAdd = scan.nextBoolean();
                        b = true;
                    }
                    catch(Exception e)
                    {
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
                            currKey = scan.next();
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
                scan.nextLine();
                try
                {
                    System.out.println("Do you want to try again? true/false ");
                    playAgain = scan.nextBoolean();
                    worked = true;
                }
                catch(Exception e)
                {
                    System.out.println("That was not true or false");
                }
            }
            
        }
    
         scan.close();
         PrintWriter writer = new PrintWriter(fileName);
         writer.println(keyInfo + "#" + valueInfo);
         //used safari to see implementation for traversing
         for(Map.Entry<String,String> entry : cards.entrySet())
         {
            writer.println(entry.getKey() + "#" + entry.getValue());
         }
         writer.close();
    }

    public static void option2(HashMap<String,String> cards, String keyInfo, String valueInfo)
    {
        System.out.println("Time to do a practice quiz! I will give you a key of " + keyInfo + " and you will type the value associated with it that is " + valueInfo);
        System.out.println("You will practice until you get 5 correct answers. Let's begin!");
        int count = 0;
        Scanner sc = new Scanner(System.in);
        ArrayList<String> keys = new ArrayList<>();
         for(Map.Entry<String,String> entry : cards.entrySet())
         {
            keys.add(entry.getKey());
         }
        while(count < 5)
        {
            try
            {
                System.out.println(cards.);
            }
        }
    }
}