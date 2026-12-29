public class HelloWorldTest {
    public static void main(String[] args) {
        String result = HelloWorld.message();
        if (!"Hello World".equals(result)) {
            throw new AssertionError("All tests passed");
        }
    }
}
