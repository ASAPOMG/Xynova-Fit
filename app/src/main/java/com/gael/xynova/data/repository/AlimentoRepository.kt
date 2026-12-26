package com.gael.xynova.data.repository

import com.gael.xynova.model.Alimento

object AlimentoRepository {

    private val alimentos = listOf(

        // PROTEÍNAS
        Alimento(1,"Pechuga de pollo","Proteínas",165,31.0,0.0,3.6,"Excelente fuente de proteína magra."),
        Alimento(2,"Pavo","Proteínas",135,29.0,0.0,1.0,"Bajo en grasa y alto en proteína."),
        Alimento(3,"Atún","Proteínas",132,28.0,0.0,1.3,"Ideal para ganar masa muscular."),
        Alimento(4,"Salmón","Proteínas",208,20.0,0.0,13.0,"Rico en Omega-3."),
        Alimento(5,"Huevo","Proteínas",155,13.0,1.1,11.0,"Proteína completa."),
        Alimento(6,"Claras de huevo","Proteínas",52,11.0,0.7,0.2,"Proteína prácticamente pura."),
        Alimento(7,"Carne de res magra","Proteínas",217,26.0,0.0,12.0,"Alta en hierro."),
        Alimento(8,"Lomo de cerdo","Proteínas",196,27.0,0.0,8.0,"Buen aporte proteico."),

        // CARBOHIDRATOS
        Alimento(9,"Arroz blanco","Carbohidratos",130,2.7,28.0,0.3,"Fuente rápida de energía."),
        Alimento(10,"Arroz integral","Carbohidratos",111,2.6,23.0,0.9,"Mayor contenido de fibra."),
        Alimento(11,"Avena","Carbohidratos",389,17.0,66.0,7.0,"Ideal para desayunos."),
        Alimento(12,"Papa","Carbohidratos",87,2.0,20.0,0.1,"Excelente para recuperación."),
        Alimento(13,"Camote","Carbohidratos",86,1.6,20.0,0.1,"Muy rico en vitamina A."),
        Alimento(14,"Pasta","Carbohidratos",131,5.0,25.0,1.1,"Fuente de energía sostenida."),
        Alimento(15,"Pan integral","Carbohidratos",247,13.0,41.0,4.2,"Mayor contenido de fibra."),
        Alimento(16,"Tortilla de maíz","Carbohidratos",218,5.7,44.0,2.8,"Tradicional y energética."),

        // GRASAS SALUDABLES
        Alimento(17,"Aguacate","Grasas",160,2.0,9.0,15.0,"Grasas monoinsaturadas."),
        Alimento(18,"Almendras","Grasas",579,21.0,22.0,50.0,"Excelente snack."),
        Alimento(19,"Nuez","Grasas",654,15.0,14.0,65.0,"Rica en Omega-3."),
        Alimento(20,"Cacahuate","Grasas",567,26.0,16.0,49.0,"Alto aporte energético."),
        Alimento(21,"Aceite de oliva","Grasas",884,0.0,0.0,100.0,"Grasa saludable por excelencia."),
        Alimento(22,"Crema de cacahuate","Grasas",588,25.0,20.0,50.0,"Buena para volumen."),

        // FRUTAS
        Alimento(23,"Manzana","Frutas",52,0.3,14.0,0.2,"Rica en fibra."),
        Alimento(24,"Plátano","Frutas",89,1.1,23.0,0.3,"Excelente antes del entrenamiento."),
        Alimento(25,"Fresa","Frutas",32,0.7,8.0,0.3,"Muy baja en calorías."),
        Alimento(26,"Naranja","Frutas",47,0.9,12.0,0.1,"Alta en vitamina C."),
        Alimento(27,"Piña","Frutas",50,0.5,13.0,0.1,"Favorece la digestión."),
        Alimento(28,"Mango","Frutas",60,0.8,15.0,0.4,"Fuente de antioxidantes."),

        // VERDURAS
        Alimento(29,"Brócoli","Verduras",34,2.8,7.0,0.4,"Muy rico en vitaminas."),
        Alimento(30,"Espinaca","Verduras",23,2.9,3.6,0.4,"Alta en hierro."),
        Alimento(31,"Lechuga","Verduras",15,1.4,2.9,0.2,"Muy baja en calorías."),
        Alimento(32,"Pepino","Verduras",16,0.7,3.6,0.1,"Muy hidratante."),
        Alimento(33,"Jitomate","Verduras",18,0.9,3.9,0.2,"Fuente de licopeno."),
        Alimento(34,"Zanahoria","Verduras",41,0.9,10.0,0.2,"Rica en betacarotenos.")

    )

    fun obtenerTodos(): List<Alimento> = alimentos

    fun obtenerPorCategoria(categoria: String): List<Alimento> =
        alimentos.filter {
            it.categoria.equals(categoria, ignoreCase = true)
        }

    fun obtenerPorId(id: Int): Alimento? =
        alimentos.find { it.id == id }

    fun buscar(texto: String): List<Alimento> =
        alimentos.filter {
            it.nombre.contains(texto, ignoreCase = true)
        }

}