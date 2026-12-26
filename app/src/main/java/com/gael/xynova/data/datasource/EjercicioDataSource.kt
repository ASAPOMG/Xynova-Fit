package com.gael.xynova.data.datasource

import com.gael.xynova.model.Ejercicio

object EjercicioDataSource {

    val ejercicios: List<Ejercicio> = listOf(

        // =====================================================
        // PECHO
        // =====================================================

        Ejercicio(
            id = 1,
            nombre = "Press de banca",
            series = 4,
            repeticiones = 10,
            descanso = "90 segundos",
            descripcion = "Ejercicio compuesto para desarrollar el pectoral mayor, deltoides anterior y tríceps. Mantén los pies apoyados, controla el descenso y evita rebotar la barra sobre el pecho.",
            musculo = "Pecho",
            videoName = "press_plano",
            equipo = "Barra olímpica",
            nivel = "Intermedio"
        ),

        Ejercicio(
            id = 2,
            nombre = "Press inclinado",
            series = 4,
            repeticiones = 12,
            descanso = "90 segundos",
            descripcion = "Enfocado en la zona superior del pecho. Mantén los omóplatos retraídos y controla la barra durante todo el recorrido.",
            musculo = "Pecho superior",
            videoName = "press_inclinado",
            equipo = "Barra olímpica",
            nivel = "Intermedio"
        ),

        Ejercicio(
            id = 3,
            nombre = "Aperturas con mancuernas",
            series = 3,
            repeticiones = 15,
            descanso = "60 segundos",
            descripcion = "Mantén una ligera flexión en los codos y realiza un recorrido amplio y controlado para estirar el pectoral.",
            musculo = "Pecho",
            videoName = "aperturas",
            equipo = "Mancuernas",
            nivel = "Principiante"
        ),

        Ejercicio(
            id = 4,
            nombre = "Cruce en polea",
            series = 3,
            repeticiones = 15,
            descanso = "60 segundos",
            descripcion = "Mantén el torso estable y junta las manos al frente para conseguir una contracción completa del pecho.",
            musculo = "Pecho",
            videoName = "cruce_polea",
            equipo = "Poleas",
            nivel = "Principiante"
        ),

        // =====================================================
        // ESPALDA
        // =====================================================

        Ejercicio(
            id = 5,
            nombre = "Jalón al pecho",
            series = 4,
            repeticiones = 12,
            descanso = "90 segundos",
            descripcion = "Lleva la barra hacia la parte superior del pecho, manteniendo el torso estable y evitando balancearte.",
            musculo = "Espalda",
            videoName = "pull_down",
            equipo = "Polea alta",
            nivel = "Principiante"
        ),

        Ejercicio(
            id = 6,
            nombre = "Pullover en polea",
            series = 3,
            repeticiones = 12,
            descanso = "60 segundos",
            descripcion = "Mantén los brazos ligeramente flexionados y lleva la barra hacia los muslos contrayendo los dorsales.",
            musculo = "Espalda",
            videoName = "pull_over",
            equipo = "Polea",
            nivel = "Intermedio"
        ),

        Ejercicio(
            id = 12,
            nombre = "Remo con mancuerna",
            series = 4,
            repeticiones = 12,
            descanso = "75 segundos",
            descripcion = "Apoya una mano y una rodilla sobre el banco. Lleva la mancuerna hacia la cadera sin girar el torso.",
            musculo = "Espalda",
            videoName = "",
            equipo = "Mancuerna y banco",
            nivel = "Principiante"
        ),

        Ejercicio(
            id = 13,
            nombre = "Remo sentado en polea",
            series = 3,
            repeticiones = 12,
            descanso = "75 segundos",
            descripcion = "Lleva el agarre hacia el abdomen manteniendo el pecho elevado y los hombros alejados de las orejas.",
            musculo = "Espalda",
            videoName = "",
            equipo = "Polea baja",
            nivel = "Principiante"
        ),

        // =====================================================
        // HOMBROS
        // =====================================================

        Ejercicio(
            id = 7,
            nombre = "Press de hombro",
            series = 4,
            repeticiones = 10,
            descanso = "90 segundos",
            descripcion = "Empuja las mancuernas por encima de la cabeza manteniendo el abdomen firme y la espalda en posición neutra.",
            musculo = "Hombros",
            videoName = "press_hombro",
            equipo = "Mancuernas",
            nivel = "Intermedio"
        ),

        Ejercicio(
            id = 14,
            nombre = "Elevaciones laterales",
            series = 4,
            repeticiones = 15,
            descanso = "60 segundos",
            descripcion = "Eleva las mancuernas hasta la altura de los hombros sin balancear el cuerpo ni encoger los trapecios.",
            musculo = "Deltoides lateral",
            videoName = "",
            equipo = "Mancuernas",
            nivel = "Principiante"
        ),

        Ejercicio(
            id = 15,
            nombre = "Elevaciones frontales",
            series = 3,
            repeticiones = 12,
            descanso = "60 segundos",
            descripcion = "Eleva las mancuernas al frente hasta la altura de los hombros y controla lentamente el descenso.",
            musculo = "Deltoides anterior",
            videoName = "",
            equipo = "Mancuernas",
            nivel = "Principiante"
        ),

        Ejercicio(
            id = 16,
            nombre = "Face pull",
            series = 3,
            repeticiones = 15,
            descanso = "60 segundos",
            descripcion = "Lleva la cuerda hacia el rostro separando las manos y manteniendo los codos elevados.",
            musculo = "Deltoides posterior",
            videoName = "",
            equipo = "Polea y cuerda",
            nivel = "Intermedio"
        ),

        // =====================================================
        // BÍCEPS
        // =====================================================

        Ejercicio(
            id = 8,
            nombre = "Curl con barra Z",
            series = 4,
            repeticiones = 10,
            descanso = "75 segundos",
            descripcion = "Mantén los codos cerca del torso, evita balancearte y controla la subida y el descenso.",
            musculo = "Bíceps",
            videoName = "curl_barra_z",
            equipo = "Barra Z",
            nivel = "Intermedio"
        ),

        Ejercicio(
            id = 9,
            nombre = "Curl con mancuernas",
            series = 3,
            repeticiones = 12,
            descanso = "60 segundos",
            descripcion = "Realiza el recorrido completo manteniendo los codos estables y evitando mover los hombros.",
            musculo = "Bíceps",
            videoName = "curl_mancuerna",
            equipo = "Mancuernas",
            nivel = "Principiante"
        ),

        Ejercicio(
            id = 17,
            nombre = "Curl martillo",
            series = 3,
            repeticiones = 12,
            descanso = "60 segundos",
            descripcion = "Mantén las palmas enfrentadas durante todo el movimiento y evita utilizar impulso con el torso.",
            musculo = "Bíceps y antebrazo",
            videoName = "",
            equipo = "Mancuernas",
            nivel = "Principiante"
        ),

        Ejercicio(
            id = 18,
            nombre = "Curl concentrado",
            series = 3,
            repeticiones = 12,
            descanso = "60 segundos",
            descripcion = "Apoya el codo contra la cara interna del muslo y flexiona el brazo de manera controlada.",
            musculo = "Bíceps",
            videoName = "",
            equipo = "Mancuerna",
            nivel = "Principiante"
        ),

        // =====================================================
        // TRÍCEPS
        // =====================================================

        Ejercicio(
            id = 10,
            nombre = "Extensión de tríceps en polea",
            series = 3,
            repeticiones = 12,
            descanso = "60 segundos",
            descripcion = "Mantén los codos fijos junto al torso y extiende completamente los brazos sin generar impulso.",
            musculo = "Tríceps",
            videoName = "extension_tricep",
            equipo = "Polea",
            nivel = "Principiante"
        ),

        Ejercicio(
            id = 11,
            nombre = "Fondos en máquina",
            series = 3,
            repeticiones = 12,
            descanso = "90 segundos",
            descripcion = "Mantén los hombros estables y empuja de forma controlada concentrando el esfuerzo en los tríceps.",
            musculo = "Tríceps",
            videoName = "fondos_maquina",
            equipo = "Máquina de fondos",
            nivel = "Intermedio"
        ),

        Ejercicio(
            id = 19,
            nombre = "Extensión de tríceps sobre la cabeza",
            series = 3,
            repeticiones = 12,
            descanso = "60 segundos",
            descripcion = "Mantén los codos apuntando al frente y extiende la mancuerna por encima de la cabeza.",
            musculo = "Tríceps",
            videoName = "",
            equipo = "Mancuerna",
            nivel = "Principiante"
        ),

        Ejercicio(
            id = 20,
            nombre = "Press francés",
            series = 3,
            repeticiones = 10,
            descanso = "75 segundos",
            descripcion = "Baja la barra hacia la frente flexionando únicamente los codos y extiende sin abrirlos demasiado.",
            musculo = "Tríceps",
            videoName = "",
            equipo = "Barra Z y banco",
            nivel = "Intermedio"
        ),

        // =====================================================
        // PIERNA
        // =====================================================

        Ejercicio(
            id = 21,
            nombre = "Sentadilla con barra",
            series = 4,
            repeticiones = 10,
            descanso = "120 segundos",
            descripcion = "Mantén el pecho elevado, las rodillas alineadas con los pies y desciende hasta una profundidad segura.",
            musculo = "Cuádriceps y glúteos",
            videoName = "",
            equipo = "Barra olímpica",
            nivel = "Intermedio"
        ),

        Ejercicio(
            id = 22,
            nombre = "Prensa de pierna",
            series = 4,
            repeticiones = 12,
            descanso = "90 segundos",
            descripcion = "Coloca los pies al ancho de los hombros y baja la plataforma sin despegar la cadera del respaldo.",
            musculo = "Cuádriceps y glúteos",
            videoName = "",
            equipo = "Prensa",
            nivel = "Principiante"
        ),

        Ejercicio(
            id = 23,
            nombre = "Peso muerto rumano",
            series = 4,
            repeticiones = 10,
            descanso = "120 segundos",
            descripcion = "Lleva la cadera hacia atrás manteniendo la espalda neutra y la barra cerca de las piernas.",
            musculo = "Femoral y glúteos",
            videoName = "",
            equipo = "Barra olímpica",
            nivel = "Intermedio"
        ),

        Ejercicio(
            id = 24,
            nombre = "Extensión de pierna",
            series = 3,
            repeticiones = 15,
            descanso = "60 segundos",
            descripcion = "Extiende las rodillas de forma controlada y evita levantar la cadera del asiento.",
            musculo = "Cuádriceps",
            videoName = "",
            equipo = "Máquina de extensión",
            nivel = "Principiante"
        ),

        Ejercicio(
            id = 25,
            nombre = "Curl femoral",
            series = 3,
            repeticiones = 15,
            descanso = "60 segundos",
            descripcion = "Flexiona las rodillas llevando los talones hacia los glúteos y controla el regreso.",
            musculo = "Femoral",
            videoName = "",
            equipo = "Máquina de curl femoral",
            nivel = "Principiante"
        ),

        Ejercicio(
            id = 26,
            nombre = "Desplantes con mancuernas",
            series = 3,
            repeticiones = 12,
            descanso = "75 segundos",
            descripcion = "Da un paso amplio y desciende manteniendo el torso erguido y la rodilla alineada con el pie.",
            musculo = "Pierna y glúteos",
            videoName = "",
            equipo = "Mancuernas",
            nivel = "Intermedio"
        ),

        Ejercicio(
            id = 27,
            nombre = "Elevación de pantorrillas",
            series = 4,
            repeticiones = 20,
            descanso = "45 segundos",
            descripcion = "Eleva los talones al máximo, realiza una breve pausa arriba y baja lentamente.",
            musculo = "Pantorrillas",
            videoName = "",
            equipo = "Máquina o peso corporal",
            nivel = "Principiante"
        ),

        // =====================================================
        // CARDIO
        // =====================================================

        Ejercicio(
            id = 28,
            nombre = "Jumping jacks",
            series = 4,
            repeticiones = 30,
            descanso = "30 segundos",
            descripcion = "Abre piernas y brazos simultáneamente manteniendo un ritmo constante durante toda la serie.",
            musculo = "Cuerpo completo",
            videoName = "",
            equipo = "Peso corporal",
            nivel = "Principiante"
        ),

        Ejercicio(
            id = 29,
            nombre = "Rodillas altas",
            series = 4,
            repeticiones = 30,
            descanso = "30 segundos",
            descripcion = "Corre en tu lugar elevando las rodillas y manteniendo el abdomen activo.",
            musculo = "Piernas y abdomen",
            videoName = "",
            equipo = "Peso corporal",
            nivel = "Principiante"
        ),

        Ejercicio(
            id = 30,
            nombre = "Escaladores",
            series = 4,
            repeticiones = 20,
            descanso = "30 segundos",
            descripcion = "Desde posición de plancha, alterna las rodillas hacia el pecho manteniendo estable la cadera.",
            musculo = "Core y cuerpo completo",
            videoName = "",
            equipo = "Peso corporal",
            nivel = "Intermedio"
        ),

        Ejercicio(
            id = 31,
            nombre = "Burpees",
            series = 4,
            repeticiones = 12,
            descanso = "45 segundos",
            descripcion = "Combina una sentadilla, posición de plancha y salto vertical manteniendo una ejecución controlada.",
            musculo = "Cuerpo completo",
            videoName = "",
            equipo = "Peso corporal",
            nivel = "Intermedio"
        ),

        Ejercicio(
            id = 32,
            nombre = "Saltos de cuerda",
            series = 5,
            repeticiones = 50,
            descanso = "30 segundos",
            descripcion = "Mantén saltos cortos, gira la cuerda con las muñecas y aterriza suavemente sobre la punta de los pies.",
            musculo = "Cardiovascular y pantorrillas",
            videoName = "",
            equipo = "Cuerda",
            nivel = "Principiante"
        )

    )

}