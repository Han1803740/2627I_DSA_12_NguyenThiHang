import java.io.*;
import java.util.*;

public class QueueUsingTwoStacksSolution {

    static class MyQueue<T> {
        private final Deque<T> stackNewest = new ArrayDeque<>();
        private final Deque<T> stackOldest = new ArrayDeque<>();

        public void enqueue(T value) {
            stackNewest.push(value);
        }

        private void shiftStacks() {
            if (stackOldest.isEmpty()) {
                while (!stackNewest.isEmpty()) {
                    stackOldest.push(stackNewest.pop());
                }
            }
        }

        public T dequeue() {
            shiftStacks();
            return stackOldest.pop();
        }

        public T peek() {
            shiftStacks();
            return stackOldest.peek();
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = br.readLine();
        if (firstLine == null) return;

        int q = Integer.parseInt(firstLine.trim());
        MyQueue<Integer> queue = new MyQueue<>();
        StringBuilder out = new StringBuilder();

        for (int i = 0; i < q; i++) {
            String queryLine = br.readLine();
            if (queryLine == null) break;

            StringTokenizer st = new StringTokenizer(queryLine);
            if (!st.hasMoreTokens()) continue;

            int type = Integer.parseInt(st.nextToken());
            if (type == 1) {
                int x = Integer.parseInt(st.nextToken());
                queue.enqueue(x);
            } else if (type == 2) {
                queue.dequeue();
            } else if (type == 3) {
                out.append(queue.peek()).append('\n');
            }
        }

        System.out.print(out.toString());
    }
}