public class MAIN {
    public static void main(String[] args) {
        System.out.println("hola");

        // como mostrar() es static, puedo llamarlo sin crear objeto
        Menu_1.mostrar(); //este no tiene espacio porque use print en ves de println
        //genero espacio
        System.out.println();
        System.out.println();
        System.out.println("Espacio");
        System.out.println();
        // esta no es estatic,
        Clase_Menu_2 menu2 = new Clase_Menu_2();
        menu2.mostrar();
    }
}