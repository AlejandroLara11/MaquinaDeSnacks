import java.util.ArrayList;
import java.util.List;

public class Snacks {
    public static final List<Snack> snacks;

    //bloque estatico inicializador
    static {
        snacks = new ArrayList<>();
        snacks.add(new Snack("papas", 20));
        snacks.add(new Snack("refresco", 25));
        snacks.add(new Snack("sandwich", 40));
    }

    public static void agregarSnack(Snack snack){
        snacks.add(snack);
    }

    public static void mostrarSnacks(){
        System.out.println("SNACKS DISPONIBLES: ");
        for (Snack elemento : snacks) {
            System.out.println(elemento);
        }
    }

    public static List<Snack> getSnacks(){
        return snacks;
    }

}
