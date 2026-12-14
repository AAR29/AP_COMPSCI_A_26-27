import java.util.Scanner;

public class U5_4_RadiusCalc {

    // FIX 1: Moved Scanner to a static class variable so all static methods can use it
    static Scanner s = new Scanner(System.in);

    /**
     * @param args the command line arguments
     */
    // carry out calculations of circular items
    // such as a circle, a sphere, a cone, a column
    public static void main(String[] args) {
        System.out.println("This program calculates round item numbers such as \n" +
                "1 - Area of a circle (pi r^2)\n" +
                "2 - Volume of a sphere (4/3 pi r^3)\n" +
                "3 - Volume of a cone (pi r^2 h/3)\n" +
                "4 - Volume of a column (pi r^2 h)");
        System.out.println("Type the number for which one you want to calculate");
        int i = s.nextInt();
        if (i == 1) {
            cCalc();
        } else if (i == 2) {
            sCalc();
        } else if (i == 3) {
            cCalc2();
        } else if (i == 4) {
            cCalc3();
        } else {
            // FIX 8: Handle invalid menu selections
            System.out.println("Invalid choice. Please enter a number from 1 to 4.");
        }
    }

    // Option 4: Volume of a column
    public static void cCalc3() {
        // FIX 6: Changed "cone" to "column"
        System.out.println("enter the radius of your column, then height of your column");
        // FIX 7: Changed int/nextInt to double/nextDouble to allow decimal measurements
        double r = s.nextDouble();
        // FIX 2: Added missing input for height (h)
        double h = s.nextDouble();
        double result = Math.PI * Math.pow(r, 2) * h;
        System.out.println(result);
    }

    // Option 3: Volume of a cone
    public static void cCalc2() {
        System.out.println("enter the radius of your cone, then height of your cone");
        double r = s.nextDouble();
        double h = s.nextDouble();
        // FIX 4: Divided by 3.0 to match the cone volume formula (pi r^2 h / 3)
        double result = Math.PI * Math.pow(r, 2) * h / 3.0;
        // FIX 5: Printed result instead of r
        System.out.println(result);
    }

    // Option 1: Area of a circle
    public static void cCalc() {
        System.out.println("enter the radius of your circle");
        double r = s.nextDouble();
        double result = Math.PI * Math.pow(r, 2);
        System.out.println(result);
    }

    // Option 2: Volume of a sphere
    public static void sCalc() {
        // FIX 6: Changed "circle" to "sphere"
        System.out.println("enter the radius of your sphere");
        double r = s.nextDouble();
        // FIX 3: Changed (4/3) to (4.0/3.0) to prevent integer division
        double result = (4.0 / 3.0) * Math.PI * Math.pow(r, 3);
        // FIX 5: Printed result instead of r
        System.out.println(result);
    }
}