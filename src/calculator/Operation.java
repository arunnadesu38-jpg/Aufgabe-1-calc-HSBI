package calculator;

@FunctionalInterface
public interface Operation {
    int execute(int a, int b);
}