package codilityUtils.oops;

public class StaticKeywordTest {


    public static int a = 10;

    public StaticKeywordTest () {
        a++;
    }


    public static void main(String[] args) {
        StaticKeywordTest test = new StaticKeywordTest();
        StaticKeywordTest test2 = new StaticKeywordTest();
        StaticKeywordTest test3 = new StaticKeywordTest();
        System.out.println(a); // Output: 13
    }
}
