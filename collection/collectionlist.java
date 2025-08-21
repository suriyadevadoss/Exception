package collection;
import java.util.*;

public class collectionlist {
    public static void main(String[] args){
//        List a= new ArrayList();
//        a.add("hello");
//        a.add(2025);
//        System.out.println(a);
//        a.add("mani");
//        System.out.println(a);
//        List<Integer> i= new ArrayList<>();
//        i.add(200);
//        i.add(300);
//        System.out.println(i);
//        System.out.println(i.get(1));
//        List b= new ArrayList();
//        b.addAll(a);
//        b.addAll(i);
//        System.out.println(b);
//        Collections.sort(i);
//        System.out.println(i);
//        List<String> s= new ArrayList<>();
//        s.add("suriya");
//        s.add("nandhu");
//        s.add("parkavi");
//        System.out.println(s);
//        Stack<Integer> STACK = new Stack<>();
//        STACK.push(1);
//        STACK.push(2);
//        System.out.println(STACK.pop());
//        Set n= new HashSet();
//        n.add("apple");
//        n.add("orange");
//        n.add("babana");
//        System.out.println(n);
//        Set J= new LinkedHashSet();
//        J.add("apple");
//        J.add("orange");
//        J.add("babana");
//        J.add("vino");
//        System.out.println(J);
//


List a= new ArrayList();
a.add("suriya");
a.add("nandhu");
a.add("parkavi");
a.add("karthik");
a.add("sumathi");
        System.out.println(a);
        a.remove("karthik");
        System.out.println(a);
        List<Integer> I= new ArrayList<>();
        I.add(200);
        I.add(300);
        I.add(400);
        Collections.sort(I);
        System.out.println(I);
        List<String> S= new ArrayList<>();
        S.add("suriua");
        S.add("nandhu");
        System.out.println(S.get(1));
        List b = new ArrayList();
        b.add("new");
        b.add("add");
        List c= new ArrayList();
        c.addAll(b);
        System.out.println(b);


    }
}
