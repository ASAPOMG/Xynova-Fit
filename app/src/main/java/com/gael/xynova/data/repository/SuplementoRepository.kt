package com.gael.xynova.data.repository

import com.gael.xynova.model.Suplemento

object SuplementoRepository {

    private val suplementos = listOf(

        Suplemento(
            1,
            "Creatina Monohidratada",
            "Rendimiento",
            5,
            "3-5 g diarios",
            "Cualquier hora",
            "Incrementa la fuerza, potencia y recuperación muscular.",
            "La creatina es uno de los suplementos con mayor respaldo científico para mejorar el rendimiento deportivo.",
            "Mantener una adecuada hidratación."
        ),

        Suplemento(
            2,
            "Whey Protein",
            "Recuperación",
            5,
            "20-30 g",
            "Después del entrenamiento",
            "Favorece la recuperación y el desarrollo muscular.",
            "Proteína de rápida absorción ideal para complementar la ingesta diaria.",
            "No sustituye una alimentación equilibrada."
        ),

        Suplemento(
            3,
            "Cafeína",
            "Rendimiento",
            5,
            "3-6 mg/kg",
            "30-45 min antes de entrenar",
            "Aumenta el enfoque y disminuye la percepción del esfuerzo.",
            "Muy utilizada como ayuda ergogénica en deportes de fuerza y resistencia.",
            "Evitar consumir por la noche o en personas sensibles."
        ),

        Suplemento(
            4,
            "Beta Alanina",
            "Rendimiento",
            4,
            "3-6 g diarios",
            "Cualquier hora",
            "Mejora el rendimiento en ejercicios de alta intensidad.",
            "Incrementa las reservas de carnosina muscular.",
            "Puede provocar hormigueo temporal."
        ),

        Suplemento(
            5,
            "Citrulina Malato",
            "Rendimiento",
            4,
            "6-8 g",
            "Antes del entrenamiento",
            "Favorece el flujo sanguíneo y reduce la fatiga.",
            "Muy utilizada como suplemento pre-entrenamiento.",
            "No exceder la dosis recomendada."
        ),

        Suplemento(
            6,
            "Caseína",
            "Recuperación",
            4,
            "25-30 g",
            "Antes de dormir",
            "Aporta proteína de absorción lenta.",
            "Ideal para mantener la síntesis proteica durante varias horas.",
            "No sustituye las comidas principales."
        ),

        Suplemento(
            7,
            "Electrolitos",
            "Recuperación",
            5,
            "Según fabricante",
            "Durante o después del entrenamiento",
            "Favorecen la hidratación.",
            "Ayudan a reponer minerales perdidos mediante el sudor.",
            "Especialmente útiles en entrenamientos prolongados."
        ),

        Suplemento(
            8,
            "Omega 3",
            "Salud",
            5,
            "1-2 g diarios",
            "Con alimentos",
            "Contribuye a la salud cardiovascular.",
            "Rico en EPA y DHA.",
            "Consultar al médico si se utilizan anticoagulantes."
        ),

        Suplemento(
            9,
            "Multivitamínico",
            "Salud",
            4,
            "1 tableta",
            "Con el desayuno",
            "Complementa la ingesta de micronutrientes.",
            "No reemplaza frutas y verduras.",
            "Evitar exceder la dosis diaria."
        ),

        Suplemento(
            10,
            "Vitamina D3",
            "Salud",
            5,
            "1000-2000 UI",
            "Con alimentos",
            "Favorece la salud ósea y muscular.",
            "Especialmente útil en personas con poca exposición solar.",
            "Consumir bajo recomendación profesional."
        ),

        Suplemento(
            11,
            "Magnesio",
            "Salud",
            4,
            "200-400 mg",
            "Antes de dormir",
            "Contribuye a la función muscular.",
            "Puede favorecer la relajación y el descanso.",
            "No exceder la dosis."
        ),

        Suplemento(
            12,
            "Zinc",
            "Salud",
            4,
            "15-30 mg",
            "Con alimentos",
            "Participa en múltiples procesos metabólicos.",
            "Importante para el sistema inmunológico.",
            "Evitar dosis excesivas."
        ),

        Suplemento(
            13,
            "Mass Gainer",
            "Ganancia muscular",
            3,
            "Según fabricante",
            "Después del entrenamiento",
            "Incrementa el aporte calórico.",
            "Pensado para personas con dificultad para ganar peso.",
            "Controlar el consumo de calorías."
        ),

        Suplemento(
            14,
            "Té Verde",
            "Pérdida de grasa",
            2,
            "1-2 cápsulas",
            "Por la mañana",
            "Puede contribuir ligeramente al gasto energético.",
            "Su efecto sobre la pérdida de grasa es modesto.",
            "Contiene cafeína."
        ),

        Suplemento(
            15,
            "L-Carnitina",
            "Pérdida de grasa",
            2,
            "1-3 g",
            "Antes del ejercicio",
            "La evidencia científica es limitada.",
            "Su beneficio para la pérdida de grasa es reducido en la mayoría de personas.",
            "No sustituye una dieta adecuada."
        )

    )

    fun obtenerTodos(): List<Suplemento> = suplementos

    fun obtenerPorCategoria(categoria: String): List<Suplemento> =
        suplementos.filter { it.categoria == categoria }

    fun obtenerPorId(id: Int): Suplemento? =
        suplementos.find { it.id == id }

    fun buscar(texto: String): List<Suplemento> =
        suplementos.filter {
            it.nombre.contains(texto, true)
        }

}