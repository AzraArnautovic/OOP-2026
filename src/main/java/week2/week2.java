package week2;

public class week2 {
//Write a method fizzBuzz() that receives 2 parameters x and y that prints numbers from x to y, but:
//If the number is divisible by 3, print "Fizz".
//If the number is divisible by 5, print "Buzz".
//If the number is divisible by both, print "FizzBuzz".
//In all other cases, print number.

    public static void fizzBuzz(int x, int y){
        for (int i =x; i<=y; i++ ){
            if (i%5==0 && i%3==0){
                System.out.println("FizzBuzz");
            }else if (i%5==0){
                System.out.println("Buzz");
            }else if (i%3==0){
                System.out.println("Fizz");
            }else  System.out.println(i);
        }
    }

    public static void main(String[] args) {
        //fizzBuzz(1,15);
        //printPattern(4);
        //digitRoot(987);
        //collatzSteps(25);
        //printDiamond(5);
        //sumNatural(5);
        //reverseString("fellowship");
        //System.out.println(reverseString("hello"));
        //countDigits(4567);
        //System.out.println(findGCD(48, 18));
        //System.out.println( power(5,5));
        System.out.println(sumDigits(234));
    }
//Write a while loop that repeatedly sums the digits of a number until only one digit remains.
//Example: 987 → 9 + 8 + 7 = 24 → 2 + 4 = 6
    public static int digitRoot(int n){
        while (n >= 10){
            System.out.print(n + " --> ");
            int sum = 0;
            while (n>0){
                sum += n%10;
                n/=10;
            }
            n = sum;
        }
        System.out.println(n);
        return n;
    }

//Write a method printPattern(int n) that prints alternating 1 and 0.
//Example for n = 4:
//1010
//0101
//1010
//0101
    public static void  printPattern(int n){
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                System.out.print((row + col) % 2 == 0 ? 1 : 0);
            }
            System.out.println();
        }
    }

    //Write a method collatzSteps(int n) that prints the sequence of numbers following these rules:
    //If n is even, divide it by 2.
    //If n is odd, multiply it by 3 and add 1.
    //Stop when n == 1.
    //Example: 6 → 3 → 10 → 5 → 16 → 8 → 4 → 2 → 1

    public static void  collatzSteps(int n){
        System.out.print(n);
        while (n != 1) {
            if (n%2 == 0)
                n=n/2;
            else if ((n%2)!=0 )
                n=n*3 +1;
            System.out.print(" -->" + n);
        }
        System.out.println();
    }

    //Write a method printDiamond(int n) that prints a diamond pattern of stars for a given odd integer n. Example for n = 5:
    public static void  printDiamond(int n){

        int mid = n / 2;
        // top half
        for (int i = 1; i <= n; i += 2) {
            // print spaces
            for (int j = 0; j < (n - i) / 2; j++) {
                System.out.print(" ");
            }
            // print stars
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        // bottom half
        for (int i = n - 2; i >= 1; i -= 2) {
            // print spaces
            for (int j = 0; j < (n - i) / 2; j++) {
                System.out.print(" ");
            }
            // print stars
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

//Write a method sumNatural(int n) that returns the sum of the first n natural numbers. Example:
//sumNatural(5) → 15
//sumNatural(10) → 55

    public static int sumNatural(int n){
        int sum = 0;
        for (int i = 1; i <= n; i++) sum += i;
        System.out.println(sum);
        return sum;
    }

    //Write a method reverseString(String str) that returns the reversed string. Example:
    //reverseString("hello") → "olleh"
    //reverseString("Java") → "avaJ"

    public static String reverseString(String str){
        /*StringBuilder builder = new StringBuilder();
        for (int i= str.length() - 1; i>= 0; i--){
            builder.append(str.charAt(i));
        }
        System.out.println(builder);
        return builder.toString();
    }*/
        return new StringBuilder(str).reverse().toString();}

    //Write a method countDigits(int n) that returns the number of digits in a given integer.
    //Example: countDigits(4567) → 4

    public static int countDigits(int n){
        if (n == 0) return 1;
        int count = 0;
        while (n>0){
            n/=10;
            count++;
        }
        System.out.println(count);
        return count;
    }

    //Write a method findGCD(int a, int b) that calculates the greatest common divisor using the Euclidean algorithm.
    //The Euclidean Algorithm for finding GCD(A,B) is as follows:
    //If A = 0 then GCD(A,B)=B, since the GCD(0,B)=B, and we can stop.
    //If B = 0 then GCD(A,B)=A, since the GCD(A,0)=A, and we can stop.
    //Write A in quotient remainder form (A = B⋅Q + R)

    public static int  findGCD(int a, int b){
        if (a==0) return b;
        else if (b==0) return a;
        else return findGCD(b, a % b); //GCD(a,b) = GCD(b, a%b)
    }

    //Write a method power(int base, int exponent) that calculates base^exponent without using Math.pow().
    //Example: power(2, 3) → 8

    public static int power(int base, int exponent) {
        int result = 1;
        for (int i = 0; i <exponent; i++) {
            result *= base ;
        }
        return result;
    }
    //Implement a method sumDigits(int n) that returns the sum of the digits of a number. Example: sumDigits(987) → 24
    public static int sumDigits(int n){
       int sum=0;
       while(n> 0){
           int digit = n%10;
           sum+=digit;
           n/=10;
       }return sum;
    }

}
