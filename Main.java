//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    pilaCE elementos = new pilaCE();
    int opcion;
    String adicion;
    do {
        System.out.println("Buen día, bienvenido al menú de la lista elementos. ");
        System.out.println("Por favor, ingrese un dígito: ");
        System.out.println("1. Realizar un peek. ");
        System.out.println("2. Realizar un push. ");
        System.out.println("3. Realizar un pop. ");
        System.out.println("4. Salir del menú. ");

        opcion = scan.nextInt();
        scan.nextLine();

        switch (opcion) {
            case 1 -> {
                System.out.println("Observe el último elemento de la lista: ");
               System.out.println(elementos.peek());
            }
            case 2 -> {
                System.out.println("Agregué el nuevo elemento a la lista: ");
                adicion = scan.nextLine();
                elementos.push(adicion);
                System.out.println("El nuevo elemento" + adicion + "se ha agregado a la pila satisfactoriamente. ");
            }
            case 3 -> {
                System.out.println("Elimine el último elemento de la lista: ");
                System.out.println(elementos.pop());
                System.out.println("El último elemento de la pila se ha elimnado satisfactoriamente. ");
            }
            case 4 -> {
                System.out.println("Ha salido del sistema.");
                break;
            }
            default -> System.out.println("Por favor elija una opción de las anteriormente mostradas.");
        }
    } while (opcion != 4);
}
