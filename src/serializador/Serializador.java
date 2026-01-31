package serializador;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import modelo.Salon;

public class Serializador {

    private static final Serializador INSTANCIA = new Serializador();
    private Salon[][] salones;

    public Serializador() {
        this.salones = leerSalones();
    }

    public static Serializador getINSTANCIA() {
        return INSTANCIA;
    }

    public Salon[][] getSalones() {
        return salones;
    }

    private Salon[][] leerSalones() {
        try {
            FileInputStream archivo = new FileInputStream("src/serializador/estudiantes.dat");
            ObjectInputStream lector = new ObjectInputStream(archivo);
            return (Salon[][]) lector.readObject();
        } catch (IOException | ClassNotFoundException ex) {
            salones = new Salon[3][5];
            for (int i = 0; i < salones.length; i++) {
                for (int j = 0; j < salones[i].length; j++) {
                    salones[i][j] = new Salon();
                }
            }
        }
        return salones;
    }
}
