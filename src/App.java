public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduce un número para convertir a Morse: ");
        int num = Integer.parseInt(System.console().readLine());

        String morse = Funciones.ConvertitaMorse(num);

        System.out.println("Resultado:");
        System.out.println(num + " --> " + morse);

        
    }
}
