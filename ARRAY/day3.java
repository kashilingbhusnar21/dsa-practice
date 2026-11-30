package ARRAY;//package ARRAY;
//Part 2: Mathematical & Numerical Logic (Questions 6 – 10)
//Q6. Count Digits and Reverse a Number
//
//Given an integer num, count total digits and return its reverse.
//
//Input: num = 4529
//Output: Count = 4, Reversed = 9254
//Hint: Use while (num > 0), extract last digit with num % 10, reduce with num = num / 10.
//Q7. Palindrome Number Check
//
//Check if a number reads the same backwards as forwards (without converting to String).
//
//Input: num = 121
//        →
//        → Output: true
//Input: num = -121
//        →
//        → Output: false
//Hint: Reverse the number and compare with the original number.
//Q8. Prime Number Check (Optimized)
//
//Check whether an integer
//𝑁
//>
//        1
//N>1 is prime or not.
//
//Input:
//𝑁
//=
//        29
//N=29
//        →
//        → Output: true
//Input:
//𝑁
//=
//        35
//N=35
//        →
//        → Output: false
//Hint: Don't loop till
//𝑁
//N. Loop only till
//        𝑁
//N
//	​
//
//            (i * i <= N).
//Q9. Armstrong Number
//
//A number is an Armstrong number if the sum of its own digits each raised to the power of the number of digits is equal to the number itself.
//
//Input:
//        153
//        153
//        →
//        → Output: true (Since
//1
//        3
//        +
//        5
//        3
//        +
//        3
//        3
//        =
//        1
//        +
//        125
//        +
//        27
//        =
//        153
//        1
//        3
//        +5
//        3
//        +3
//        3
//        =1+125+27=153)
//Hint: 1. Count digits (
//        𝑘
//                k). 2. Extract digits, compute Math.pow(digit, k), sum them up.
//        Q10. GCD (HCF) of Two Numbers
//
//Find the Greatest Common Divisor of two numbers
//𝑎
//a and
//𝑏
//b.
//
//        Input:
//𝑎
//=
//        20
//        ,
//𝑏
//=
//        28
//a=20,b=28
//Output: 4
//Hint: Euclidean Algorithm: while (b != 0) { int temp = b; b = a % b; a = temp; } return a;


//Q6. Count Digits and Reverse a Number
//
//Given an integer num, count total digits and return its reverse.
//
//Input: num = 4529
//Output: Count = 4, Reversed = 9254
//Hint: Use while (num > 0), extract last digit with num % 10, reduce with num = num / 10.
public class day3 {
    public static void main(String[] args) {

        int n= 11;

        for(int i=2;i<n;i++){

            boolean isPrime=true;

            for(int j=2;j*j<=i;j++){
                if(i% j==0){
                    isPrime=false;
                    break;

                }
            }
            if(isPrime){
                System.out.print(i+ " ");
            }
            System.out.println();

        }
    }
}
























//        int count=0;
//        int rev=0;
//        int palindrome=num;
//
//        while(num>0){
//            int digit=num%10;
//            count++;
//            rev=rev*10+digit;
//            num=num/10;
//
//
//        }
//        if(rev == palindrome ) {
//            System.out.println(" it  is ");
//        }
//       else{
//            System.out.println("not");
//        }

