import java.io.*;

public class Main {

    public static void main(String[] args) {

        BinaryTreeImplementation<String, String> tree = new BinaryTreeImplementation<>();

        //  Leer diccionario
        try (BufferedReader br = new BufferedReader(new FileReader("diccionario.txt"))) {
            String line;

            while ((line = br.readLine()) != null) {
                line = line.replace("(", "").replace(")", "");
                String[] parts = line.split(",");

                String french = parts[0].trim().toLowerCase();
                String spanish = parts[1].trim().toLowerCase();

                tree.insert(french, spanish);
            }

        } catch (IOException e) {
            System.out.println("Error leyendo diccionario");
        }

        //  Mostrar en orden
        System.out.println("Diccionario ordenado:");
        tree.inOrder();

        //  Traducir texto
        System.out.println("\nTraducción:");

        try (BufferedReader br = new BufferedReader(new FileReader("texto.txt"))) {
            String line;

            while ((line = br.readLine()) != null) {

                String[] words = line.split(" ");

                for (String word : words) {

                    String clean = word.toLowerCase().replaceAll("[^a-zA-Z]", "");

                    String translation = tree.search(clean);

                    if (translation == null) {
                        System.out.print("*" + word + "* ");
                    } else {
                        System.out.print(translation + " ");
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error leyendo texto");
        }
    }
}