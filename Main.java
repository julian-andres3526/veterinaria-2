
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Veterinaria nuevaVeterinaria = new Veterinaria("Vida Animal", "Calle 30", "125689", 30000);

        boolean respuestaCreacion = nuevaVeterinaria.agregarMascota(
                "lola", "Perro", "Pincher", 11, "12345678", "carlos");
        JOptionPane.showMessageDialog(null, nuevaVeterinaria.obtenerListaMascotas());
        if (respuestaCreacion) {
            JOptionPane.showMessageDialog(null, "Mascota agregada correctamente");
        } else {
            JOptionPane.showMessageDialog(null, "Mascota no agregada");
        }

        boolean respuestaCreacion2 = nuevaVeterinaria.agregarMascota(
                "cheque", "Perro", "san bernardo", 5, "12345678", "Julian");
        if (respuestaCreacion2) {
            JOptionPane.showMessageDialog(null, "Mascota agregada correctamente");
        } else {
            JOptionPane.showMessageDialog(null, "Mascota no agregada");
        }

        JOptionPane.showMessageDialog(null, nuevaVeterinaria.obtenerListaMascotas());{
    }
}

}
