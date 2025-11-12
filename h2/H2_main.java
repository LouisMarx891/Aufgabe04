package h2;

public class H2_main {
    public static void main(String[] args) {

              
        boolean x, y, a, b, c;
        int input = 10;  
        
        
        if (input == 10 || input == 11)
            x = true;
        else
            x = false;

        
        if (input == 1 || input == 11)
            y = true;
        else
            y = false;

        
        boolean E1 = x;         
        boolean E2 = y;         
        boolean E3 = (x != y); 

      
        if (E1 && E2)
            a = true;
        else
            a = false;

       
        if (E1 || E3)
            b = true;
        else
            b = false;

        if (x != y)
            c = true;
        else
            c = false;

   
        System.out.println("input: " + input);
        System.out.println("x: " + x);
        System.out.println("y: " + y);
        System.out.println("a: " + a);
        System.out.println("b: " + b);
        System.out.println("c: " + c);
    }
}
