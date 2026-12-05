package evaluadorriesgosoftware;

import java.util.Scanner;
/**
 *
 * @author ElYo
 */
class ModuloSoftware {
    private final String nombre;
    private final int cambiosRecientes;
    private final int defectosPrevios;
    private final int complejidad; // Escala de 1 a 10

    public ModuloSoftware(String nombre, int cambiosRecientes, int defectosPrevios, int complejidad) {
        this.nombre = nombre;
        this.cambiosRecientes = Math.max(0, cambiosRecientes);
        this.defectosPrevios = Math.max(0, defectosPrevios);
        this.complejidad = Math.min(10, Math.max(1, complejidad));
    }

    public int calcularPuntajeRiesgo() {
        int puntosCambios = Math.min(35, cambiosRecientes * 3);
        int puntosDefectos = Math.min(40, defectosPrevios * 8);
        int puntosComplejidad = complejidad * 2 + (complejidad / 2);
        return Math.min(100, puntosCambios + puntosDefectos + puntosComplejidad);
    }

    public String clasificarRiesgo() {
        int puntaje = calcularPuntajeRiesgo();
        if (puntaje >= 70) {
            return "ALTO";
        } else if (puntaje >= 40) {
            return "MEDIO";
        } else {
            return "BAJO";
        }
    }

    public String recomendarAccion() {
        String nivel = clasificarRiesgo();
        switch (nivel) {
            case "ALTO":
                return "Priorizar revision de codigo, pruebas unitarias completas y pruebas de regresion.";
            case "MEDIO":
                return "Aplicar pruebas funcionales enfocadas en los cambios recientes y validar entradas.";
            default:
                return "Mantener pruebas rutinarias y monitoreo normal en integracion.";
        }
    }

    public void mostrarReporte() {
        int puntaje = calcularPuntajeRiesgo();
        System.out.println("Modulo: " + nombre);
        System.out.println("Puntaje de riesgo: " + puntaje + "/100 | Nivel: " + clasificarRiesgo());
        System.out.println("Recomendacion: " + recomendarAccion());
        System.out.println("--------------------------------------------------");
    }
}

public class EvaluadorRiesgoSoftware {
    public static void main(String[] args) {
        System.out.println("=== Evaluador Predictivo de Riesgo de Software ===");
        ModuloSoftware[] casosPrueba = {
            new ModuloSoftware("AutenticacionUsuario", 12, 5, 8),
            new ModuloSoftware("ReportesPDF", 4, 1, 4),
            new ModuloSoftware("CatalogoConstantes", 1, 0, 2)
        };

        for (ModuloSoftware modulo : casosPrueba) {
            modulo.mostrarReporte();
        }

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Desea evaluar un modulo adicional? (s/n): ");
            String respuesta = scanner.nextLine().trim().toLowerCase();
            
            if (respuesta.equals("s")) {
                System.out.print("Nombre del modulo: ");
                String nombre = scanner.nextLine().trim();
                System.out.print("Numero de cambios recientes: ");
                int cambios = Integer.parseInt(scanner.nextLine().trim());
                System.out.print("Numero de defectos previos: ");
                int defectos = Integer.parseInt(scanner.nextLine().trim());
                System.out.print("Complejidad estimada (1 a 10): ");
                int complejidad = Integer.parseInt(scanner.nextLine().trim());
                
                ModuloSoftware personalizado = new ModuloSoftware(nombre, cambios, defectos, complejidad);
                System.out.println("\nResultado de la evaluacion:");
                personalizado.mostrarReporte();
            }
        }
    }
}