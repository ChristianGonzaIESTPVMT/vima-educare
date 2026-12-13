package com.example.vima_educare;

public class DatosInstrumentos {
    private static final int[] FILTROS = {R.string.vima_ins_filtro_0, R.string.vima_ins_filtro_1, R.string.vima_ins_filtro_2, R.string.vima_ins_filtro_3, R.string.vima_ins_filtro_4, R.string.vima_ins_filtro_5, R.string.vima_ins_filtro_6};
    private static final int[] CATEGORIAS = {R.string.vima_ins_categoria_1, R.string.vima_ins_categoria_2, R.string.vima_ins_categoria_3, R.string.vima_ins_categoria_4, R.string.vima_ins_categoria_5, R.string.vima_ins_categoria_6};

    private static final Instrumento[] INSTRUMENTOS = {
        new Instrumento(1, 1, R.drawable.inst_termometro_digital, R.string.vima_ins_item_01_nombre, R.string.vima_ins_item_01_breve, R.string.vima_ins_item_01_definicion, R.string.vima_ins_item_01_finalidad, R.string.vima_ins_item_01_cuidado),
        new Instrumento(2, 1, R.drawable.inst_tensiometro_digital, R.string.vima_ins_item_02_nombre, R.string.vima_ins_item_02_breve, R.string.vima_ins_item_02_definicion, R.string.vima_ins_item_02_finalidad, R.string.vima_ins_item_02_cuidado),
        new Instrumento(3, 1, R.drawable.inst_tensiometro_aneroide, R.string.vima_ins_item_03_nombre, R.string.vima_ins_item_03_breve, R.string.vima_ins_item_03_definicion, R.string.vima_ins_item_03_finalidad, R.string.vima_ins_item_03_cuidado),
        new Instrumento(4, 1, R.drawable.inst_estetoscopio, R.string.vima_ins_item_04_nombre, R.string.vima_ins_item_04_breve, R.string.vima_ins_item_04_definicion, R.string.vima_ins_item_04_finalidad, R.string.vima_ins_item_04_cuidado),
        new Instrumento(5, 1, R.drawable.inst_pulsioximetro, R.string.vima_ins_item_05_nombre, R.string.vima_ins_item_05_breve, R.string.vima_ins_item_05_definicion, R.string.vima_ins_item_05_finalidad, R.string.vima_ins_item_05_cuidado),
        new Instrumento(6, 2, R.drawable.inst_gasa_esteril, R.string.vima_ins_item_06_nombre, R.string.vima_ins_item_06_breve, R.string.vima_ins_item_06_definicion, R.string.vima_ins_item_06_finalidad, R.string.vima_ins_item_06_cuidado),
        new Instrumento(7, 2, R.drawable.inst_aposito, R.string.vima_ins_item_07_nombre, R.string.vima_ins_item_07_breve, R.string.vima_ins_item_07_definicion, R.string.vima_ins_item_07_finalidad, R.string.vima_ins_item_07_cuidado),
        new Instrumento(8, 2, R.drawable.inst_venda, R.string.vima_ins_item_08_nombre, R.string.vima_ins_item_08_breve, R.string.vima_ins_item_08_definicion, R.string.vima_ins_item_08_finalidad, R.string.vima_ins_item_08_cuidado),
        new Instrumento(9, 2, R.drawable.inst_pinza_diseccion, R.string.vima_ins_item_09_nombre, R.string.vima_ins_item_09_breve, R.string.vima_ins_item_09_definicion, R.string.vima_ins_item_09_finalidad, R.string.vima_ins_item_09_cuidado),
        new Instrumento(10, 2, R.drawable.inst_tijera_vendajes, R.string.vima_ins_item_10_nombre, R.string.vima_ins_item_10_breve, R.string.vima_ins_item_10_definicion, R.string.vima_ins_item_10_finalidad, R.string.vima_ins_item_10_cuidado),
        new Instrumento(11, 3, R.drawable.inst_jeringa, R.string.vima_ins_item_11_nombre, R.string.vima_ins_item_11_breve, R.string.vima_ins_item_11_definicion, R.string.vima_ins_item_11_finalidad, R.string.vima_ins_item_11_cuidado),
        new Instrumento(12, 3, R.drawable.inst_aguja_hipodermica, R.string.vima_ins_item_12_nombre, R.string.vima_ins_item_12_breve, R.string.vima_ins_item_12_definicion, R.string.vima_ins_item_12_finalidad, R.string.vima_ins_item_12_cuidado),
        new Instrumento(13, 3, R.drawable.inst_cateter_intravenoso, R.string.vima_ins_item_13_nombre, R.string.vima_ins_item_13_breve, R.string.vima_ins_item_13_definicion, R.string.vima_ins_item_13_finalidad, R.string.vima_ins_item_13_cuidado),
        new Instrumento(14, 3, R.drawable.inst_equipo_venoclisis, R.string.vima_ins_item_14_nombre, R.string.vima_ins_item_14_breve, R.string.vima_ins_item_14_definicion, R.string.vima_ins_item_14_finalidad, R.string.vima_ins_item_14_cuidado),
        new Instrumento(15, 3, R.drawable.inst_vaso_dosificador, R.string.vima_ins_item_15_nombre, R.string.vima_ins_item_15_breve, R.string.vima_ins_item_15_definicion, R.string.vima_ins_item_15_finalidad, R.string.vima_ins_item_15_cuidado),
        new Instrumento(16, 4, R.drawable.inst_mango_bisturi, R.string.vima_ins_item_16_nombre, R.string.vima_ins_item_16_breve, R.string.vima_ins_item_16_definicion, R.string.vima_ins_item_16_finalidad, R.string.vima_ins_item_16_cuidado),
        new Instrumento(17, 4, R.drawable.inst_tijera_mayo, R.string.vima_ins_item_17_nombre, R.string.vima_ins_item_17_breve, R.string.vima_ins_item_17_definicion, R.string.vima_ins_item_17_finalidad, R.string.vima_ins_item_17_cuidado),
        new Instrumento(18, 4, R.drawable.inst_tijera_metzenbaum, R.string.vima_ins_item_18_nombre, R.string.vima_ins_item_18_breve, R.string.vima_ins_item_18_definicion, R.string.vima_ins_item_18_finalidad, R.string.vima_ins_item_18_cuidado),
        new Instrumento(19, 4, R.drawable.inst_pinza_hemostatica, R.string.vima_ins_item_19_nombre, R.string.vima_ins_item_19_breve, R.string.vima_ins_item_19_definicion, R.string.vima_ins_item_19_finalidad, R.string.vima_ins_item_19_cuidado),
        new Instrumento(20, 4, R.drawable.inst_portaagujas, R.string.vima_ins_item_20_nombre, R.string.vima_ins_item_20_breve, R.string.vima_ins_item_20_definicion, R.string.vima_ins_item_20_finalidad, R.string.vima_ins_item_20_cuidado),
        new Instrumento(21, 5, R.drawable.inst_canula_nasal, R.string.vima_ins_item_21_nombre, R.string.vima_ins_item_21_breve, R.string.vima_ins_item_21_definicion, R.string.vima_ins_item_21_finalidad, R.string.vima_ins_item_21_cuidado),
        new Instrumento(22, 5, R.drawable.inst_mascarilla_oxigeno, R.string.vima_ins_item_22_nombre, R.string.vima_ins_item_22_breve, R.string.vima_ins_item_22_definicion, R.string.vima_ins_item_22_finalidad, R.string.vima_ins_item_22_cuidado),
        new Instrumento(23, 5, R.drawable.inst_nebulizador, R.string.vima_ins_item_23_nombre, R.string.vima_ins_item_23_breve, R.string.vima_ins_item_23_definicion, R.string.vima_ins_item_23_finalidad, R.string.vima_ins_item_23_cuidado),
        new Instrumento(24, 5, R.drawable.inst_resucitador_manual, R.string.vima_ins_item_24_nombre, R.string.vima_ins_item_24_breve, R.string.vima_ins_item_24_definicion, R.string.vima_ins_item_24_finalidad, R.string.vima_ins_item_24_cuidado),
        new Instrumento(25, 5, R.drawable.inst_aspirador_secreciones, R.string.vima_ins_item_25_nombre, R.string.vima_ins_item_25_breve, R.string.vima_ins_item_25_definicion, R.string.vima_ins_item_25_finalidad, R.string.vima_ins_item_25_cuidado),
        new Instrumento(26, 6, R.drawable.inst_rinonera, R.string.vima_ins_item_26_nombre, R.string.vima_ins_item_26_breve, R.string.vima_ins_item_26_definicion, R.string.vima_ins_item_26_finalidad, R.string.vima_ins_item_26_cuidado),
        new Instrumento(27, 6, R.drawable.inst_chata, R.string.vima_ins_item_27_nombre, R.string.vima_ins_item_27_breve, R.string.vima_ins_item_27_definicion, R.string.vima_ins_item_27_finalidad, R.string.vima_ins_item_27_cuidado),
        new Instrumento(28, 6, R.drawable.inst_urinario, R.string.vima_ins_item_28_nombre, R.string.vima_ins_item_28_breve, R.string.vima_ins_item_28_definicion, R.string.vima_ins_item_28_finalidad, R.string.vima_ins_item_28_cuidado),
        new Instrumento(29, 6, R.drawable.inst_silla_ruedas, R.string.vima_ins_item_29_nombre, R.string.vima_ins_item_29_breve, R.string.vima_ins_item_29_definicion, R.string.vima_ins_item_29_finalidad, R.string.vima_ins_item_29_cuidado),
        new Instrumento(30, 6, R.drawable.inst_camilla, R.string.vima_ins_item_30_nombre, R.string.vima_ins_item_30_breve, R.string.vima_ins_item_30_definicion, R.string.vima_ins_item_30_finalidad, R.string.vima_ins_item_30_cuidado)
    };

    public static Instrumento[] obtenerInstrumentos() {
        return INSTRUMENTOS.clone();
    }

    public static int nombreFiltro(int categoria) {
        return FILTROS[categoria];
    }

    public static int nombreCategoria(int categoria) {
        return CATEGORIAS[categoria - 1];
    }

    public static Instrumento buscarInstrumento(int id) {
        for (Instrumento instrumento : INSTRUMENTOS) {
            if (instrumento.id == id) return instrumento;
        }
        return null;
    }
}
