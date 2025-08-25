
public class Veterinaria {
    private String nombre;
    private String ubicacion;
    private String nit;
    private double valorBase;
    private Mascota[] listaMascotas;

    public Veterinaria(String nombre, String ubicacion, String nit, double valorBase) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.nit = nit;
        this.valorBase = valorBase;
        this.listaMascotas = new Mascota[10];
    }

    public double calcularCosto(Mascota mascota) {
        double costo = valorBase;

        switch (mascota.getEspecie().toLowerCase()) {
            case "perro":
                costo += 20000;
                break;
            case "gato":
                costo += 15000;
                break;
            default:
                costo += 10000;
        }

        if (mascota.getEdad() > 10) {
            costo += 10000;
        }

        return costo;
    }

    public boolean agregarMascota(String nombre, String especie,
                                  String raza, int edad, String numIdentificacion,
                                  String nombrePropietario) {

        Propietario propietario = new Propietario(nombrePropietario, "1234", "calle 43");
        Mascota nuevaMascota = new Mascota(nombre, especie, raza, edad, numIdentificacion, propietario);

        for (int i = 0; i < listaMascotas.length; i++) {
            if (listaMascotas[i] != null && listaMascotas[i].getNumIdentificacion().equals(numIdentificacion)) {
                return false;
            }
        }
        for (int i = 0; i < listaMascotas.length; i++) {
            if (listaMascotas[i] == null) {
                listaMascotas[i] = nuevaMascota;
                return true;
            }
        }
        return false;
    }

    public String obtenerListaMascotas() {
        StringBuilder sb = new StringBuilder("Lista de Mascotas:\n");
        for (Mascota m : listaMascotas) {
            if (m != null) {
                sb.append("Nombre: ").append(m.getNombre())
                        .append(", Especie: ").append(m.getEspecie())
                        .append(", Raza: ").append(m.getRaza())
                        .append(", Edad: ").append(m.getEdad())
                        .append(", Dueño: ").append(m.getPropietario().getNombre())
                        .append(", Valor Consulta: $").append(calcularCosto(m))
                        .append("\n");
            }
        }
        return sb.toString();
    }


    public Mascota buscarMascota(String numIdentificacion) {
        for (Mascota m : listaMascotas) {
            if (m != null && m.getNumIdentificacion().equals(numIdentificacion)) {
                return m;
            }
        }
        return null;
    }

    public boolean eliminarMascota(String numIdentificacion) {
        for (int i = 0; i < listaMascotas.length; i++) {
            if (listaMascotas[i] != null && listaMascotas[i].getNumIdentificacion().equals(numIdentificacion)) {
                listaMascotas[i] = null;
                return true;
            }
        }
        return false;
    }

    public boolean actualizarMascota(String numIdentificacion, String nuevoNombre, int nuevaEdad) {
        Mascota m = buscarMascota(numIdentificacion);
        if (m != null) {
            m.setNombre(nuevoNombre);
            m.setEdad(nuevaEdad);
            return true;
        }
        return false;
    }
}
