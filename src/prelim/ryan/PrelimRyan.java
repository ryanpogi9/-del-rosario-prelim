

package prelim.ryan;

import java.util.Scanner;



public class PrelimRyan {
     
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        float ppr, wp, total = 0;
        
        System.out.print("Enter price per kilogram of rice: ");
        ppr = sc.nextFloat();
        
        
        System.out.print("Enter weight purchased (kg): ");
        wp = sc.nextFloat();
        float tot;
        
        tot = ppr * wp;
              
            
       System.out.println("Total cost: %.2f\n");
            
       
        }
    }
    

