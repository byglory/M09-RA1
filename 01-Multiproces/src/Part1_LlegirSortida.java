import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Part1_LlegirSortida {

    public static void main(String[] args) {
        System.out.println("Sistema operatiu detectat: " + SO.nomSO());
        System.out.println("=== Contingut del directori ===");

        ProcessBuilder pb = new ProcessBuilder(SO.llistarFitxers());
        
        
        pb.redirectErrorStream(true);

        try {
            Process proces = pb.start();

            BufferedReader reader = new BufferedReader(new InputStreamReader(proces.getInputStream()));
            String linia;
            while ((linia = reader.readLine()) != null) {
                System.out.println(linia);
            }

            int codiRetorn = proces.waitFor();
            System.out.println("\nEl procés ha acabat amb codi: " + codiRetorn);

        } catch (IOException | InterruptedException e) {
            System.err.println("S'ha produït un error durant l'execució del procés.");
            e.printStackTrace();
        }
    }
}