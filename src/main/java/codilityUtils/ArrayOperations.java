package codilityUtils;

public class ArrayOperations {


    public static int sumArray(int n, int[] a) {

            if (n == 0)
                return a[n];
            return a[n] + sumArray(n - 1, a);
        }


//=============== factorial method starts here ================================

    public static int factorialCalculator(int n) {
        if (n == 0)
            return 1;
        return n * factorialCalculator(n - 1);

    }


//===============  Fibonnaci series generator method starts here ================================

    public static int printFibonnacci(int n) {

        if (n == 0 || n == 1) {
//            System.out.print(n);
            return n;
        }
//        System.out.print(factorialCalculator(n - 1 ) + factorialCalculator(n - 2));
        return printFibonnacci(n - 1) +  printFibonnacci(n - 2);
    }


    /*===============  reverse string method starts here ================================
    Check if String is NOT a blank sting then run a for loop upto the half of the length
    of String and swap the characters from end to first one and so on */
    public static String reverseString(String str) {

        if (str == null || str.isEmpty())
            return str;

        str = str.toLowerCase();
        char[] charArray = str.toCharArray();

        for (int  i = 0; i < charArray.length / 2; i++) {
            char temp = charArray[i];
            charArray[i] = charArray[charArray.length - i - 1];
            charArray[charArray.length - i - 1] = temp;

        }
        return new String(charArray);
    }

/*    Check if the array is blank, return -1 or its length is only 1 then return first element of the array,
           else run a for loop to find the maximum number in the array and return it*/
    public static int maximumFinderFromArray (int [] a) {

        if (a == null || a.length == 0)
            return -1;
        if (a.length == 1)
            return a[0];
        int max_num = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > max_num)
                max_num = a[i];
        }

        return max_num;
    }


    public static void printFibonnacciSeriesWORec(int n) {
        int a =  0;
        int b = 1;
        if  (n == 0 || n == 1) {
            System.out.print(n);
        }
        for (int i = 1; i <= n; i++) {
            int sum = a + b;
            System.out.println(sum);
            a = b;
            b = sum;
        }
    }




//=============== main method starts here ================================
    public static void main(String[] args) {

//        int res = sumArray(5, new int[]{1, 2, 3, 4, 5, 6});
//        System.out.println(res);
//
//        int newRes =  factorialCalculator(5);
//        System.out.println(newRes);

//        int fibres = printFibonnacci(7);

//        System.out.println(fibres);

//        String revString  = reverseString("I love java and pytho");
//        System.out.println(revString);
        int max_number =
        maximumFinderFromArray(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
        System.out.println(max_number);
    }
    }

