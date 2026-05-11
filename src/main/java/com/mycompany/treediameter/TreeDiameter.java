package com.mycompany.treediameter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class TreeDiameter {

    static ArrayList<Integer>[] graph;

    public static int[] bfs(int startNode, int n) {

        Queue<Integer> queue = new LinkedList<>();

        boolean[] visited = new boolean[n + 1];

        int[] distance = new int[n + 1];

        queue.add(startNode);

        visited[startNode] = true;

        int farthestNode = startNode;

        while (!queue.isEmpty()) {

            int currentNode = queue.poll();

            for (int nextNode : graph[currentNode]) {

                if (!visited[nextNode]) {

                    visited[nextNode] = true;

                    distance[nextNode] = distance[currentNode] + 1;

                    queue.add(nextNode);

                    if (distance[nextNode] > distance[farthestNode]) {

                        farthestNode = nextNode;
                    }
                }
            }
        }

        return new int[]{farthestNode, distance[farthestNode]};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        graph = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++) {

            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < n - 1; i++) {

            int a = sc.nextInt();

            int b = sc.nextInt();

            graph[a].add(b);

            graph[b].add(a);
        }

        int[] firstBFS = bfs(1, n);

        int[] secondBFS = bfs(firstBFS[0], n);

        System.out.println(secondBFS[1]);
    }
}
