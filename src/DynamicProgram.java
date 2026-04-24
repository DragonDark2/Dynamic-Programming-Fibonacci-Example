import java.util.Scanner;

public class DynamicProgram {
   public static void main(String []args) {
      Scanner scnr = new Scanner(System.in);
       int depth = 0;
       DepthCache[0] = 0;
       DepthCache[1] = 1;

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

   static long[] DepthCache = new long[100];
   static int maxDepth = 0;

   public static long fibonacci(int depth) {
      if (depth <= maxDepth)
         return DepthCache[depth];

      for (int i = maxDepth; i <= depth; i++){
         DepthCache[i + 2] = DepthCache[i] + DepthCache[i + 1];
      }

      maxDepth = depth;
      return DepthCache[depth];
   }
}