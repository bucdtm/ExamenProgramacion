package paqueteFoodPlanner;


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

public class Main {

    static final String RUTAORIGINAL = "platos.txt";
    static final String RUTAPLATOS = "platos_stream.txt";
    static final String RUTAJSON = "platos_json_original.txt";
    static final String RUTAJSONPERSO = "platos_json_personalizado.txt";

    public static void main(String[] args) {
        List<Plato> platos = platosParseados(RUTAPLATOS);
        handlerPlato(platos,RUTAPLATOS);
        serializaJSON(platos, RUTAJSON);
        reparacionFicheroOriginal(platos,RUTAJSONPERSO);
    }
    static List<Plato> platosParseados(String archivo){
        List<Plato> platos = new ArrayList<>();
        Plato platoActual = null;

        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (linea.startsWith("PLATO|")) {
                    if (platoActual != null && platoActual.getValoracion() >= 70 && platoActual.getIngredientes().size() == 3) {
                        platos.add(platoActual);
                    }
                    String[] partes = linea.split("\\|");
                    platoActual = new Plato();
                    platoActual.setNombre(partes[1]);
                    platoActual.setValoracion(Integer.parseInt(partes[2]));
                } else if (linea.startsWith("INGREDIENTE|") && platoActual != null) {
                    String[] partes = linea.split("\\|");
                    platoActual.addIngrediente(partes[1]);
                }
            }
            if (platoActual != null && platoActual.getValoracion() >= 70 && platoActual.getIngredientes().size() == 3) {
                platos.add(platoActual);
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
            e.printStackTrace();
        }
        return platos;
    }
    static void handlerPlato(List<Plato> listaPlatos, String archivo){
        List<Plato> ordenValoracion = listaPlatos.stream()
                .sorted(Comparator.comparing(Plato::getValoracion).reversed().thenComparing(Plato::getNombre))
                .collect(Collectors.toList());
        try (BufferedWriter escribir = new BufferedWriter(new FileWriter(archivo, false))) {
            for (Plato plato : ordenValoracion) {
                escribir.write(plato.toString());
                escribir.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al escribir en el fichero: " + e.getMessage());
        }
    }
    static void serializaJSON(List<Plato> listaPlatos, String archivo){
        try {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            Files.writeString(Paths.get(archivo), gson.toJson(listaPlatos));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    static void reparacionFicheroOriginal(List<Plato> listaPlatos, String archivo){
        try (BufferedWriter escribir = new BufferedWriter(new FileWriter(archivo, false))) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            List<Map<String, Object>> platosPersonalizados = new ArrayList<>();

            int count = 1;
            for (Plato plato : listaPlatos) {
                if (count > 20) break;
                plato.setNombre(count + ". " + plato.getNombre() + " Pablo");

                Map<String, Object> platoMap = new HashMap<>();
                platoMap.put("nombre", plato.getNombre());
                platoMap.put("valoracion", plato.getValoracion());
                platoMap.put("calorias", plato.getCalorias());
                platoMap.put("ingredientes", plato.getIngredientes());

                platosPersonalizados.add(platoMap);
                count++;
            }

            escribir.write(gson.toJson(platosPersonalizados));
        } catch (IOException e) {
            System.err.println("Error al escribir en el fichero: " + e.getMessage());
        }
    }
}



























