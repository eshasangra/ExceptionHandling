public class RuntimeExceptionTest {
    public static void main(String[] args) {
        String s = null;
        try{
            if(s.equals("gfg")){
                System.out.println("Same");
            }else{
                System.out.println("Not same");
            }
        }catch(NullPointerException e){
            System.out.println(e);

        }finally{
            System.out.println("This part of the block always gets printed no matter what!");
        }

    }
}

