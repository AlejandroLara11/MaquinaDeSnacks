import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MaquinaSnacks {
    public static void main(String[] args) {
        maquinaSnacks();
    }

    public static void maquinaSnacks(){

        var bandera_salida = false;
        var sc = new Scanner(System.in);
        List<Snack> productos = new ArrayList<>();

        System.out.println("Maquina de Snacks");
        Snacks.mostrarSnacks();

        while(!bandera_salida){
            try{
                var opcion = mostrarMenu(sc);
                bandera_salida = ejecutarOpcion(opcion, sc, productos);
            }catch(Exception e){
                System.out.println("OCURRIO UN ERROR: " + e.getMessage());
            }
            finally {
                System.out.println();
            }
        }
    }

    private static int mostrarMenu(Scanner sc){
        System.out.print("-------Menu Principal-------" +
                "\n1. Comprar Snack" +
                "\n2. Mostrar ticket" +
                "\n3. Agregar Snack" +
                "\n4. Salir" +
                "\nElige una opcion:\s");
        return Integer.parseInt(sc.nextLine());
    }

    private static boolean ejecutarOpcion(int opcion, Scanner sc, List<Snack> productos){

        var salir = false;
        switch (opcion){
            case 1: comprarSnack(sc, productos);
            break;
            case 2: mostrarTicket(productos);
            break;
            case 3: agregarSnack(sc);
            break;
            case 4:
                System.out.println("Gracias por su visita... ");
                salir = true;
            break;
            default:
                System.out.println("Opcion invalida " +  opcion);
        }
        return salir;
    }

    private static void comprarSnack(Scanner sc, List<Snack> productos){
        System.out.print("Que snack deseas agregar: (ID): ");
        int idSnack = Integer.parseInt(sc.nextLine());
        var snackEncontrado = false;
        for (var snack : Snacks.getSnacks()){
            if(idSnack ==  snack.getIdSnack()) {
                productos.add(snack);
                snackEncontrado = true;
                System.out.println("Snack agregado!" + snack);
                break;
            }
        }
        if(!snackEncontrado){
            System.out.println("Snack no encontrado!" + idSnack);
        }
    }

    private static void mostrarTicket(List<Snack> productos){
        var total = 0;
        var ticket = "\t***Ticket de venta***";
        for(Snack snack : productos){
            total += snack.getPrice();
            ticket += "\n -" + snack.getName() + "  $" + snack.getPrice();
        }
        System.out.print(ticket + "\n\tTotal de su compra: $" + total);
    }

    private static void agregarSnack(Scanner sc){
        System.out.println("Ingrese el nombre del snack: ");
        String name = sc.nextLine();
        System.out.println("Ingrese el precio del snack: ");
        var precio = Double.parseDouble(sc.nextLine());
        Snacks.agregarSnack(new Snack(name, precio));
        System.out.println("Snack agregado!");
        Snacks.mostrarSnacks();
    }

}

