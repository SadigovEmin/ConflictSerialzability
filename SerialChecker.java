import java.util.ArrayList;
import java.util.Scanner;

public class SerialChecker {

    static class Operation {
        int time;
        int transaction;
        String type;
        String item;

        Operation(int time, int transaction, String type, String item) {
            this.time = time;
            this.transaction = transaction;
            this.type = type;
            this.item = item;
        }
    }

    static boolean hasCycle(int node, boolean[][] graph, boolean[] visited, boolean[] path) {

        visited[node] = true;
        path[node] = true;

        for (int i = 0; i < graph.length; i++) {

            if (graph[node][i]) {

                if (!visited[i]) {
                    if (hasCycle(i, graph, visited, path)) {
                        return true;
                    }
                } 
                else if (path[i]) {
                    return true;
                }
            }
        }

        path[node] = false;
        return false;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Operation> operations = new ArrayList<>();

        int transactionCount = 0;
        int currentTransaction = -1;

        while (input.hasNext()) {

            String token = input.next();

            if (token.equals("T")) {
                transactionCount++;
                currentTransaction++;
            } else {
            	
                int comma = token.indexOf(',');

                if (comma == -1) {
                    continue;
                }

                int time = Integer.parseInt(token.substring(0, comma));

                String operation = token.substring(comma + 1);

                int open = operation.indexOf('(');
                int close = operation.indexOf(')');

                String type = operation.substring(0, open);
                String item = operation.substring(open + 1, close);

                operations.add(new Operation(time, currentTransaction, type, item));
            }
        }

        input.close();

        boolean[][] graph = new boolean[transactionCount][transactionCount];

        for (int i = 0; i < operations.size(); i++) {

            for (int j = i + 1; j < operations.size(); j++) {

                Operation first = operations.get(i);
                Operation second = operations.get(j);

                if (first.transaction == second.transaction) {
                    continue;
                }

                if (!first.item.equals(second.item)) {
                    continue;
                }
                
                if (first.type.equals("WRITE") ||
                    second.type.equals("WRITE")) {

                    if (first.time < second.time) {
                        graph[first.transaction][second.transaction] = true;
                    } 
                    else if (second.time < first.time) {
                        graph[second.transaction][first.transaction] = true;
                    }
                }
            }
        }

        boolean[] visited = new boolean[transactionCount];
        boolean[] path = new boolean[transactionCount];

        for (int i = 0; i < transactionCount; i++) {

            if (!visited[i]) {

                if (hasCycle(i, graph, visited, path)) {
                    System.out.println(0);
                    return;
                }
            }
        }

        System.out.println(1);
    }
}
