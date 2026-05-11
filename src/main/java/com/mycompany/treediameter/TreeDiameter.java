package com.mycompany.treediameter;
import java.io.*;
import java.util.*;

public class TreeDiameter {

    // Lista de adyacencia
    static ArrayList<Integer>[] graph;

    // Método BFS
    public static int[] bfs(int startNode, int n) {

        // Cola para BFS
        Queue<Integer> queue = new LinkedList<>();

        // Guarda nodos visitados
        boolean[] visited = new boolean[n + 1];

        // Guarda distancias
        int[] distance = new int[n + 1];

        // Agregamos nodo inicial
        queue.add(startNode);

        // Marcamos como visitado
        visited[startNode] = true;

        // Nodo más lejano encontrado
        int farthestNode = startNode;

        // Mientras la cola tenga elementos
        while (!queue.isEmpty()) {

            // Sacamos el primer nodo
            int currentNode = queue.poll();

            // Recorremos vecinos
            for (int nextNode : graph[currentNode]) {

                // Si no fue visitado
                if (!visited[nextNode]) {

                    // Lo marcamos
                    visited[nextNode] = true;

                    // Calculamos distancia
                    distance[nextNode] = distance[currentNode] + 1;

                    // Lo agregamos a la cola
                    queue.add(nextNode);

                    // Actualizamos nodo más lejano
                    if (distance[nextNode] > distance[farthestNode]) {

                        farthestNode = nextNode;
                    }
                }
            }
        }

        // Retornamos nodo y distancia
        return new int[]{farthestNode, distance[farthestNode]};
    }

    public static void main(String[] args) throws Exception {

        // BufferedReader para lectura rápida
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // Leemos cantidad de nodos
        int n = Integer.parseInt(br.readLine());

        // Creamos el árbol
        graph = new ArrayList[n + 1];

        // Inicializamos listas
        for (int i = 1; i <= n; i++) {

            graph[i] = new ArrayList<>();
        }

        // Leemos conexiones
        for (int i = 0; i < n - 1; i++) {

            // Separar números de la línea
            StringTokenizer st = new StringTokenizer(br.readLine());

            // Primer nodo
            int a = Integer.parseInt(st.nextToken());

            // Segundo nodo
            int b = Integer.parseInt(st.nextToken());

            // Conectamos nodos
            graph[a].add(b);
            graph[b].add(a);
        }

        // Primer BFS
        int[] firstBFS = bfs(1, n);

        // Segundo BFS
        int[] secondBFS = bfs(firstBFS[0], n);

        // Imprimimos diámetro
        System.out.println(secondBFS[1]);
    }
}