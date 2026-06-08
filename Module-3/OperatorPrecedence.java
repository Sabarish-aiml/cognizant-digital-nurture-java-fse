public class OperatorPrecedence {
    public static void main(String[] args) {
        int result = 10 + 5 * 2 - 8 / 4;
        System.out.println("Result: " + result);
        /*
         * The expression is evaluated as follows:
         * 1. Multiplication and division are evaluated first, from left to right:
         * 5 * 2 = 10
         * 8 / 4 = 2
         * 2. Then addition and subtraction are evaluated, from left to right:
         * 10 + 10 = 20
         * 20 - 2 = 18
         * So the final result is 18.
         */
    }

}
