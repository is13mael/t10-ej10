import java.util.HashMap;

public class App {
    public static void main(String[] args) throws Exception {
        HashMap <String, String> diccionario = new HashMap<>();

        diccionario.put("gato", "cat");
        diccionario.put("perro", "dog");
        diccionario.put("casa", "house");
        diccionario.put("coche", "car");
        diccionario.put("rojo", "red");
        diccionario.put("verde", "green");
        diccionario.put("azul", "blue");
        diccionario.put("libro", "book");
        diccionario.put("mesa", "table");
        diccionario.put("silla", "chair");
        diccionario.put("agua", "water");
        diccionario.put("fuego", "fire");
        diccionario.put("tierra", "earth");
        diccionario.put("aire", "air");
        diccionario.put("sol", "sun");
        diccionario.put("luna", "moon");
        diccionario.put("estrella", "star");
        diccionario.put("hombre", "man");
        diccionario.put("mujer", "woman");
        diccionario.put("niño", "boy");

        System.out.print("Introduce una palabra en español: ");
        String palabra = System.console().readLine();

        if (diccionario.containsKey(palabra)) {
            System.out.println("Traducción: " + diccionario.get(palabra));
        }else{
            System.out.println("La palabra no esta en el diccionario.");
        }

    }
}
