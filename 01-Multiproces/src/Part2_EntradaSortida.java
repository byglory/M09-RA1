import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Part2_EntradaSortida {

    public static void main(String[] args) {
        System.out.println("Part2");
        System.out.println("Sistema operatiu detectat: " + SO.nomSO());

        ProcessBuilder pb = new ProcessBuilder(SO.ordenar());
        
        pb.redirectErrorStream(true);

        try {
            Process proces = pb.start();

            PrintWriter writer = new PrintWriter(proces.getOutputStream());

            String[] fruites = {"plàtan", "poma", "albergínia", "cireres", "maduixa"};

            System.out.println("\nEnviem al procés 'sort':");
            
            for (String fruita : fruites) {
                System.out.println("-> " + fruita);
                writer.println(fruita);
            }
            
            writer.close();

            BufferedReader reader = new BufferedReader(new InputStreamReader(proces.getInputStream()));

            System.out.println("\nResposta del procés 'sort' (ordenat):");
            
            String linia;
            while ((linia = reader.readLine()) != null) {
                System.out.println("<- " + linia);
            }

            int codiRetorn = proces.waitFor();
            System.out.println("\nCodi de retorn: " + codiRetorn);

        } catch (IOException | InterruptedException e) {
            System.err.println("S'ha produït un error durant l'execució del procés.");
            e.printStackTrace();
        }
    }
}