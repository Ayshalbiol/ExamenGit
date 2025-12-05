import java.util.Scanner;

public class MenuGeometria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("=== MENÚ DE GEOMETRÍA ===");
            System.out.println("1. Área de triángulo");
            System.out.println("2. Área de círculo");
            System.out.println("3. Área de cono");
            System.out.println("4. Área de cilindro");
            System.out.println("5. Volumen de esfera");
            System.out.println("6. Salir");
            System.out.print("Ingrese su opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la base del triángulo: ");
                    double base = sc.nextDouble();
                    System.out.print("Ingrese la altura del triángulo: ");
                    double altura = sc.nextDouble();
                    double areaTriangulo = (base * altura) / 2;
                    System.out.println("Área del triángulo: " + areaTriangulo);
                    break;
                case 2:
                    System.out.print("Ingrese el radio del círculo: ");
                    double radioCirculo = sc.nextDouble();
                    double areaCirculo = Math.PI * Math.pow(radioCirculo, 2);
                    System.out.println("Área del círculo: " + areaCirculo);
                    break;
                case 3:
                    System.out.print("Ingrese el radio del cono: ");
                    double radioCono = sc.nextDouble();
                    System.out.print("Ingrese la altura del cono: ");
                    double alturaCono = sc.nextDouble();
                    double generatriz = Math.sqrt(Math.pow(radioCono, 2) + Math.pow(alturaCono, 2));
                    double areaCono = Math.PI * radioCono * (radioCono + generatriz);
                    System.out.println("Área del cono: " + areaCono);
                    break;
                case 4:
                    System.out.print("Ingrese el radio del cilindro: ");
                    double radioCilindro = sc.nextDouble();
                    System.out.print("Ingrese la altura del cilindro: ");
                    double alturaCilindro = sc.nextDouble();
                    double areaCilindro = 2 * Math.PI * radioCilindro * (radioCilindro + alturaCilindro);
                    System.out.println("Área del cilindro: " + areaCilindro);
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
            System.out.println();
        } while (opcion != 6);

        sc.close();
    }
}
