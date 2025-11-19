
package Huffman;

/**
 *
 * @author ICA
 */

import java.util.*;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class Huffman {

    public static class Node implements Comparable<Node> {
        int id;
        int freq;
        Node left, right;

        Node(int id, int freq) {
            this.id = id;
            this.freq = freq;
        }

        Node(int id, int freq, Node left, Node right) {
            this.id = id;
            this.freq = freq;
            this.left = left;
            this.right = right;
        }

        @Override
        public int compareTo(Node o) {
            return Integer.compare(this.freq, o.freq);
        }
    }

    public static Node construyeHuffman(char[] alphabet, int[] freq) {
        PriorityQueue<Node> pq = new PriorityQueue<>();

        for (int i = 0; i < alphabet.length; i++)
            pq.add(new Node(i, freq[i]));

        int nextId = alphabet.length;

        while (pq.size() > 1) {
            Node x = pq.poll();
            Node y = pq.poll();
            Node parent = new Node(nextId++, x.freq + y.freq, x, y);
            pq.add(parent);
        }

        return pq.poll();
    }

    public static void generaCodigo(Node root, String code, String[] table) {
        if (root.left == null && root.right == null) {
            table[root.id] = code;
            return;
        }
        generaCodigo(root.left, code + "0", table);
        generaCodigo(root.right, code + "1", table);
    }

    public static String codifica(String text, Map<Character, String> codeMap) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray())
            sb.append(codeMap.get(c) + " ");
        return sb.toString();
    }

    public static String decodifica(String encoded, char[] alphabet, String[] codes) {

    Map<String, Character> reverseMap = new HashMap<>();
    for (int i = 0; i < alphabet.length; i++) {
        reverseMap.put(codes[i], alphabet[i]);
    }

    StringBuilder sb = new StringBuilder();

    String[] tokens = encoded.trim().split("\\s+");

    for (String token : tokens) {
        if (reverseMap.containsKey(token)) {
            sb.append(reverseMap.get(token));
        } else {
            sb.append('?');
        }
    }

    return sb.toString();
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre del archivo de entrada: ");
        String fileName = sc.nextLine()+".txt";

        List<String> lines = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null)
                lines.add(line);
        } catch (Exception e) {
            System.out.println("Error al leer el archivo. Verifica el nombre.");
            return;
        }

        if (lines.size() < 4) {
            System.out.println("El archivo debe contener 4 lineas.");
            return;
        }

        String[] symbols = lines.get(0).trim().split(" ");
        String[] freqStr = lines.get(1).trim().split(" ");
        String textToEncode = lines.get(2);
        String textToDecode = lines.get(3); 

        int n = symbols.length;

        char[] alphabet = new char[n];
        int[] freq = new int[n];

        for (int i = 0; i < n; i++)
            alphabet[i] = symbols[i].charAt(0);

        for (int i = 0; i < n; i++)
            freq[i] = Integer.parseInt(freqStr[i]);


        long t0 = System.nanoTime();
        Node raiz = construyeHuffman(alphabet, freq);

        String[] codes = new String[n];
        generaCodigo(raiz, "", codes);
        long t1 = System.nanoTime();

        Map<Character, String> codeMap = new HashMap<>();
        for (int i = 0; i < n; i++)
            codeMap.put(alphabet[i], codes[i]);


        long t2 = System.nanoTime();
        String encoded = codifica(textToEncode, codeMap);
        long t3 = System.nanoTime();


        String decodedFromFile = decodifica(textToDecode, alphabet, codes);


        System.out.println("\n--- RESULTADOS ---\n");

        System.out.println("Alfabeto:");
        for (char c : alphabet) System.out.print(c + " ");
        System.out.println("\n");

        System.out.println("Codigos Huffman:");
        for (int i = 0; i < n; i++)
            System.out.println(alphabet[i] + " : " + codes[i]);
        System.out.println();

        int bitsHuffman = encoded.length();
        int bitsUTF8 = textToEncode.getBytes(StandardCharsets.UTF_8).length * 8;
       
        System.out.println("Bits codificados Huffman: " + bitsHuffman);
        System.out.println("Bits usando UTF-8: " + bitsUTF8);
        System.out.println();
        
        System.out.println("Texto original a codificar: " + textToEncode);
        System.out.println("Texto codificado: " + encoded);
        System.out.println();
        
        System.out.println("Tiempo construccion Huffman (ns): " + (t1 - t0));
        System.out.println("Tiempo codificacion (ns): " + (t3 - t2));
        System.out.println();

        System.out.println("Texto decodificado desde la linea 4:");
        System.out.println(decodedFromFile);
    }

}