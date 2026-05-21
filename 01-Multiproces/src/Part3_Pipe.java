import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;

public class Part3_Pipe {

    public static void main(String[] args) {
        System.out.println("Part3");
        System.out.println("Sistema operatiu detectat: " + SO.nomSO());
        System.out.println("=== Fitxers .java trobats ===");

        ProcessBuilder pb1 = new ProcessBuilder(SO.llistarFitxers());
        pb1.directory(new File("./src"));

        ProcessBuilder pb2 = new ProcessBuilder(SO.filtrar(".java"));

        try {
            List<ProcessBuilder> builders = Arrays.asList(pb1, pb2);
            
            List<Process> pipeline = ProcessBuilder.startPipeline(builders);

            Process ultimProces = pipeline.get(pipeline.size() - 1);

            BufferedReader reader = new BufferedReader(new InputStreamReader(ultimProces.getInputStream()));
            String linia;
            while ((linia = reader.readLine()) != null) {
                System.out.println(linia);
            }

            for (Process p : pipeline) {
                p.waitFor();
            }

            System.out.println("\nPipeline completat.");

        } catch (IOException | InterruptedException e) {
            System.err.println("S'ha produït un error en l'execució de la pipeline.");
            e.printStackTrace();
        }
    }
}