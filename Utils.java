import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Utils {
    
    public static String leerTexto(String mensaje) {
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
            System.out.print(mensaje);
            return in.readLine();
        } catch (Exception e) {
            return "n";
        }
    }
    
    public static void pulsaIntro(String mensaje) {
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
            System.out.println(mensaje);
            in.readLine();
        } catch (Exception e) {
        }
    }
}