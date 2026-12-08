
import java.util.LinkedList;
import java.util.Queue;

public class CustomerService  {
    public static void main(String[] args) {
        Queue<Integer> tokens = new LinkedList<>();
        tokens.add(101);
        tokens.add(102);
        tokens.add(103);
        tokens.add(104);
        System.out.println("pending tokens:"+tokens);
        System.out.println("next xustomer:"+tokens.peek());
        System.out.println("processed customer:"+tokens.poll());
        System.out.println("processed tokens afefter processign:"+tokens);
        System.out.println("total pending:"+tokens.size());
    }
    
}
