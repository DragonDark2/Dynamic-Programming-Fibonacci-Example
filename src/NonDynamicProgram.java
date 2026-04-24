import java.util.Scanner;

public class NonDynamicProgram {
   public static void main(String []args) {
      Scanner scnr = new Scanner(System.in);
       int depth = 0;

      while (depth != -1){
         System.out.println("Please enter an integer for depth of Fibonacci sequence or enter '-1' to exit");
         depth = scnr.nextInt();

         if(depth == -1)
            break;

         long outcome = fibonacci(depth);
         System.out.println("Fibonacci to the depth of " + depth + " is " + outcome + ".\n");
      }

      scnr.close();
   }

   public static long fibonacci(int depth) {
      if (depth == 0)
         return 0;

      long small = 0;
      long big = 1;
      long passing;

      for(int i = 1; i < depth; i++){
         passing = big;
         big = big + small;
         small = passing;
      }
      return big;
   }
}