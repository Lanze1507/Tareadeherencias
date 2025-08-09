import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Alumno JoseCarlos = new Alumno("0909-24-1234");
        Alumno ElPresi = new Alumno("0909-24-14251");
        Alumno Armando = new Alumno("0909-24-1239");
        Alumno Eduardo = new Alumno("0909-24-1235");
        Alumno Jibion = new Alumno("0909-24-1236");

        int JoseCarlosEdad = 20;
        int ElPresiEdad = 13;
        int ArmandoEdad = 19;
        int EduardoEdad = 9;
        int JibionEdad = 11;

        System.out.println(ElPresi.getCarne());
        System.out.println(JoseCarlos.getCarne());
        System.out.println(Armando.getCarne());
        System.out.println(Eduardo.getCarne());
        System.out.println(Jibion.getCarne());

        // crear recomendaciones y mostrarlas
        RecomendacionPorEdad recomendacionPorEdad1 = new RecomendacionPorEdad(JoseCarlosEdad);
        RecomendacionPorEdad recomendacionPorEdad2 = new RecomendacionPorEdad(ElPresiEdad);
        RecomendacionPorEdad recomendacionPorEdad3 = new RecomendacionPorEdad(ArmandoEdad);
        RecomendacionPorEdad recomendacionPorEdad4 = new RecomendacionPorEdad(EduardoEdad);
        RecomendacionPorEdad recomendacionPorEdad5 = new RecomendacionPorEdad(JibionEdad);

        System.out.println("Películas recomendadas para Jose Carlos: " + recomendacionPorEdad1.obtenerPorEdad());
        System.out.println("Películas recomendadas para ElPresi: " + recomendacionPorEdad2.obtenerPorEdad());
        System.out.println("Películas recomendadas para Armando: " + recomendacionPorEdad3.obtenerPorEdad());
        System.out.println("Películas recomendadas para Eduardo: " + recomendacionPorEdad4.obtenerPorEdad());
        System.out.println("Películas recomendadas para Jibion: " + recomendacionPorEdad5.obtenerPorEdad());

        // para pedir nuevo alumno
        System.out.println("Ingrese el carné de un nuevo alumno:");
        Scanner sc = new Scanner(System.in);
        Alumno Lesly = new Alumno(sc.next());
        System.out.println("Se ha registrado el alumno con carné: " + Lesly.getCarne());
        sc.close();
    }
}
