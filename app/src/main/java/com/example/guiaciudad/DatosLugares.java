package com.example.guiaciudad;

import static android.os.Build.VERSION_CODES_FULL.R;

public class DatosLugares {
    public static Lugar[] getLugares(int pestana) {
        int foto = R;

        if (pestana == 0) {
            return new Lugar[]{new Lugar("Sagrada Família", "Basílica diseñada por Antoni Gaudí, en construcción desde 1882. Es el monumento más visitado de Barcelona.", "Carrer de Mallorca, 401, 08013 Barcelona", "652365897", "https://sagradafamilia.org", 41.4036, 2.1744, foto),
                    new Lugar("Park Güell","Parque de Gaudí con mosaicos de colores y unas vistas increíbles de toda la ciudad.", "Carrer d'Olot, s/n, 08024 Barcelona", "698745231", "https://parkguell.barcelona", 41.4145, 2.1527, foto)
            };
        } else if (pestana == 1) {
            return new Lugar[]{new Lugar("Arrabal Carne Fuego y Vino", "Calidad de carne sobresaliente, con platos como el vacío y las empanadas que destacan por su sabor.", "Carrer de Bretón de los Herreros, 18, 08012, Barcelona", "625489741", "https://arrabalcarnefuegoyvino.org", 45.4145, 2.1527, foto),
                    new Lugar("Tapan Music Hall", "La comida es variada y deliciosa, con platos exquisitos como el Strogonoff y la ensalada de setas y pavo ahumado.", "Carrer del Carme, 33, 08001, Barcelona", "654789321", "https://tapanmusichall.com", 41.3881, 2.1873, foto)

            };
        } else {
            return new Lugar[]{
                    new Lugar("Parc de la Ciutadella","Gran parque para pasear, con lago, zoo y el Parlament de Catalunya.", "Passeig de Picasso, 21, 08003 Barcelona", "010", "https://www.barcelona.cat", 41.3881, 2.1873, foto),
                    new Lugar("Tibidabo", "Parque de atracciones en lo alto de la montaña, con vistas a toda Barcelona.", "Plaça del Tibidabo, 3-4, 08035 Barcelona", "+34932117942", "https://www.tibidabo.cat", 41.4225, 2.1190, foto)
            };
        }
    }
}