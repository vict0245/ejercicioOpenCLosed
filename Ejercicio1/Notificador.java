package Ejercicio1;

// RETO: El equipo de infraestructura ahora exige alertas por "WhatsApp" y "SMS" URGENTEEE.
// ¿Cómo reestructurarías este código para cumplir con OCP y no usar más IFs?
// 🔥 REQUERIMIENTO URGENTE: El servidor de base de datos se cayó.
// El jefe exige que se envíe las alertas de inmediato.

public class Notificador {
    public void enviarAlerta(String mensaje, String canal) {
        if (canal.equalsIgnoreCase("Email")) {
            System.out.println("📧 Enviando Email: " + mensaje);
            // Lógica compleja de conexión SMTP...
        } else if (canal.equalsIgnoreCase("Slack")) {
            System.out.println("💬 Posteando en canal de Slack: " + mensaje);
            // Lógica de Webhooks de Slack...
        }
    }
}