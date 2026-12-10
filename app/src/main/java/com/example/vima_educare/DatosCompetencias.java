package com.example.vima_educare;

// Propuestas educativas: no son denominaciones curriculares oficiales.
public class DatosCompetencias {
    public static final String EXTRA_MODULO = "modulo";
    public static final String EXTRA_COMPETENCIA = "competencia";
    public static final int[] NOMBRES = {R.string.vima_carrera_modulo_01, R.string.vima_carrera_modulo_02, R.string.vima_carrera_modulo_03};
    public static final int[] ETIQUETAS = {R.string.vima_cat_mp01, R.string.vima_cat_mp02, R.string.vima_cat_mp03};
    public static final int[] DESCRIPCIONES = {R.string.vima_cat_mp01_desc, R.string.vima_cat_mp02_desc, R.string.vima_cat_mp03_desc};
    public static final int[] SEMESTRES = {R.string.vima_cat_mp01_semestres, R.string.vima_cat_mp02_semestres, R.string.vima_cat_mp03_semestres};
    public static final int[] CANTIDADES = {R.string.vima_cat_mp01_cantidad, R.string.vima_cat_mp02_cantidad, R.string.vima_cat_mp03_cantidad};
    public static final int[] FOTOS = {R.drawable.foto_modulo_01, R.drawable.foto_modulo_02, R.drawable.foto_modulo_03};
    public static final int[] FONDOS = {R.drawable.bg_tarjeta_carrera, R.drawable.bg_tarjeta_aprende, R.drawable.bg_tarjeta_practica};
    public static final int[] CIRCULOS = {R.drawable.bg_circulo_carrera, R.drawable.bg_circulo_aprende, R.drawable.bg_circulo_practica};
    public static final int[] COLORES = {R.color.vima_carrera_icono, R.color.vima_aprende_icono, R.color.vima_practica_icono};
    public static final int[] SEPARADORES = {R.color.vima_carrera_circulo, R.color.vima_aprende_circulo, R.color.vima_practica_circulo};

