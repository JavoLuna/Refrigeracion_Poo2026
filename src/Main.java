import java.util.ArrayList;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Refrigerador refrigerador = new Refrigerador();
        refrigerador.agregarProducto(new ProductoFresco("2026-05-10", "Argentina", 101, "2026-04-01", 5));
        refrigerador.agregarProducto(new ProductoRefrigerado("2026-06-20", "España", 210, "2026-03-15", 9988));
        refrigerador.agregarProducto(new ProductoRefrigerado("2026-06-25", "Argentina", 245, "2026-03-20", 7766));
        refrigerador.agregarProducto(new ProductoCongelado("2027-01-01", "Chile", 501, "2026-01-10", -18.5));
        menu(refrigerador);
    }

    private static void menu(Refrigerador refrigerador) {
        Producto p;
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        ArrayList<Producto> lista;

        while(opcion != 4){
            System.out.println("\nElija la opción: \n1. Información por pais " +
                    "\n2. informacion de refrigerados por lotes \n3. cantidad de frescos");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    System.out.println("Ingrese el pais");
                    String pais = sc.nextLine();
                    lista = refrigerador.buscarPorPais(pais);
                    if (lista.isEmpty()) {
                        System.out.println("No hay datos de ese país");
                    } else {
                        for (Producto p1 : lista) {
                            System.out.println(p1.toString());
                        }
                    }
                    break;
                case 2:
                    System.out.println("Ingrese el lote inicial");
                    int loteIn = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Ingrese el lote  final");
                    int loteF = sc.nextInt();
                    sc.nextLine();
                    lista = refrigerador.buscarRegrigeradosLote(loteIn, loteF);
                    if (lista.isEmpty()) {
                        System.out.println("Lote vacio");
                    } else {
                        for (Producto p1 : lista) {
                            System.out.println(p1.toString());
                        }
                    }
                    break;
                case 3:
                    System.out.println("Cantidad de frescos " + refrigerador.cantidadFrescos());
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Opción incorrecta");
                    break;
            }
        }
    }
}

