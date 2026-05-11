package com.mycompany.treediameter;

// Importamos las clases que vamos a utilizar
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class TreeDiameter {

    // Lista de adyacencia
    // Aquí vamos a guardar el árbol
    // Cada posición guarda los nodos conectados a ese nodo
    static ArrayList<Integer>[] graph;

    // Método BFS
    // Este método busca el nodo más lejano desde un nodo inicial
    public static int[] bfs(int startNode, int n) {

        // Cola usada por BFS para recorrer el árbol por niveles
        Queue<Integer> queue = new LinkedList<>();

        // Arreglo para saber si un nodo ya fue visitado
        boolean[] visited = new boolean[n + 1];

        // Arreglo para guardar las distancias
        // distance[i] = distancia desde startNode hasta i
        int[] distance = new int[n + 1];

        // Agregamos el nodo inicial a la cola
        queue.add(startNode);

        // Marcamos el nodo inicial como visitado
        visited[startNode] = true;

        // Variable para guardar el nodo más lejano encontrado
        int farthestNode = startNode;

        // Mientras la cola tenga elementos
        while (!queue.isEmpty()) {

            // Sacamos el primer nodo de la cola
            int currentNode = queue.poll();
            
            // ===== MOSTRAR NODO ACTUAL =====
            System.out.println("Nodo actual: " + currentNode);
            
            
            
            // Recorremos todos los vecinos del nodo actual
            for (int nextNode : graph[currentNode]) {

                
                // ===== MOSTRAR VECINO =====
                System.out.println("   Revisando vecino: " + nextNode);
                
                
                // Si el vecino todavía no ha sido visitado
                if (!visited[nextNode]) {

                    // Lo marcamos como visitado
                    visited[nextNode] = true;

                    // La distancia del vecino será
                    // la distancia del nodo actual + 1
                    distance[nextNode] = distance[currentNode] + 1;

                    // Agregamos el vecino a la cola
                    queue.add(nextNode);
                    
                       // ===== MOSTRAR DISTANCIA =====
                    System.out.println("   Distancia hasta "
                            + nextNode + ": "
                            + distance[nextNode]);

                    // Si encontramos una distancia mayor,
                    // actualizamos el nodo más lejano
                    if (distance[nextNode] > distance[farthestNode]) {

                        farthestNode = nextNode;
                        
                         // ===== MOSTRAR NUEVO NODO LEJANO =====
                        System.out.println("   Nuevo nodo más lejano: "
                                + farthestNode);
                        
                    }
                }
            }
        }

        // Retornamos:
        // posición 0 = nodo más lejano
        // posición 1 = distancia máxima encontrada
        return new int[]{farthestNode, distance[farthestNode]};
    }

    public static void main(String[] args) {

        // Scanner para leer los datos de entrada
        Scanner sc = new Scanner(System.in);

        // Leemos la cantidad de nodos
    //    int n = sc.nextInt();
    
      // Pedimos cantidad de nodos
        System.out.println("Ingrese cantidad de nodos:");

        
         //System.out.println("Ingrese cantidad de nodos:");//se agrega para provar y ver si si imprime
         int n = sc.nextInt();//que se escanee los datos que quiero ingresar 
         
         
        // Creamos el arreglo de listas
        graph = new ArrayList[n + 1];
        
        
        //System.out.println("Ingrese las conexiones:");//se agrego esta linea para provarlo

        // Inicializamos cada lista vacía
        for (int i = 1; i <= n; i++) {

            graph[i] = new ArrayList<>();
        }
        
         // Pedimos conexiones
        System.out.println("Ingrese las conexiones:");
        

        // Leemos las conexiones del árbol
        for (int i = 0; i < n - 1; i++) {

            // Nodo 1 de la conexión
            int a = sc.nextInt();

            // Nodo 2 de la conexión
            int b = sc.nextInt();

            // Como el árbol es bidireccional,
            // conectamos a con b
            graph[a].add(b);

            // Y también b con a
            graph[b].add(a);
            
             // ===== MOSTRAR CONEXIÓN =====
            System.out.println("Conexión agregada: "
                    + a + " <-> " + b);
        }

        // ===== MOSTRAR ÁRBOL =====
        System.out.println("\nLista de adyacencia:");

        for (int i = 1; i <= n; i++) {

            System.out.println(i + " -> " + graph[i]);
        }

        // Primer BFS
        System.out.println("\n===== PRIMER BFS =====");

        int[] firstBFS = bfs(1, n);

        // Mostrar resultado del primer BFS
        System.out.println("\nNodo más lejano encontrado: "
                + firstBFS[0]);

        // Segundo BFS
        System.out.println("\n===== SEGUNDO BFS =====");

        int[] secondBFS = bfs(firstBFS[0], n);

        // Resultado final
        System.out.println("\nEl diámetro del árbol es: "
                + secondBFS[1]);
    }
}
