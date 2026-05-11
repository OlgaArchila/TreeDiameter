//package com.mycompany.treediameter;
import java.io.*;
import java.util.*;

public class TreeDiameter {

    // Lista de adyacencia
    static ArrayList<Integer>[] graph;

    // Método BFS
    public static int[] bfs(int startNode, int n) {

        // Cola rápida para BFS
        ArrayDeque<Integer> queue = new ArrayDeque<>();

        // Nodos visitados
        boolean[] visited = new boolean[n + 1];

        // Distancias
        int[] distance = new int[n + 1];

        // Agregamos nodo inicial
        queue.add(startNode);

        // Marcamos visitado
        visited[startNode] = true;

        // Nodo más lejano
        int farthestNode = startNode;

        // Mientras haya elementos
        while (!queue.isEmpty()) {

            // Sacamos nodo actual
            int currentNode = queue.poll();

            // Recorremos vecinos
            for (int nextNode : graph[currentNode]) {

                // Si no fue visitado
                if (!visited[nextNode]) {

                    // Marcamos visitado
                    visited[nextNode] = true;

                    // Calculamos distancia
                    distance[nextNode] = distance[currentNode] + 1;

                    // Agregamos a la cola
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

        // Lectura rápida
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // Cantidad de nodos
        int n = Integer.parseInt(br.readLine());

        // Crear árbol
        graph = new ArrayList[n + 1];

        // Inicializar listas
        for (int i = 1; i <= n; i++) {

            graph[i] = new ArrayList<>();
        }

        // Leer conexiones
        for (int i = 0; i < n - 1; i++) {

            StringTokenizer st = new StringTokenizer(br.readLine());

            int a = Integer.parseInt(st.nextToken());

            int b = Integer.parseInt(st.nextToken());

            graph[a].add(b);

            graph[b].add(a);
        }

        // Primer BFS
        int[] firstBFS = bfs(1, n);

        // Segundo BFS
        int[] secondBFS = bfs(firstBFS[0], n);

        // Imprimir diámetro
        System.out.println(secondBFS[1]);
    }
}