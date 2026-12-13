package com.example.vima_educare;

import java.util.Locale;

public class DatosDiccionario {
    // Los 60 términos se guardan directamente en orden alfabético.
    public static Termino[] obtenerTerminos() {
        return new Termino[]{
            new Termino("Anamnesis", "", "Recopilación de información sobre la salud, antecedentes y motivo de consulta de una persona."),
            new Termino("Anatomía", "", "Ciencia que estudia la estructura del cuerpo y sus partes."),
            new Termino("Antisepsia", "", "Aplicación de sustancias antisépticas sobre tejidos vivos para reducir microorganismos."),
            new Termino("Arteria", "", "Vaso sanguíneo que conduce la sangre desde el corazón hacia otras partes del organismo."),
            new Termino("Asepsia", "", "Conjunto de medidas destinadas a evitar la contaminación por microorganismos."),
            new Termino("Auscultación", "", "Técnica que consiste en escuchar los sonidos internos del organismo, generalmente mediante un estetoscopio."),
            new Termino("Bioseguridad", "", "Medidas destinadas a prevenir o reducir los riesgos asociados a agentes peligrosos."),
            new Termino("Capilar", "", "Vaso sanguíneo de pequeño tamaño donde se intercambian sustancias entre la sangre y los tejidos."),
            new Termino("Célula", "", "Unidad estructural y funcional básica de los seres vivos."),
            new Termino("Cianosis", "", "Coloración azulada o violácea de la piel o mucosas, que puede relacionarse con problemas de oxigenación o circulación."),
            new Termino("Confort", "", "Estado de comodidad y bienestar físico o emocional de la persona."),
            new Termino("Contaminación", "", "Presencia de agentes potencialmente perjudiciales en personas, objetos o ambientes."),
            new Termino("Curación", "", "Conjunto de cuidados destinados a proteger una herida y favorecer su recuperación."),
            new Termino("Deambulación", "", "Acción de caminar, de manera independiente o con asistencia."),
            new Termino("Decúbito dorsal", "Supino", "Posición en la que la persona permanece acostada boca arriba."),
            new Termino("Decúbito lateral", "", "Posición en la que la persona permanece acostada sobre uno de sus lados."),
            new Termino("Decúbito prono", "Ventral", "Posición en la que la persona permanece acostada boca abajo."),
            new Termino("Desinfección", "", "Proceso que elimina muchos microorganismos patógenos de objetos y superficies, sin garantizar la eliminación de todas las esporas."),
            new Termino("Diagnóstico", "", "Identificación de una enfermedad, condición o problema de salud mediante una valoración profesional."),
            new Termino("Disnea", "", "Sensación de dificultad para respirar."),
            new Termino("Dosis", "", "Cantidad de medicamento indicada para una administración."),
            new Termino("Edema", "", "Hinchazón causada por acumulación de líquido en los tejidos."),
            new Termino("EPP", "Equipo de protección personal", "Equipo de protección personal. Elementos que protegen frente a determinados riesgos."),
            new Termino("Esterilización", "", "Proceso que elimina todas las formas viables de vida microbiana, incluidas las esporas bacterianas."),
            new Termino("Fármaco", "", "Sustancia activa que produce efectos biológicos y puede emplearse con fines terapéuticos, preventivos o diagnósticos."),
            new Termino("Fiebre", "", "Elevación de la temperatura corporal asociada a un aumento del punto de regulación térmica del organismo."),
            new Termino("Fisiología", "", "Ciencia que estudia el funcionamiento del organismo y sus componentes."),
            new Termino("Frecuencia cardíaca", "FC", "Número de latidos del corazón por minuto."),
            new Termino("Frecuencia respiratoria", "FR", "Número de respiraciones realizadas en un minuto."),
            new Termino("Hemoglobina", "Hb", "Proteína de los glóbulos rojos que transporta principalmente oxígeno."),
            new Termino("Hidratación", "", "Mantenimiento de una cantidad adecuada de agua en el organismo."),
            new Termino("Higiene corporal", "", "Cuidados destinados a mantener limpio el cuerpo y proteger la salud."),
            new Termino("Higiene de manos", "", "Conjunto de acciones destinadas a limpiar las manos y reducir la transmisión de microorganismos."),
            new Termino("Hipertensión arterial", "HTA", "Elevación persistente de la presión arterial según criterios clínicos establecidos."),
            new Termino("Hipotensión arterial", "", "Presión arterial anormalmente baja en relación con el contexto clínico de la persona."),
            new Termino("Hipoxemia", "", "Disminución anormal del nivel de oxígeno en la sangre arterial."),
            new Termino("Hipoxia", "", "Disponibilidad insuficiente de oxígeno en los tejidos para satisfacer sus necesidades."),
            new Termino("Homeostasis", "", "Capacidad del organismo para mantener condiciones internas relativamente estables."),
            new Termino("Infusión intravenosa", "", "Administración de líquidos o medicamentos a través de una vena durante un periodo determinado."),
            new Termino("Inyección", "", "Introducción de una sustancia en el organismo mediante una aguja y un dispositivo adecuado."),
            new Termino("Lesión por presión", "", "Daño localizado en la piel o tejidos subyacentes causado por presión o por presión combinada con cizallamiento."),
            new Termino("Movilización", "", "Actividades destinadas a facilitar el movimiento o los cambios de posición del paciente."),
            new Termino("Órgano", "", "Estructura formada por distintos tejidos que cumple una o varias funciones específicas."),
            new Termino("Posición de Fowler", "", "Posición en cama con la cabeza y el tronco elevados, en distintos grados."),
            new Termino("Precauciones estándar", "", "Medidas básicas de prevención de infecciones aplicables a la atención de todos los pacientes."),
            new Termino("Prescripción", "", "Indicación de un tratamiento emitida por un profesional autorizado."),
            new Termino("Presión arterial", "PA / TA", "Presión que ejerce la sangre sobre las paredes de las arterias."),
            new Termino("Pulso", "", "Onda de presión arterial producida por la actividad cardíaca que puede percibirse en determinadas arterias."),
            new Termino("Punzocortante", "", "Objeto con punta o filo capaz de producir lesiones por punción o corte."),
            new Termino("Signo", "", "Manifestación de una condición de salud que puede observarse o medirse objetivamente."),
            new Termino("Signos vitales", "", "Parámetros que reflejan funciones esenciales del organismo."),
            new Termino("Síntoma", "", "Manifestación de una condición de salud percibida y referida por la persona."),
            new Termino("SpO₂", "Saturación periférica de oxígeno", "Saturación periférica de oxígeno. Estimación de la saturación arterial obtenida mediante pulsioximetría."),
            new Termino("Tejido", "", "Conjunto organizado de células y sus componentes que cumplen funciones comunes."),
            new Termino("Temperatura corporal", "", "Medida del estado térmico del organismo."),
            new Termino("Vena", "", "Vaso sanguíneo que conduce la sangre de regreso al corazón."),
            new Termino("Vía intramuscular", "IM", "Administración de medicamentos en el tejido muscular."),
            new Termino("Vía intravenosa", "IV", "Administración de sustancias directamente en una vena."),
            new Termino("Vía oral", "VO", "Administración de medicamentos por la boca para ser ingeridos."),
            new Termino("Vía subcutánea", "SC", "Administración de sustancias en el tejido situado debajo de la piel.")
        };
    }

    // Comparar palabras sin distinguir mayúsculas, tildes o SpO₂/SpO2.
    public static String normalizar(String texto) {
        return texto.trim().toLowerCase(Locale.ROOT)
                .replace('á', 'a').replace('é', 'e')
                .replace('í', 'i').replace('ó', 'o')
                .replace('ú', 'u').replace('ü', 'u')
                .replace('₂', '2');
    }
}
