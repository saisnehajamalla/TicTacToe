import java.util.PriorityQueue;
import java.util.Scanner;
import java.util.StringTokenizer;
import java.util.TreeSet;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.Collections;

public class Lab13Act1{
    public static void main(String[] args){
        String countries = "India;Australia,Indonesia;Brazil,Austria,"  +   "Bangladesh,Ireland,Belgium,Italy;Argentina,” + ”Canada;Denmark;China;Iraq;Bhutan;Chile;Cuba;Djibouti;”+
                           “Ivory Coast;Dominica,Colombia,Botswana,Afghanistan;Israel;”+ "Dominican Republic;Cameroon,Belarus;Andorra,Iceland;Ecuador”;
                
        TreeSet<String> countrySet = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        
        StringTokenizer st = new StringTokenizer(countries, ",");
        while(st.hasMoreTokens()){
            String Country = st.nextToken().trim();
            
            countrySet.add(country);
            
        }
        
         PriorityQueue<String> pqAscending = new PriorityQueue (String.CASE_INSENSITIVE_ORDER);
         pqAscending.addAll(countrySet);
         
         Scanner sc = new Scanner(System.in);
         int choice = sc.nextInt();
         sc.close();
         
         if(choice==1) {
             
             ArrayList<String> sortedList = new ArrayList<>(countrySet);
             
             System.out.println(String.join(", " sortedList));
             
            } else if (choice == 2){
                
                ArrayList<String> bList = new ArrayList<>();
                for(String c : countrySet) {
                    if(c.toUpperCase().startsWith("B")) {
                        bList.add(c);
                    }
                }
                
                bList.sort(a, b) -> b.compareToIgnoreCase(a));
                
                System.out.println(String.join(", " bList));

            }else if (choice == 3) {
               ArrayList<String> cList = new ArrayList<>();
               for(String c : countrySet){
                   if(c.toUpperCase().startsWith("C")) {
                      cList.add(c);
                   }
               }
               
               
               Collections.sort(cList, String.CASE_INSENSITIVE_ORDER);
               
               System.out.println(String.join(", " CList));

  
            } else {
                
                System.out.println("Invalid input!");
            }
             
          
         
    } 
}






















// public class STDemo 
// { 
//  String countries = "India;Australia,Indonesia;Brazil,Austria,"+   "Bangladesh,Ireland,Belgium,Italy;Argentina,” + ”Canada;Denmark;China;Iraq;Bhutan;Chile;Cuba;Djibouti;”+
// “Ivory Coast;Dominica,Colombia,Botswana,Afghanistan;Israel;”+ "Dominican Republic;Cameroon,Belarus;Andorra,Iceland;Ecuador”;
// }
