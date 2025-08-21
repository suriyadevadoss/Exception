package collection;

public class errorex {
    public static void main(String[] args){
        try{
//            int a= 10/0;
//            System.out.println(a);
            int[] b={10,20};
            System.out.println(b[3]);
        }
        catch (ArithmeticException a){
            System.out.println("you cannoot didvide a number by zero");
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
