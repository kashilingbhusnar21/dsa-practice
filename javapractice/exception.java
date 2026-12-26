package javapractice;
 class invalidageexception extends RuntimeException {
     invalidageexception(String msg) {
         super(msg);

     }
 }
 public class exception {

     public static void chekage(int age){

         if(age<18){
             throw new invalidageexception(" enter valid age");
         }
         System.out.println(" eligible ");
     }

     public static void main(String[] args) {
         try{
             chekage(17);
         }catch(invalidageexception e){
             System.out.println(" caught "+ e.getMessage());
         }
         finally{
             System.out.println(" done ");
         }
     }

        }


