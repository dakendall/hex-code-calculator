import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    //Function to validate hex color code
    static boolean isValidHexCode(String hexCode) {
        if (!(hexCode.length() == 6))
            return false;

        for (int i=0; i< hexCode.length(); i++)
            if (!((hexCode.charAt(i) >= '0' && hexCode.charAt(i) <= '9')
                    || (hexCode.charAt(i) >= 'A' && hexCode.charAt(i) <= 'F')))
                return false;
        return true;
    }

    //Prints RGB code
    static void printRGB() {
        String hexCode;
        int[] rgb;

        scanner.nextLine();
        System.out.print("Enter HEX code: #");
        hexCode = scanner.nextLine().toUpperCase();

        if (isValidHexCode(hexCode)) {
            rgb = getRGB(hexCode);

            System.out.println("---------------");
            System.out.println(rgb[0] + "." + rgb[1] + "." + rgb[2]);
        } else {
            System.out.println("---------------");
            System.out.println("This is not a valid hex code");
        }
    }

    //converts hex code to RGB
    static int[] getRGB(String hexCode) {
        int[] rgb = new int[3];

        // red
        rgb[0] = Integer.valueOf(hexCode.substring(0,2), 16);
        // green
        rgb[1] = Integer.valueOf(hexCode.substring(2,4), 16);
        //blue
        rgb[2] = Integer.valueOf(hexCode.substring(4,6), 16);
        
        return rgb;
    }

    //Calculate the difference between two hex codes
    static void calcHexCodes() {
        String targetHexCode;
        String currentHexCode;
        int red;
        int green;
        int blue;
        int[] targetRGB;
        int[] currentRGB;

        scanner.nextLine();
        System.out.print("Enter target HEX code: #");
        targetHexCode = scanner.nextLine().toUpperCase();
        System.out.print("Enter current HEX code: #");
        currentHexCode = scanner.nextLine().toUpperCase();

        if (isValidHexCode(targetHexCode) && isValidHexCode(currentHexCode)) {

            targetRGB = getRGB(targetHexCode);
            currentRGB = getRGB(currentHexCode);

            red = targetRGB[0] - currentRGB[0];
            green = targetRGB[1] - currentRGB[1];
            blue = targetRGB[2] - currentRGB[2];

            System.out.println("---------------");

            //checks if current RGB is above or below target RGB
            if (targetRGB[0] > currentRGB[0]) {
                System.out.print("-" + Math.abs(red));
            } else if (targetRGB[0] < currentRGB[0]) {
                System.out.print("+" + Math.abs(red));
            } else {
                System.out.print(" " + red);
            }

            if (targetRGB[1] > currentRGB[1]) {
                System.out.print(" -" + Math.abs(green));
            } else if (targetRGB[1] < currentRGB[1]) {
                System.out.print(" +" + Math.abs(green));
            } else {
                System.out.print(" " + green);
            }

            if (targetRGB[2] > currentRGB[2]) {
                System.out.println(" -" + Math.abs(blue));
            } else if (targetRGB[2] < currentRGB[2]) {
                System.out.println(" +" + Math.abs(blue));
            } else {
                System.out.println(" " + blue);
            }

        } else {
            System.out.println("---------------");
            System.out.println("Invalid hex code");
        }
    }

    public static void main (String[] args) {

        boolean isRunning = true;
        int choice;

        while(isRunning) {
            System.out.println("---------------");
            System.out.println("Hex Code Program");
            System.out.println("---------------");
            System.out.println("1. Convert Hex Code to RGB code");
            System.out.println("2. Calculate difference between two Hex Codes");
            System.out.println("3. Exit");
            System.out.println("---------------");

            //Check if choice is an integer
            while(true) {
                System.out.print("Enter your choice (1-3): ");
                if(scanner.hasNextInt()) {
                    choice = scanner.nextInt();
                    break;
                } else {
                    System.out.println("---------------");
                    System.out.println("Invalid Choice");
                    System.out.println("---------------");
                    scanner.next();
                }

            }

            switch (choice) {
                case 1 -> printRGB();
                case 2 -> calcHexCodes();
                case 3 -> isRunning = false;
                default -> System.out.println("---------------\nInvalid Choice");
            }
        }

        System.out.println("---------------");
        System.out.println("Goodbye");
        System.out.println("---------------");

        scanner.close();
    }
}
