import java.util.*;

class Solution {
    /**
     * @param String[] ops - List of operations
     * @return int - Sum of scores after performing all operations
     */
    public static int contagemPontos(String[] ops) {
        List<Integer> pontos = new ArrayList<>();

        for (String op : ops) {
            switch (op) {
                case "C":
                    pontos.remove(pontos.size() - 1);
                    break;
                case "D":
                    int prev = pontos.get(pontos.size() - 1);
                    pontos.add(prev * 2);
                    break;
                case "4":
                    int last = pontos.get(pontos.size() - 1);
                    int secondLast = pontos.get(pontos.size() - 2);
                    pontos.add(last + secondLast);
                    break;
                default:
                    pontos.add(Integer.parseInt(op));
                    break;
            }
        }

        int total = 0;
        for (int score : pontos) {
            total += score;
        }
        return total;
    }
}

public class Turing {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite as operações:");
        String[] ops = sc.nextLine().split(" ");
        System.out.println(Solution.contagemPontos(ops));
    }
}