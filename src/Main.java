//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;

public class ColaPrioridad {
    public static void main(String[] args) {

        Trabajo a = new Trabajo(3, 2, 2);
        Trabajo b = new Trabajo(1, 4, 3);
        Trabajo c = new Trabajo(3, 0, 1);
        Trabajo d = new Trabajo(4, 1, 3);
        Trabajo e = new Trabajo(2, 3, 4);

        List<Trabajo> lista = Arrays.asList(c, a, b, d, e);

        System.out.println("Orden Prioridad (no expropiativo): " + lista);

        float inicioC = 0;
        float esperaC = inicioC - c.getLlegada();
        float finC = inicioC + c.getRafaga();

        float inicioA = finC;
        float esperaA = inicioA - a.getLlegada();
        float finA = inicioA + a.getRafaga();

        float inicioB = finA;
        float esperaB = inicioB - b.getLlegada();
        float finB = inicioB + b.getRafaga();

        float inicioD = finB;
        float esperaD = inicioD - d.getLlegada();
        float finD = inicioD + d.getRafaga();

        float inicioE = finD;
        float esperaE = inicioE - e.getLlegada();
        float finE = inicioE + e.getRafaga();

        float tiempoMedioEspera = (esperaC + esperaA + esperaB + esperaD + esperaE) / 5;
        float tiempoMedioRetorno = (finC + finA + finB + finD + finE) / 5;

        System.out.println("\n--TIEMPOS DE ESPERA--");
        System.out.println("C: " + esperaC + " ut");
        System.out.println("A: " + esperaA + " ut");
        System.out.println("B: " + esperaB + " ut");
        System.out.println("D: " + esperaD + " ut");
        System.out.println("E: " + esperaE + " ut");

        System.out.println("\n--TIEMPOS DE RETORNO--");
        System.out.println("C: " + finC + " ut");
        System.out.println("A: " + finA + " ut");
        System.out.println("B: " + finB + " ut");
        System.out.println("D: " + finD + " ut");
        System.out.println("E: " + finE + " ut");

        System.out.println("\nTiempo medio de espera: " + tiempoMedioEspera + " ut");
        System.out.println("Tiempo medio de retorno: " + tiempoMedioRetorno + " ut");
    }
}