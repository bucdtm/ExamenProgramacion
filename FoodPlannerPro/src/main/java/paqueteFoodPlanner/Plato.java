package paqueteFoodPlanner;

import java.util.ArrayList;
import java.util.List;

public class Plato {
    String nombre;
    int valoracion;
    int calorias;
    List<String> ingredientes;

    public Plato() {
        this.ingredientes = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getValoracion() {
        return valoracion;
    }

    public void setValoracion(int valoracion) {
        this.valoracion = valoracion;
    }

    public int getCalorias() {
        return calorias;
    }

    public void setCalorias(int calorias) {
        this.calorias = calorias;
    }

    public List<String> getIngredientes() {
        return ingredientes;
    }

    public void addIngrediente(String ingrediente) {
        this.ingredientes.add(ingrediente);
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("PLATO|").append(nombre).append("|").append(valoracion).append("\n");
        for (String ingrediente : ingredientes) {
            builder.append("INGREDIENTE|").append(ingrediente).append("\n");
        }
        return builder.toString().trim();
    }
}
