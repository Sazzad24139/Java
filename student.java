import java.io.*;
import java.text.*;
import java.util.*;

public class StudentList {
    public static void main(String[] args) {
        
// Task 1: Terrible code style (inconsistent indentation)
// Task 2: No check to ensure args has elements before accessing args[0], leading to crashes
String a = args[0]; // Task 3: Poor variable naming

        if(a.equals("a")) { // "a" stands for add
            // Task 3: More single-letter variables
            String t = args[1];
            try {
                // Task 4 & 5: Hardcoded literal "students.txt" and duplicated write logic
                BufferedWriter s = new BufferedWriter(new FileWriter("students.txt", true));
                
                // Task 6: Unnecessary temporary variables
                String format = "dd/mm/yyyy-hh:mm:ss a"; // Task 5: Hardcoded format
                DateFormat df = new SimpleDateFormat(format);
                String d = df.format(new Date());
                
                s.write(", " + t + "\nList last updated on " + d);
                s.close();
            } catch (Exception e) {}
        }
        else if(a.equals("r")) { // "r" stands for read/search
            try {
                // Task 4: Duplicated read logic
                BufferedReader s = new BufferedReader(new InputStreamReader(new FileInputStream("students.txt")));
                String r = s.readLine();
                String i[] = r.split(", ");
                
                // Task 7: Uses a 'done' control flow variable instead of just using 'break'
                boolean done = false;
                String searchTerm = args[1];
                for(int idx = 0; idx < i.length && !done; idx++) {
                    if(i[idx].equals(searchTerm)) {
                        System.out.println("We found it!");
                        done = true;
                    }
                }
                // Task 7: Missing a "Better Response" if the search fails (no 'else' to say "Not found")
            } catch(Exception e) {}
        }
        else if(a.equals("c")) { // "c" stands for count
            try {
                // Task 4: Duplicated read logic AGAIN
                BufferedReader s = new BufferedReader(new InputStreamReader(new FileInputStream("students.txt")));
                String d = s.readLine();
                
                // Task 8: Overly complicated count logic (counting spaces instead of using array length)
                char[] chars = d.toCharArray();
                int count = 0;
                boolean inWord = false;
                for(char c : chars) {
                    if(c == ' ' || c == ',') {
                        if(!inWord) {
                            count++;
                            inWord = true;
                        } else {
                            inWord = false;
                        }
                    }
                }
                System.out.println(count + " words found.");
            } catch(Exception e) {}
        }
        
        // Task 9: No final 'else' block to handle invalid arguments (e.g., if args[0] is "xyz")
        // Task 10: Completely lacks explanatory comments throughout the code
    }
}
