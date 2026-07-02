package July2;

public class Leetcode2011 {

    public static int finalValueAfterOperations(String[] operations) {
        int x = 0;

        for (int i = 0; i < operations.length; i++) {
            if (operations[i].contains("++")) {
                x++;
            } else {
                x--;
            }
        }

        return x;
    }

    public static void main(String[] args) {
        String[] operations = {"--X", "X++", "X++"};

        int result = finalValueAfterOperations(operations);

        System.out.println(result);
    }
}