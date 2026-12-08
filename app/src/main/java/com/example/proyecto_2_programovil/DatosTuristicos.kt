package com.example.proyecto_2_programovil

data class LugarTuristico(
    val id: Int,
    val nombre: String,
    val descripcionCorta: String,
    val descripcionDetallada: String,
    val historia: String,
    val recomendaciones: String,
    val imagenRes: String, // Nombre del recurso drawable en res/drawable
    val ubicacionQuery: String = "" // Enlace de Google Maps o dirección exacta
)

data class EventoTuristico(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val fecha: String,
    val categoria: String
)

data class ElementoCultura(
    val id: Int,
    val titulo: String,
    val contenido: String,
    val detalle: String
)

data class Tradicion(
    val id: Int,
    val titulo: String,
    val descripcion: String
)

data class ProductoGastronomico(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val origen: String
)

data class GaleriaItem(
    val id: Int,
    val titulo: String,
    val categoria: String,
    val descripcion: String,
    val imagenRes: String
)

object DatosTuristicosRepo {

    val lugares = listOf(
        LugarTuristico(
            id = 1,
            nombre = "Catedral de Santa Rosa de Copán",
            descripcionCorta = "Majestuosa iglesia colonial ubicada frente al Parque Central.",
            descripcionDetallada = "La Catedral de Santa Rosa de Copán es una de las joyas arquitectónicas más importantes de la región occidental de Honduras. Su fachada de estilo neoclásico y barroco destaca por sus detalles esculpidos y su imponente presencia.",
            historia = "Construida en el siglo XIX, ha sido testigo del desarrollo histórico, religioso y cultural de la 'Sultana de Occidente'. Es el punto de encuentro espiritual de los santarrocenses.",
            recomendaciones = "Visitar por la tarde para apreciar la iluminación colonial y el ambiente del parque central. Se recomienda respeto al ingresar durante los servicios religiosos.",
            imagenRes = "catedral1",
            ubicacionQuery = "Catedral de Santa Rosa de Copán"
        ),
        LugarTuristico(
            id = 2,
            nombre = "Parque Central La Libertad",
            descripcionCorta = "Corazón de la ciudad rodeado de árboles y arquitectura histórica.",
            descripcionDetallada = "El Parque Central La Libertad es el punto neurálgico de Santa Rosa de Copán. Cuenta con un hermoso kiosco central, jardines bien cuidados y bancas donde locales y visitantes disfrutan del clima fresco.",
            historia = "Nombrado en honor a los ideales libertarios, este parque ha sido el escenario de festividades, ferias y reuniones sociales desde la fundación de la ciudad.",
            recomendaciones = "Disfrutar de un café local en los alrededores y probar los totopostes tradicionales mientras se observa la vida cotidiana.",
            imagenRes = "parquecentral",
            ubicacionQuery = "Parque Central La Libertad Santa Rosa de Copán"
        ),
        LugarTuristico(
            id = 3,
            nombre = "Bicicanopy La Hondura",
            descripcionCorta = "Canopy en Bicicletas es una nueva atracción para los visitantes en Santa Rosa de Copán.",
            descripcionDetallada = "Canopy en Bicicletas es una nueva atracción para los visitantes en Santa Rosa de Copán. Esta es una experiencia llena de adrenalina que nos regala la capital del buen café.",
            historia = "Ubicado en la zona de La Hondura, este innovador proyecto combina el ecoturismo, la aventura extrema y los impresionantes paisajes naturales de las montañas cafetaleras de Santa Rosa.",
            recomendaciones = "Usar ropa cómoda, calzado deportivo cerrado, seguir todas las medidas de seguridad indicadas por los instructores y disfrutar al máximo.",
            imagenRes = "bicicanopi1",
            ubicacionQuery = "https://maps.app.goo.gl/WTcLLdDaGswJ62v39"
        ),
        LugarTuristico(
            id = 4,
            nombre = "Paseo de los Faroles",
            descripcionCorta = "Hermosa calle peatonal iluminada con faroles coloniales y ambiente acogedor.",
            descripcionDetallada = "El Paseo de los Faroles es un rincón romántico y pintoresco que evoca el encanto colonial de antaño. Sus fachadas coloridas y faroles tradicionales crean una atmósfera mágica por la noche.",
            historia = "Diseñado para rescatar y embellecer el centro histórico peatonal, conectando a los visitantes con la historia y el arte local.",
            recomendaciones = "Ideal para caminatas nocturnas, tomar fotografías artísticas y visitar cafeterías artesanales cercanas.",
            imagenRes = "pase_faroles",
            ubicacionQuery = "Paseo de los Faroles Santa Rosa de Copán"
        ),
        LugarTuristico(
            id = 5,
            nombre = "Calle Real Centenario",
            descripcionCorta = "Histórica calle empedrada que conserva casas de adobe y tejas de arcilla.",
            descripcionDetallada = "La Calle Real Centenario es el eje histórico de la ciudad. Pasear por ella es viajar en el tiempo gracias a sus edificaciones de valor patrimonial y comercios tradicionales.",
            historia = "Fue la principal vía de comercio y tránsito durante la época colonial y republicana, conectando el occidente hondureño.",
            recomendaciones = "Caminar con calzado cómodo debido al empedrado tradicional y visitar las tiendas de puros y artesanías.",
            imagenRes = "catedral2",
            ubicacionQuery = "Calle Real Centenario Santa Rosa de Copán"
        ),
        LugarTuristico(
            id = 6,
            nombre = "Centro Histórico Colonial",
            descripcionCorta = "Conjunto arquitectónico declarado patrimonio nacional con calles empedradas.",
            descripcionDetallada = "El centro histórico de Santa Rosa de Copán destaca por su traza urbana colonial, aleros de madera, balcones forjados y techos de teja roja.",
            historia = "Santa Rosa fue un importante centro político y económico del tabaco y café, lo que impulsó la construcción de mansiones y edificios de gran valor arquitectónico.",
            recomendaciones = "Realizar un recorrido a pie acompañado de guías locales para conocer los detalles de cada casona histórica.",
            imagenRes = "centrohistorico",
            ubicacionQuery = "Centro Histórico Santa Rosa de Copán"
        ),
        LugarTuristico(
            id = 7,
            nombre = "Mirador y Reserva Natural El Cerrito",
            descripcionCorta = "Área natural ideal para vistas panorámicas, ecoturismo y contacto con la naturaleza.",
            descripcionDetallada = "El Cerrito ofrece una perspectiva única de la ciudad y sus alrededores, rodeado de vegetación y aire puro.",
            historia = "Zona de recreación y punto estratégico de observación para locales y turistas en Santa Rosa de Copán.",
            recomendaciones = "Llevar ropa adecuada para caminatas, agua y cámara fotográfica para capturar el atardecer.",
            imagenRes = "cerrito",
            ubicacionQuery = "Mirador El Cerrito Santa Rosa de Copán"
        )
    )

