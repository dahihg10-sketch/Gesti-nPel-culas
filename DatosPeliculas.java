public class DatosPeliculas {
    private DatosPeliculas() {
        // Evita crear objetos de esta clase.
    }

    public static int cargar(TablaHash tabla) {
        if (tabla == null) {
            throw new IllegalArgumentException("La tabla hash no puede ser nula.");
        }

        int insertadas = 0;
                if (tabla.insertar(new Elemento("P0001", "Star Wars: Episodio I - La amenaza fantasma", "George Lucas", "Ciencia ficción", 1999, 136, "A", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0002", "Star Wars: Episodio II - El ataque de los clones", "George Lucas", "Ciencia ficción", 2002, 142, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0003", "Star Wars: Episodio III - La venganza de los Sith", "George Lucas", "Ciencia ficción", 2005, 140, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0004", "Star Wars: Episodio IV - Una nueva esperanza", "George Lucas", "Ciencia ficción", 1977, 121, "A", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0005", "Star Wars: Episodio V - El Imperio contraataca", "Irvin Kershner", "Ciencia ficción", 1980, 124, "A", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0006", "Star Wars: Episodio VI - El regreso del Jedi", "Richard Marquand", "Ciencia ficción", 1983, 131, "A", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0007", "Star Wars: Episodio VII - El despertar de la Fuerza", "J. J. Abrams", "Ciencia ficción", 2015, 138, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0008", "Star Wars: Episodio VIII - Los últimos Jedi", "Rian Johnson", "Ciencia ficción", 2017, 152, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0009", "Star Wars: Episodio IX - El ascenso de Skywalker", "J. J. Abrams", "Ciencia ficción", 2019, 142, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0010", "Rogue One: Una historia de Star Wars", "Gareth Edwards", "Ciencia ficción", 2016, 133, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0011", "Han Solo: Una historia de Star Wars", "Ron Howard", "Ciencia ficción", 2018, 135, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0012", "Star Wars: The Clone Wars", "Dave Filoni", "Animación y ciencia ficción", 2008, 98, "A", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0013", "La aventura de los Ewoks", "John Korty", "Aventura y fantasía", 1984, 96, "A", "Disponible"))) {
            insertadas++;
        }
         if (tabla.insertar(new Elemento("P0014", "Ewoks: La batalla por Endor", "Jim Wheat y Ken Wheat", "Aventura y fantasía", 1985, 94, "A", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0015", "LEGO Star Wars: The Empire Strikes Out", "Guy Vasilovich", "Animación y comedia", 2012, 22, "A", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0016", "Spider-Man", "Sam Raimi", "Acción y superhéroes", 2002, 121, "B", "Disponible"))) {
            insertadas++;
        }
                if (tabla.insertar(new Elemento("P0017", "Spider-Man 2", "Sam Raimi", "Acción y superhéroes", 2004, 127, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0018", "Spider-Man 3", "Sam Raimi", "Acción y superhéroes", 2007, 139, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0019", "El sorprendente Hombre-Araña", "Marc Webb", "Acción y superhéroes", 2012, 136, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0020", "El sorprendente Hombre-Araña 2: La amenaza de Electro", "Marc Webb", "Acción y superhéroes", 2014, 142, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0021", "Spider-Man: Lejos de casa", "Jon Watts", "Acción y superhéroes", 2019, 129, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0022", "Spider-Man: Sin camino a casa", "Jon Watts", "Acción y superhéroes", 2021, 148, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0023", "Spider-Man: Un nuevo universo", "Bob Persichetti, Peter Ramsey y Rodney Rothman", "Animación y superhéroes", 2018, 117, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0024", "Spider-Man: A través del Spider-Verso", "Joaquim Dos Santos, Kemp Powers y Justin K. Thompson", "Animación y superhéroes", 2023, 140, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0025", "Los Vengadores", "Joss Whedon", "Acción y superhéroes", 2012, 143, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0026", "Avengers: Era de Ultrón", "Joss Whedon", "Acción y superhéroes", 2015, 141, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0027", "Capitán América: Civil War", "Anthony y Joe Russo", "Acción y superhéroes", 2016, 147, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0028", "Avengers: Infinity War", "Anthony y Joe Russo", "Acción y superhéroes", 2018, 149, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0029", "Avengers: Endgame", "Anthony y Joe Russo", "Acción y superhéroes", 2019, 181, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0030", "Iron Man", "Jon Favreau", "Acción y superhéroes", 2008, 126, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0031", "Black Panther", "Ryan Coogler", "Acción y superhéroes", 2018, 134, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0032", "Doctor Strange: Hechicero supremo", "Scott Derrickson", "Acción y fantasía", 2016, 115, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0033", "Guardianes de la Galaxia", "James Gunn", "Acción y ciencia ficción", 2014, 121, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0034", "Thor: Ragnarok", "Taika Waititi", "Acción y superhéroes", 2017, 130, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0035", "Capitán América: El primer vengador", "Joe Johnston", "Acción y superhéroes", 2011, 124, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0036", "Batman: La máscara del fantasma", "Bruce Timm y Eric Radomski", "Animación y superhéroes", 1993, 76, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0037", "Batman: Bajo la capucha roja", "Brandon Vietti", "Animación y superhéroes", 2010, 75, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0038", "Batman: Año Uno", "Sam Liu y Lauren Montgomery", "Animación y superhéroes", 2011, 64, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0039", "Batman: El regreso del Caballero de la Noche - Parte 1", "Jay Oliva", "Animación y superhéroes", 2012, 76, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0040", "Batman: El regreso del Caballero de la Noche - Parte 2", "Jay Oliva", "Animación y superhéroes", 2013, 78, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0041", "Batman: El asalto de Arkham", "Jay Oliva y Ethan Spaulding", "Animación y superhéroes", 2014, 76, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0042", "Liga de la Justicia: Crisis en dos Tierras", "Sam Liu y Lauren Montgomery", "Animación y superhéroes", 2010, 75, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0043", "Liga de la Justicia: Doom", "Lauren Montgomery", "Animación y superhéroes", 2012, 77, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0044", "Liga de la Justicia: La paradoja del tiempo", "Jay Oliva", "Animación y superhéroes", 2013, 75, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0045", "Liga de la Justicia Oscura: Guerra Apokolips", "Matt Peters y Christina Sotta", "Animación y superhéroes", 2020, 90, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0046", "Superman: Hijo Rojo", "Sam Liu", "Animación y superhéroes", 2020, 84, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0047", "Batman Ninja", "Junpei Mizusaki", "Animación y acción", 2018, 85, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0048", "The Batman", "Matt Reeves", "Acción y misterio", 2022, 176, "B15", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0049", "Batman: El caballero de la noche", "Christopher Nolan", "Acción y crimen", 2008, 152, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0050", "Violet y Finch", "Brett Haley", "Romance y drama", 2020, 107, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0051", "Bajo la misma estrella", "Josh Boone", "Romance y drama", 2014, 126, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0052", "A dos metros de ti", "Justin Baldoni", "Romance y drama", 2019, 116, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0053", "Yo antes de ti", "Thea Sharrock", "Romance y drama", 2016, 110, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0054", "Diario de una pasión", "Nick Cassavetes", "Romance y drama", 2004, 123, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0055", "10 cosas que odio de ti", "Gil Junger", "Comedia romántica", 1999, 97, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0056", "Cuestión de tiempo", "Richard Curtis", "Romance y fantasía", 2013, 123, "B", "Disponible"))) {
            insertadas++;
        }
         if (tabla.insertar(new Elemento("P0057", "Orgullo y prejuicio", "Joe Wright", "Romance y drama", 2005, 129, "A", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0058", "La La Land: Una historia de amor", "Damien Chazelle", "Romance y musical", 2016, 128, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0059", "Eterno resplandor de una mente sin recuerdos", "Michel Gondry", "Romance y ciencia ficción", 2004, 108, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0060", "Las ventajas de ser invisible", "Stephen Chbosky", "Romance y drama", 2012, 103, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0061", "Cartas a Julieta", "Gary Winick", "Romance y comedia", 2010, 105, "A", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0062", "Actividad paranormal", "Oren Peli", "Terror sobrenatural", 2007, 86, "B15", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0063", "Actividad paranormal 2", "Tod Williams", "Terror sobrenatural", 2010, 91, "B15", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0064", "Actividad paranormal 3", "Henry Joost y Ariel Schulman", "Terror sobrenatural", 2011, 83, "B15", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0065", "Actividad paranormal 4", "Henry Joost y Ariel Schulman", "Terror sobrenatural", 2012, 88, "B15", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0066", "Actividad paranormal: Los señalados", "Christopher Landon", "Terror sobrenatural", 2014, 84, "B15", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0067", "Actividad paranormal: La dimensión fantasma", "Gregory Plotkin", "Terror sobrenatural", 2015, 88, "B15", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0068", "Actividad paranormal: Vínculos familiares", "William Eubank", "Terror sobrenatural", 2021, 98, "B15", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0069", "El conjuro", "James Wan", "Terror sobrenatural", 2013, 112, "B15", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0070", "El conjuro 2", "James Wan", "Terror sobrenatural", 2016, 134, "B15", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0071", "La noche del demonio: Capítulo 2", "James Wan", "Terror sobrenatural", 2013, 106, "B15", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0072", "Hereditary", "Ari Aster", "Terror sobrenatural", 2018, 127, "C", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0073", "La ouija", "Stiles White", "Terror sobrenatural", 2014, 89, "B15", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0074", "REC", "Jaume Balagueró y Paco Plaza", "Terror", 2007, 78, "C", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0075", "Sinister", "Scott Derrickson", "Terror", 2012, 110, "C", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0076", "Quiero comerme tu páncreas", "Shinichiro Ushijima", "Anime y romance", 2018, 108, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0077", "Your Name", "Makoto Shinkai", "Anime y romance", 2016, 106, "A", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0078", "El tiempo contigo", "Makoto Shinkai", "Anime y romance", 2019, 112, "A", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0079", "Una voz silenciosa", "Naoko Yamada", "Anime y drama", 2016, 130, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0080", "El jardín de las palabras", "Makoto Shinkai", "Anime y romance", 2013, 46, "A", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0081", "El himno del corazón", "Tatsuyuki Nagai", "Anime y romance", 2015, 119, "A", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0082", "Josee, el tigre y los peces", "Kotaro Tamura", "Anime y romance", 2020, 99, "A", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0083", "5 centímetros por segundo", "Makoto Shinkai", "Anime y romance", 2007, 63, "A", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0084", "El castillo ambulante", "Hayao Miyazaki", "Anime y fantasía", 2004, 119, "A", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0085", "El túnel de los deseos", "Tomohisa Taguchi", "Anime y romance", 2022, 83, "A", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0086", "Los juegos del hambre", "Gary Ross", "Ciencia ficción y aventura", 2012, 142, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0087", "Los juegos del hambre: En llamas", "Francis Lawrence", "Ciencia ficción y aventura", 2013, 146, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0088", "Los juegos del hambre: Sinsajo - Parte 1", "Francis Lawrence", "Ciencia ficción y aventura", 2014, 123, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0089", "Los juegos del hambre: Sinsajo - Parte 2", "Francis Lawrence", "Ciencia ficción y aventura", 2015, 137, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0090", "Balada de pájaros cantores y serpientes", "Francis Lawrence", "Ciencia ficción y aventura", 2023, 157, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0091", "Divergente", "Neil Burger", "Ciencia ficción y aventura", 2014, 139, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0092", "Maze Runner: Correr o morir", "Wes Ball", "Ciencia ficción y aventura", 2014, 113, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0093", "Interestelar", "Christopher Nolan", "Ciencia ficción", 2014, 169, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0094", "El origen", "Christopher Nolan", "Ciencia ficción y acción", 2010, 148, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0095", "La llegada", "Denis Villeneuve", "Ciencia ficción y drama", 2016, 116, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0096", "Matrix", "Lana y Lilly Wachowski", "Ciencia ficción y acción", 1999, 136, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0097", "Duna", "Denis Villeneuve", "Ciencia ficción y aventura", 2021, 155, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0098", "Duna: Parte Dos", "Denis Villeneuve", "Ciencia ficción y aventura", 2024, 166, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0099", "Ready Player One: Comienza el juego", "Steven Spielberg", "Ciencia ficción y aventura", 2018, 140, "B", "Disponible"))) {
            insertadas++;
        }
        if (tabla.insertar(new Elemento("P0100", "Jurassic Park", "Steven Spielberg", "Ciencia ficción y aventura", 1993, 127, "B", "Disponible"))) {
            insertadas++;
        }

        return insertadas;
    }
}
