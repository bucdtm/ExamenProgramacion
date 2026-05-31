package paqueteESports;

import java.util.*;

public class LeagueSystem {
    public static Map<String, List<Player>> mapaJuegoPlayer = new HashMap<>();

    public void addPlayer(String game, Player p) {

        mapaJuegoPlayer.computeIfAbsent(game, k -> new ArrayList<>());
        if (mapaJuegoPlayer.get(game).stream().noneMatch(player -> player.getNick().equals(p.getNick()))) {
            mapaJuegoPlayer.get(game).add(p);
        } else {
            System.out.println("El jugador con el nick " + p.getNick() + " ya está registrado en el juego " + game);
        }
    }
    public static void rellenarVitrina(Player p, String... premios){
        p.trofeos = premios;
    }

    public void transferLegacy(String game, String retiredNick) {
        List<Player> listaJugadores = mapaJuegoPlayer.get(game);
        
        if (listaJugadores == null) {
            System.out.println("El juego " + game + " no existe en el sistema.");
            return;
        }

        boolean jugadorEncontrado = false;
        for (int i = 0; i < listaJugadores.size(); i++) {
            Player player = listaJugadores.get(i);
            if (player.getNick().equals(retiredNick)) {
                jugadorEncontrado = true;

                long trofeosUnicos = Arrays.stream(player.getTrofeos()).distinct().count();
                System.out.println("Número de trofeos: " + trofeosUnicos);
                System.out.println("Puntos de habilidad huérfanos: " + player.getSkillPoints());

                listaJugadores.remove(i);
                break;
            }
        }

        if (!jugadorEncontrado) {
            System.out.println("El jugador " + retiredNick + " no participa en el juego (" + game + ")");
        }
    }
    public static void showLeagues(){
        System.out.println("Juego League of Legends \n ***********************  \n "+ mapaJuegoPlayer.get("League of Legends"));
        System.out.println();
        System.out.println("Juego Valorant \n ***********************  \n "+ mapaJuegoPlayer.get("Valorant"));

    }

}