    val eventos = listOf(
        EventoTuristico(
            id = 1,
            titulo = "Feria Agostina",
            descripcion = "Tradicional feria patronal en honor a la Virgen del Tránsito, con desfiles, conciertos, feria ganadera y juegos mecánicos.",
            fecha = "Del 10 al 31 de Agosto",
            categoria = "Feria Patronal"
        ),
        EventoTuristico(
            id = 2,
            titulo = "ExpoCopán",
            descripcion = "El evento turístico y cultural más importante del occidente, destacando café, tabaco, gastronomía y arte.",
            fecha = "Marzo / Abril (Fecha por confirmar)",
            categoria = "Turismo y Cultura"
        ),
        EventoTuristico(
            id = 3,
            titulo = "Juegos Florales Nacionales",
            descripcion = "Certamen literario de gran prestigio que premia lo mejor de la poesía y narrativa nacional e internacional.",
            fecha = "Noviembre",
            categoria = "Literatura y Arte"
        ),
        EventoTuristico(
            id = 4,
            titulo = "Semana Santa en Santa Rosa",
            descripcion = "Impresionantes procesiones solemnes y elaboración de artísticas alfombras de aserrín colorido en el centro histórico.",
            fecha = "Marzo / Abril",
            categoria = "Tradición Religiosa"
        ),
        EventoTuristico(
            id = 5,
            titulo = "Festival Gastronómico de Occidente",
            descripcion = "Muestra culinaria donde se degustan platillos típicos como la chanchita horneada, ticucos y café gourmet.",
            fecha = "Fecha por confirmar",
            categoria = "Gastronomía"
        ),
        EventoTuristico(
            id = 6,
            titulo = "Conciertos de Marimba y Arte Urbano",
            descripcion = "Presentaciones artísticas en el Parque Central fomentando la música tradicional de marimba y expresiones juveniles.",
            fecha = "Fines de semana",
            categoria = "Música y Cultura"
        )
    )

    val culturaList = listOf(
        ElementoCultura(
            id = 1,
            titulo = "Historia de la Ciudad",
            contenido = "Fundada a finales del siglo XVIII, Santa Rosa de Copán creció gracias al cultivo del tabaco y se convirtió en la capital política y cultural de la región.",
            detalle = "Fue cuna de importantes próceres y centro de la economía del occidente hondureño."
        ),
        ElementoCultura(
            id = 2,
            titulo = "Arquitectura Colonial",
            contenido = "Casas con techos de teja de barro, paredes de adobe, balcones de hierro forjado y amplios zaguanes.",
            detalle = "El centro histórico conserva celosamente la estética arquitectónica de los siglos XVIII y XIX."
        ),
        ElementoCultura(
            id = 3,
            titulo = "Música de Marimba",
            contenido = "La marimba es el alma musical de Honduras y de Santa Rosa, resonando en fiestas y celebraciones con acordes alegres y nostálgicos.",
            detalle = "Interpretada por maestros marimbistas que mantienen viva la tradición folclórica."
        ),
        ElementoCultura(
            id = 4,
            titulo = "Literatura y Juegos Florales",
            contenido = "Cuna de escritores, poetas e intelectuales. Los Juegos Florales son un referente cultural en Centroamérica.",
            detalle = "Promueve la creación literaria y el orgullo intelectual de los santarrocenses."
        ),
        ElementoCultura(
            id = 5,
            titulo = "Tradición Tabaquera",
            contenido = "Santa Rosa de Copán produce algunos de los mejores puros hechos a mano del mundo, reconocidos por su calidad de exportación.",
            detalle = "El arte del torcido de tabaco es una herencia artesanal transmitida por generaciones."
        )
    )

