public class NullPointerExceptionTest {
   // if we do not put array declaration and its logic in 'try-catch' block we end up
   // getting error along with its 'Stack Trace'

   // Stack Trace - it is the sequence of methods that were called before exception happened.
   //             - also it gives file name and line number
    // (snapshot of call stack
    public static void main(String[] args) {
        level1();
    }

    public static void level1(){
        level2();
    }

    public static void level2(){
        level3();
    }

    public static void level3(){
//        int[] arr = new int[5];
//        arr[5] = 10;

        try{
            int[] arr = new int[5];
            arr[5] = 10;
        }catch(Exception o){
            // Basically printed stack trace manually.
            // code is basically a manual version of e.printStackTrace(),but it gives you the chance to format or filter it however you want.
            StackTraceElement[] stackTrace = o.getStackTrace();
            for(int i=0; i<stackTrace.length; i++){
                System.out.println(stackTrace[i]);
            }
            o.printStackTrace();

            // or write -> o.printstacktree();
        }finally{
            System.out.println("This part of the block always gets printed no matter what!");
        }
    }
}
