 /*
 * Week 2 Exercise — Calculator with static methods and overloads.
 *
 * Division by zero strategy (TODO — choose and implement):
 *   Option A: print error message and return Double.NaN
 *   Option B: return 0.0 and document why (not ideal for production)
 *
 * Compile: javac Calculator.java
 * Run:     java Calculator
 */
public class Calculator {

    public static double add(double a, double b) {
        return a+b;
    }

    /** Sum of three doubles — overloads add(a,b). */
    public static double add(double a, double b, double c) {
        return a+b+c;

    }

    public static double subtract(double a, double b) {
        return a-b;
        
    }

    public static double multiply(double a, double b) {
        return a*b;
    }

    public static double divide(double a, double b) {
        if(b==0){
            System.out.println("Cannot divide by zero!");
            return Double.NaN;
        }
        return a/b;
    }

    public static void main(String[] args) {
        System.out.println("Add (2 + 3): " + add(2, 3));
        System.out.println("Add (2+3+4):" + add(2,3,4));
        System.out.println("Subtract 3 and 2: " + subtract(3,2));
        System.out.println("Multiply 4 and 5: "+ multiply(4,5));
        System.out.println("Divide 10 and 2: "+ divide(10,2));
        System.out.println("Dividing 10 by 0: "+ divide(10,0));
    }
}