    private static final Competencia[][] DATOS = {
        {
            new Competencia("Promoción y educación para la salud",
                    "Comprende el papel de la educación y la promoción de hábitos saludables en la comunidad.",
                    "• Identificar necesidades educativas\n• Reconocer hábitos saludables\n• Comunicar mensajes de prevención con claridad",
                    "Apoyar actividades de orientación y educación sanitaria coordinadas por el equipo de salud.",
                    "• Educación para la Salud\n• Actividades en Salud Pública\n• Actividades en Salud Comunitaria",
                    "Adaptar la comunicación a las necesidades de las personas y respetar su contexto.", R.drawable.ic_vocacion_servicio),
            new Competencia("Prevención y vigilancia epidemiológica",
                    "Reconoce la importancia de la prevención y del registro de información para la salud colectiva.",
                    "• Distinguir prevención y vigilancia\n• Identificar factores de riesgo\n• Reconocer la importancia de comunicar hallazgos",
                    "Colaborar en campañas preventivas y actividades de registro bajo indicación del responsable.",
                    "• Actividades en Epidemiología\n• Actividades en Salud Pública\n• Actividades en Salud Comunitaria",
                    "La información sanitaria debe manejarse con confidencialidad y según el protocolo.", R.drawable.ic_escudo_check),
            new Competencia("Asistencia en inmunizaciones",
                    "Comprende el propósito de las inmunizaciones y el apoyo técnico en las actividades de vacunación.",
                    "• Reconocer la finalidad de las vacunas\n• Identificar la importancia de la cadena de frío\n• Comprender el registro y la orientación al usuario",
                    "Apoyar la organización, documentación y orientación en jornadas de inmunización bajo supervisión.",
                    "• Asistencia en Inmunizaciones",
                    "La administración de vacunas requiere autorización, formación y protocolos aplicables.", R.drawable.ic_escudo_salud),
            new Competencia("Primeros auxilios y conocimientos anatómicos",
                    "Relaciona conocimientos básicos del cuerpo humano con la identificación de situaciones que requieren atención.",
                    "• Reconocer estructuras y funciones básicas\n• Identificar situaciones de riesgo\n• Comprender la importancia de solicitar ayuda oportuna",
                    "Participar en actividades formativas de primeros auxilios y apoyar la respuesta del equipo capacitado.",
                    "• Anatomía Funcional\n• Primeros Auxilios",
                    "Priorizar la seguridad y activar ayuda ante una urgencia; actuar dentro de la formación recibida.", R.drawable.ic_vocacion_servicio)
        },
        {
            new Competencia("Gestión de documentación y registros en salud",
                    "Reconoce el valor de la documentación para la continuidad y seguridad de la atención.",
                    "• Identificar tipos de registros\n• Comprender la importancia de datos claros\n• Respetar la confidencialidad",
                    "Apoyar el registro y organización de información asistencial según procedimientos institucionales.",
                    "• Documentación en Salud",
                    "Registrar únicamente información pertinente y verificada, protegiendo la privacidad.", R.drawable.ic_practica),
            new Competencia("Aplicación de medidas de bioseguridad",
                    "Comprende los principios de prevención de riesgos biológicos en la atención sanitaria.",
                    "• Reconocer riesgos de exposición\n• Identificar medidas de protección\n• Comprender la gestión segura de residuos",
                    "Colaborar en el cumplimiento de las medidas institucionales de bioseguridad.",
                    "• Bioseguridad",
                    "Las precauciones se ajustan al riesgo y al protocolo del establecimiento.", R.drawable.ic_escudo_check),
            new Competencia("Cuidados básicos de enfermería hospitalaria",
                    "Reconoce las necesidades de bienestar, seguridad y cuidado básico de las personas hospitalizadas.",
                    "• Identificar necesidades de cuidado\n• Comprender la observación y comunicación de cambios\n• Valorar el trato digno",
                    "Apoyar los cuidados básicos asignados por el equipo de Enfermería.",
                    "• Asistencia Básica Hospitalaria",
                    "Respetar la autonomía, privacidad y seguridad del paciente.", R.drawable.ic_vocacion_servicio),
            new Competencia("Asistencia en nutrición y dietas",
                    "Comprende la relación entre alimentación, necesidades individuales y cuidado de la salud.",
                    "• Reconocer conceptos de alimentación\n• Distinguir la finalidad de las dietas indicadas\n• Identificar la importancia del registro",
                    "Apoyar la atención alimentaria de acuerdo con las indicaciones del equipo responsable.",
                    "• Nutrición y Dietas",
                    "No modificar dietas ni indicaciones sin consultar al profesional responsable.", R.drawable.ic_alimentos),
            new Competencia("Asistencia en procedimientos invasivos y no invasivos",
                    "Distingue de manera conceptual los procedimientos y el apoyo que requiere su realización segura.",
                    "• Reconocer tipos de procedimientos\n• Identificar materiales y condiciones de seguridad\n• Comprender el rol de apoyo y supervisión",
                    "Colaborar con la preparación y organización de materiales según indicación del profesional.",
                    "• Procedimientos Invasivos y No Invasivos",
                    "No realizar procedimientos fuera del alcance autorizado ni sin supervisión requerida.", R.drawable.ic_estetoscopio),
            new Competencia("Asistencia en la administración segura de medicamentos",
                    "Reconoce la importancia de la seguridad y la documentación en la atención relacionada con medicamentos.",
                    "• Identificar la importancia de la prescripción\n• Reconocer riesgos y discrepancias\n• Comprender la necesidad de comunicar dudas",
                    "Apoyar las actividades autorizadas de preparación, registro y asistencia según indicación profesional.",
                    "• Asistencia en la Administración de Medicamentos",
                    "No prescribir, cambiar dosis ni administrar medicamentos sin autorización aplicable.", R.drawable.ic_escudo_salud),
            new Competencia("Asistencia en el manejo de muestras biológicas",
                    "Comprende el propósito de las muestras biológicas y la importancia de su manejo seguro.",
                    "• Reconocer tipos generales de muestras\n• Identificar la importancia de la identificación\n• Comprender medidas de bioseguridad y trazabilidad",
                    "Apoyar la organización y traslado de muestras de acuerdo con el protocolo institucional.",
                    "• Muestras Biológicas\n• Bioseguridad",
                    "La identificación, protección y trazabilidad son esenciales para evitar errores.", R.drawable.ic_escudo_check),
            new Competencia("Asistencia a usuarios con patologías y en atención quirúrgica",
                    "Reconoce necesidades de apoyo en usuarios con diferentes condiciones de salud y durante la atención quirúrgica.",
                    "• Comprender el cuidado individualizado\n• Reconocer la importancia de la observación\n• Identificar el rol de apoyo asistencial",
                    "Colaborar con el equipo en cuidados asignados y preparación del entorno de atención.",
                    "• Asistencia al Usuario con Patologías\n• Asistencia al Usuario Quirúrgico",
                    "Comunicar cambios al responsable y respetar las indicaciones del equipo.", R.drawable.ic_estetoscopio)
        },
        {
            new Competencia("Asistencia en la atención de la salud materna",
                    "Comprende necesidades de cuidado y orientación durante las etapas de la atención materna.",
                    "• Reconocer etapas de atención materna\n• Identificar la importancia del acompañamiento\n• Comprender la comunicación oportuna de cambios",
                    "Apoyar actividades de cuidado y orientación materna asignadas por el equipo de salud.",
                    "• Atención en Salud Materna",
                    "Respetar decisiones, privacidad y necesidades individuales de la usuaria.", R.drawable.ic_vocacion_servicio),
            new Competencia("Asistencia en la atención del niño y adolescente",
                    "Reconoce necesidades de cuidado y comunicación según la etapa de desarrollo.",
                    "• Identificar etapas del desarrollo\n• Comprender el cuidado adaptado a la edad\n• Valorar la participación de la familia",
                    "Apoyar cuidados y actividades educativas dirigidas a niños y adolescentes según indicación.",
                    "• Salud del Niño y Adolescente",
                    "La atención debe ser adecuada a la edad, respetuosa y centrada en la seguridad.", R.drawable.ic_equipo),
            new Competencia("Asistencia integral al adulto mayor",
                    "Comprende necesidades de bienestar, autonomía y apoyo del adulto mayor.",
                    "• Reconocer necesidades individuales\n• Identificar factores que afectan la autonomía\n• Valorar la comunicación respetuosa",
                    "Colaborar en cuidados y actividades de apoyo asignados por el equipo responsable.",
                    "• Asistencia al Adulto Mayor",
                    "Favorecer la autonomía y respetar preferencias, evitando infantilizar a la persona.", R.drawable.ic_equipo),
            new Competencia("Asistencia en el cuidado de la salud mental",
                    "Reconoce la importancia del bienestar emocional, la escucha y el trato sin estigma.",
                    "• Comprender conceptos de salud mental\n• Valorar la escucha respetuosa\n• Identificar la necesidad de comunicar situaciones de riesgo",
                    "Apoyar actividades de acompañamiento dentro de las indicaciones del equipo especializado.",
                    "• Asistencia de Enfermería en Salud Mental",
                    "Evitar prejuicios y mantener la confidencialidad y el trato digno.", R.drawable.ic_comunicacion),
            new Competencia("Asistencia en fisioterapia y rehabilitación",
                    "Comprende el propósito de la rehabilitación y el apoyo a la recuperación funcional.",
                    "• Reconocer objetivos de rehabilitación\n• Identificar la importancia de la movilidad segura\n• Comprender el seguimiento de indicaciones",
                    "Colaborar en actividades de apoyo autorizadas por el profesional responsable de rehabilitación.",
                    "• Asistencia en Fisioterapia y Rehabilitación",
                    "No indicar ejercicios ni realizar maniobras fuera de la formación y autorización recibidas.", R.drawable.ic_vocacion_servicio),
            new Competencia("Asistencia en salud bucal",
                    "Reconoce la importancia de la higiene y el cuidado bucal para el bienestar general.",
                    "• Identificar conceptos de salud bucal\n• Comprender la prevención\n• Valorar la orientación al usuario",
                    "Apoyar actividades educativas y de asistencia según indicación del equipo de salud.",
                    "• Asistencia en Salud Bucal",
                    "La orientación preventiva no sustituye la evaluación odontológica.", R.drawable.ic_escudo_salud),
            new Competencia("Asistencia en medicina alternativa",
                    "Reconoce la existencia de enfoques complementarios y la importancia de evaluar su seguridad y evidencia.",
                    "• Distinguir atención complementaria de tratamiento convencional\n• Reconocer riesgos e interacciones\n• Comprender la necesidad de orientación profesional",
                    "Colaborar en actividades autorizadas e informar dudas al profesional responsable.",
                    "• Asistencia en Medicina Alternativa",
                    "No sustituir tratamientos indicados ni presentar prácticas sin evidencia como curas.", R.drawable.ic_escudo_check),
            new Competencia("Asistencia al usuario oncológico",
                    "Comprende necesidades de cuidado, acompañamiento y comunicación de las personas con cáncer.",
                    "• Reconocer necesidades de apoyo\n• Valorar el trato empático\n• Identificar la importancia de comunicar cambios al equipo",
                    "Apoyar cuidados asignados y acompañamiento en coordinación con el equipo especializado.",
                    "• Asistencia al Usuario Oncológico",
                    "Respetar la dignidad y las preferencias de la persona, sin modificar indicaciones clínicas.", R.drawable.ic_vocacion_servicio)
        }
    };

    public static boolean moduloValido(int modulo) {
        return modulo >= 0 && modulo < DATOS.length;
    }

    public static Competencia[] obtener(int modulo) {
        return moduloValido(modulo) ? DATOS[modulo].clone() : new Competencia[0];
    }
}
