class MathHelper 
{

    int sum(int a, int b) 
   {
        return a + b;
    }

    int product(int a, int b) 
   {
        return a * b;
    }

    int powerOfTwo(int a) 
   {
        return product(a, a);
    }
}

public class mathematicalexpressions
 {
    public static void main(String[] args) 
       {

        MathHelper helper = new MathHelper();

        int firstCalc = helper.product(3, 4);
        int secondCalc = helper.product(5, 7);
        int total = helper.sum(firstCalc, secondCalc);
        int result1 = helper.powerOfTwo(total);

        int result2 = helper.sum(
                helper.powerOfTwo(helper.sum(4, 7)),
                helper.powerOfTwo(helper.sum(8, 3))
        );

        System.out.println("Result of Expression 1: " + result1);
        System.out.println("Result of Expression 2: " + result2);
    }
}