    val tradicionesList = listOf(
        Tradicion(
            id = 1,
            titulo = "Procesiones de Cuaresma y Semana Santa",
            descripcion = "Solemnes desfiles procesionales que recorren las calles empedradas con profundo fervor religioso y devoción."
        ),
        Tradicion(
            id = 2,
            titulo = "Alfombras de Aserrín",
            descripcion = "Elaborados tapices multicolores hechos con aserrín teñido, flores y hojas sobre las calles por donde pasa el Santo Entierro."
        ),
        Tradicion(
            id = 3,
            titulo = "Celebraciones de la Feria Agostina",
            descripcion = "Juegos tradicionales, alboradas, jaripeos y coronación de la reina de la feria en honor a la patrona de la ciudad."
        ),
        Tradicion(
            id = 4,
            titulo = "Música y Retretas en el Parque",
            descripcion = "Tradicionales presentaciones musicales de la marimba municipal en el kiosco del Parque Central."
        )
    )

    val gastronomiaList = listOf(
        ProductoGastronomico(
            id = 1,
            nombre = "Café de Santa Rosa de Copán",
            descripcion = "Café de altura con notas aromáticas excepcionales, cultivado en las fértiles montañas de la región.",
            origen = "Montañas locales (Altura superior a 1,200 msnm)"
        ),
        ProductoGastronomico(
            id = 2,
            nombre = "Chanchita Horneada",
            descripcion = "Platillo emblemático de cerdo marinado con especias locales y horneado lentamente hasta lograr una textura crujiente.",
            origen = "Tradición culinaria santarrocense"
        ),
        ProductoGastronomico(
            id = 3,
            nombre = "Atol Chuco",
            descripcion = "Bebida caliente a base de maíz fermentado servida con frijoles negros parados y alguashte en un guacal.",
            origen = "Herencia lenca y tradicional"
        ),
        ProductoGastronomico(
            id = 4,
            nombre = "Ticucos",
            descripcion = "Tamalitos envueltos en tusa de maíz que contienen chipilín y frijoles, cocidos al vapor.",
            origen = "Gastronomía típica regional"
        ),
        ProductoGastronomico(
            id = 5,
            nombre = "Totopostes",
            descripcion = "Deliciosas rosquillas y tortillas tostadas de maíz, ideales para acompañar el café.",
            origen = "Panadería artesanal"
        ),
        ProductoGastronomico(
            id = 6,
            nombre = "Dulces Tradicionales",
            descripcion = "Manjares de leche, coyoles en miel, tabletas de coco y dulces de conserva caseros.",
            origen = "Repostería típica"
        )
    )

    val galeriaList = listOf(
        GaleriaItem(1, "Catedral de Santa Rosa", "Lugares turísticos", "Vista principal de la imponente Catedral.", "catedral1"),
        GaleriaItem(2, "Detalle Arquitectónico", "Arquitectura", "Belleza barroca y neoclásica santarrocense.", "catedral2"),
        GaleriaItem(3, "Parque Central La Libertad", "Lugares turísticos", "Kiosco central y ambiente colonial.", "parquecentral"),
        GaleriaItem(4, "Bicicanopy La Hondura", "Lugares turísticos", "Nueva atracción de canopy en bicicletas.", "bicicanopi1"),
        GaleriaItem(5, "Paseo de los Faroles", "Arquitectura", "Faroles tradicionales iluminando la calle peatonal.", "pase_faroles"),
        GaleriaItem(6, "Centro Histórico", "Arquitectura", "Calles empedradas y casonas coloniales.", "centrohistorico"),
        GaleriaItem(7, "Mirador El Cerrito", "Naturaleza", "Naturaleza y perspectiva única de la ciudad.", "cerrito"),
        GaleriaItem(8, "Ciudad de Santa Rosa", "Cultura", "Paisaje urbano de la Sultana de Occidente.", "santa_rosa1"),
        GaleriaItem(9, "Vista Panorámica", "Lugares turísticos", "Panorama aéreo de la ciudad y su entorno.", "santa_rosa_panorama")
    )
}
