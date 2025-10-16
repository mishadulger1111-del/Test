
package week05_loops;


public class JavaApplication1 {

    public static void main(String[] args) {
        int part1 = 780123;
        int part2 = 3540; 
        boolean isValid = false;
        int digits9 = part1 * 1000 + part2 / 10; 
        int lastDigit = part2 % 10; 
        System.out.println(lastDigit);
        System.out.println(digits9);
        
        
        int zbytek = digits9 % 11; 
        System.out.println(zbytek);
        //if (lastDigit == 0 && zbytek == 10){
            //isValid = true;
        //}else if (zbytek == lastDigit){
            //isValid = true; 
        //}
        isValid = (lastDigit == 0 && zbytek == 10) || (zbytek == lastDigit);
        System.out.println(isValid ? "Cislo je platne" : "Cislo neni platne");
        
            
         
        }  
        //Scanner sc = new Scanner(System.in);
    }    //System.out.print("yadejte druhou cast");
        //int cast 2 = sc.nextInt; 
        
        
         
        
    
    

