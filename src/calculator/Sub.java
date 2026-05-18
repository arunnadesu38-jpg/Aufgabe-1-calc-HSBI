package calculator;

public class Sub implements Operation {
    @Override
    public int execute(int a, int b) {
        return a - b;
    }
}