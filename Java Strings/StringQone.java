// Count how many times lowercase vowels occurred in a String entered by the user.
import java.util.*;
public class StringQone {
    public static int StringQ(String str) {
        int count=0;
        for (int i = 0; i < str.length(); i++) {
            char c=str.charAt(i);
            switch (c){
                case 'a':
                    count++;
                    continue;

                case 'e':
                    count++;
                    continue;
                case 'i':
                    count++;
                    continue;
                case 'o':
                    count++;
                    continue;
                case 'u':
                    count++;
                    continue;
                
            }
        }
        return count;

        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(StringQ(str));
        
    }
    
}
