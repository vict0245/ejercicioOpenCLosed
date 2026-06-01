package Ejercicio2;

// 🏋️ RETO: El equipo de expansión exige integrar los impuestos de "Chile" y "Brasil" URGENTEEE.
// ¿Cómo reestructurarías este código para cumplir con OCP y no usar más SWITCH/IFs?
// 🔥 REQUERIMIENTO URGENTE: Las operaciones en Brasil ya empezaron y las facturas salen sin impuesto.
// El jefe exige que se envíe la lógica de producción de inmediato.

public class CalculadorImpuestos {
    public double calcularTotalConImpuesto(double precioBase, String pais) {
        double impuesto = 0;

        switch (pais.toUpperCase()) {
            case "COLOMBIA":
                impuesto = precioBase * 0.19; // IVA 19%
                break;
            case "ARGENTINA":
                impuesto = precioBase * 0.21; // IVA 21%
                break;
            case "MEXICO":
                impuesto = precioBase * 0.16; // IVA 16%
                break;
            default:
                throw new IllegalArgumentException("País no soportado");
        }
        return precioBase + impuesto;
    }
}
