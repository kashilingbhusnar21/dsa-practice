package String;

public class day1 {
    public static void main(String[] args) {
//
//        String messege = "HELLO";
//        for (int i = 0; i < messege.length(); i++) {
//            System.out.println(messege.charAt(i));
//        }
//        System.out.println(" ----------------------- ");
//        System.out.println(messege.charAt(0));
//        System.out.println(messege.charAt(messege.length()-1));
//
//        //
//        System.out.println(" ------------------------- ");
//
//        String name="MADAM";
//        for(int k=name.length()-1;k>=0;k--){
//            System.out.print(name.charAt(k));
//        }
//
//        int num=121;
//        int orignalnum=num;
//        int rev=0;
//
//       while(num>0){
//
//           int digit=num%10;
//           rev=rev*10+digit;
//
//           num=num/10;
//       }
//       if(rev == orignalnum){
//           System.out.println(" is palindrome ");
//       }else{
//           System.out.println(" not ");


//       }
//
//      int num=90;
//
//      Boolean isPrime=true;
//
//      if(num<=1){
//          isPrime=false;
//      }
//
//      for(int i=2;i<num;i++){
//          if(num % i == 0){
//
//          }
//      }

//        //fibbomnacci seres is  first + second
//
//        int first =0;
//        int second =1;
//        for(int i=1;i<=10;i++){
//            System.out.print(first+ " ");
//
//            int next =first + second;
//
//            first=second;
//            second=next;
//        }


        //palndrome of string

        String  name="madam";

        int left=0;
        int right=name.length()-1;

        Boolean isPalindrome=true;

        while(left< right){

            if(name.charAt(left) != name.charAt(right)){
                isPalindrome=false;
                break;
            }
            left++;
            right--;

        }
        if(isPalindrome){
            System.out.println(" is palindrome ");

        }else{
            System.out.println(" not ");
        }



    }
}
