import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        // 1.
        System.out.println("Question 1: ");

        System.out.println("Enter two numbers");
        int n1 = input.nextInt();
        int n2 = input.nextInt();
        input.nextLine();

        System.out.println(n1 + " + " + n2 + " = " + (n1+n2));
        System.out.println(n1 + " - " + n2 + " = " + (n1-n2));
        System.out.println(n1 + " * " + n2 + " = " + (n1*n2));
        System.out.println(n1 + " / " + n2 + " = " + (n1/n2));
        System.out.println(n1 + " % " + n2 + " = " + (n1%n2));

        // =====================================================================

        // 2.
        System.out.println("Question 2: ");

        System.out.println("Enter a number");
        int num = input.nextInt();
        input.nextLine();

        for (int i = 0; i<=10; i++) {
            System.out.println(num + "*" + i + " = " + (num*i));
        }

        // =========================================================================

        // 3.
        System.out.println("Question 3: ");

        System.out.println("Enter the Radius: ");
        double radius = input.nextDouble();
        input.nextLine();

        double pi = 3.141592653589793238462643383279502884197;
        double area = pi * (radius*radius);
        double perimeter = 2*pi*radius;

        System.out.println("Perimeter is: " + perimeter);
        System.out.println("Area is: " + area);

        // ===================================================================

        // 4.
        System.out.println("Question 4: ");

        System.out.println("Enter the count of numbers: ");
        int count = input.nextInt();
        input.nextLine();
        double sum = 0;

        for (int i=0; i<count; i++){
            System.out.println("Enter an integer: ");
            int number = input.nextInt();
            sum+=number;
        }
        System.out.println("the Average is: " + (sum)/count);

        // ========================================================================

        // 5.
        System.out.println("Question 5: ");

        System.out.println("Enter 3 numbers to check if the sum of the first and second number equals to the third: ");
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        int num3 = input.nextInt();
        input.nextLine();

        if ((num1 + num2) == num3) {
            System.out.println("The result is: true");
        } else {
            System.out.println("The result is: false");
        }

        // ==========================================================

        // 6.
        System.out.println("Question 6: ");

        System.out.println("Enter a word to reverse: ");
        String word = input.nextLine();

        String rev = "";

        for (int i = word.length()-1; i>=0; i--){
           rev = rev + word.charAt(i);
        }
        System.out.println("The reverse is: " + rev);

        // =========================================================

        // 7.
        System.out.println("Question 7: ");

        System.out.println("Enter a number to check weather it is even or odd: ");
        int evenOrOdd = input.nextInt();
        input.nextLine();

        if (evenOrOdd%2 == 0) {
            System.out.println("The number is even");
        } else {
            System.out.println("The number is odd");
        }

        // ========================================================================

        // 8.
        System.out.println("Question 8: ");

        System.out.println("Enter temperature in Centigrade: ");
        double tempC = input.nextDouble();
        input.nextLine();

        System.out.println("Temperature in Fahrenheit is: " + ((tempC * (1.8)) + 32));

        // ============================================================================

        // 9.
        System.out.println("Question 9: ");

        System.out.println("Input a String: ");
        String inp = input.nextLine();
        System.out.println("Input a number");
        int ind = input.nextInt();
        input.nextLine();

        System.out.println(inp.charAt(ind));

        // =============================================================================

        // 10.
        System.out.println("Question 10: ");

        System.out.println("Enter the width of the rectangle: ");
        double width = input.nextDouble();
        System.out.println("Enter the height of the rectangle: ");
        double height = input.nextDouble();

        input.nextLine();

        double areaRec = (width * height);
        double perimeterRec = (2*(width + height));

        System.out.println("The area is: " + areaRec);
        System.out.println("The perimeter is: " + perimeterRec);

        // =========================================================

        // 11.
        System.out.println("Question 11: ");

        System.out.println("Enter two numbers to compare: ");
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        input.nextLine();

        if (number1 != number2) {
            System.out.println(number1 + " != " + number2);
            if (number1 < number2) {
                System.out.println(number1 + " < " + number2);
                System.out.println(number1 + " <= " + number2);
            } else {
                System.out.println(number1 + " > " + number2);
                System.out.println(number1 + " >= " + number2);
            }

        } else {
            System.out.println(number1 + " == " + number2);
            System.out.println(number1 + " <= " + number2);
            System.out.println(number1 + " >= " + number2);
        }

        // ===================================================================

        // 12.
        System.out.println("Question 12: ");

        System.out.println("enter seconds: ");
        int seconds = input.nextInt();
        input.nextLine();

        int hours = seconds/3600;
        int minutes = (seconds%3600)/60;
        int sec = seconds%60;

        System.out.println(hours + ":" + minutes + ":" + sec);

        // ======================================================================

        // 13.
        System.out.println("Question 13: ");

        System.out.println("Enter 4 numbers: ");
        int no1 = input.nextInt();
        int no2 = input.nextInt();
        int no3 = input.nextInt();
        int no4 = input.nextInt();

        if (no1 == no2 && no2 == no3 && no3 == no4) {
            System.out.println("Numbers are all equal!");
        } else {
            System.out.println("Numbers are not equal!");
        }

        // ===============================================================

        // 14.
        System.out.println("Question 14: ");

        System.out.println("Enter a number: ");
        int answer = input.nextInt();
        input.nextLine();

        if (answer != 0) {
            if (answer > 0) {
                System.out.println("number is positive");
            } else {
                System.out.println("number is negative");
            }
        } else {
            System.out.println("number is zero");
        }

        // =================================================================

        // 15.
        System.out.println("Question 15: ");

        int stopC = 0;
        int zeroCount = -1;
        int negativeCount = 0;
        int positiveCount = 0;

        do {
            if (stopC == 0) {
                zeroCount+=1;
            } else if (stopC < 0){
                negativeCount+=1;
            } else {
                positiveCount+=1;
            }
            System.out.println("enter a number or enter -1 to stop");
            stopC = input.nextInt();
            input.nextLine();
        } while (stopC != -1);

        System.out.println(zeroCount + " zeros");
        System.out.println(positiveCount + " positives");
        System.out.println(negativeCount + " negatives");

        // ========================================================================

        // 16.
        System.out.println("Question 16: ");

        System.out.println("enter a number: ");
        int numb = input.nextInt();
        input.nextLine();

        String strToInt =  Integer.toString(numb);
        String reverse = "";

        for (int i = strToInt.length()-1; i>=0; i-- ) {
            reverse = reverse + strToInt.charAt(i);
        }
        System.out.println("The reverse is: " + reverse);

        // =========================================================================

        // 17.
        System.out.println("Question 17: ");

        int s = 1;
        int max = 0;
        int min = 0;
        boolean firstNumber = true;

        do {
            System.out.println("Enter a number or enter 0 to stop: ");
            int num17 = input.nextInt();
            input.nextLine();
            if (firstNumber){
                max=num17;
                min=num17;
                firstNumber = false;
            }
            if (num17!=0){
                if (max<num17) {
                    max = num17;
                } if (min>num17) {
                    min = num17;
                }
            } else {
                s = 0;
            }
        } while (s!=0);

        System.out.println("The large number is: " + max);
        System.out.println("The small number is: " + min);

        // ================================================================

        // 18.
        System.out.println("Question 18: ");

        System.out.println("Enter a sentence: ");
        String sentence = input.nextLine();
        int countA = 0;

        for (int i =0; i<sentence.length(); i++) {
            if (sentence.charAt(i) == 'a') {
                countA+=1;
            }
        }
        System.out.println("Number of a's is: " + countA);

        // =================================================================

        // Name: Razan Almadan






    }
}