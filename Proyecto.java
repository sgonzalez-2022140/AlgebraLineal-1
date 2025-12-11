import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


public class Proyecto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<Integer, Character> dic = new HashMap<>();

        dic.put(0, 'A');
        dic.put(1, 'B');
        dic.put(2, 'C');
        dic.put(3, 'D');
        dic.put(4, 'E');
        dic.put(5, 'F');
        dic.put(6, 'G');
        dic.put(7, 'H');
        dic.put(8, 'I');
        dic.put(9, 'J');
        dic.put(10, 'K');
        dic.put(11, 'L');
        dic.put(12, 'M');
        dic.put(13, 'N');
        dic.put(14, 'O');
        dic.put(15, 'P');
        dic.put(16, 'Q');
        dic.put(17, 'R');
        dic.put(18, 'S');
        dic.put(19, 'T');
        dic.put(20, 'U');
        dic.put(21, 'V');
        dic.put(22, 'W');
        dic.put(23, 'X');
        dic.put(24, 'Y');
        dic.put(25, 'Z');

        dic.put(26, '.');
        dic.put(27, ',');
        dic.put(28, ' '); 

        System.out.println("========================================");
        System.out.println("   Seleccione el tamaño de la matriz");
        System.out.println("   Ejemplo: 2 = 2x2, 3 = 3x3, 4 = 4x4...");
        System.out.println("========================================");
        System.out.print("Ingrese el tamaño de la matriz: ");

        int n = sc.nextInt(); 

        System.out.println("\nHas elegido una matriz de " + n + "x" + n);


        System.out.println("=== Diccionario completo ===");
        for (int key : dic.keySet()) {
            System.out.println("id = " + key + "  value = " + dic.get(key));
        }

        // Ejemplo de acceso
        System.out.println("\nEl valor con id=16 es: " + dic.get(16)); 
    }
}
