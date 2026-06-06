public class Main {
    public static void main(String[] args) {
        Streaming netflix = new Streaming("Netflix", 120, 6, 3, true);
        Musica spotify = new Musica("Spotify", 100, 12, "premium");
        Cloud cloudCorp = new Cloud("AWS Cloud", 500, 10, 200, "Corporativo");
        Cloud cloudStartup = new Cloud("Cloud Basico", 300, 4, 50, "Startup");

        Servicio[] servicios = { netflix, spotify, cloudCorp, cloudStartup };

        for (Servicio s : servicios) {
            System.out.println(s.getNombre() + " -> $" + s.calcularCosto());
        }
    }
}

class Servicio {
    private String nombre;
    private double costoBase;

    public Servicio(String nombre, double costoBase) {
        this.nombre = nombre;
        this.costoBase = costoBase;
    }

    public String getNombre() {
        return nombre;
    }

    public double getCostoBase() {
        return costoBase;
    }

    public double calcularCosto() {
        return costoBase;
    }
}

class ServicioSuscripcion extends Servicio {
    private int meses;

    public ServicioSuscripcion(String nombre, double costoBase, int meses) {
        super(nombre, costoBase);
        this.meses = meses;
    }

    public int getMeses() {
        return meses;
    }

    public double calcularCosto() {
        return getCostoBase() * meses;
    }
}

class ServicioEmpresarial extends Servicio {
    private int empleados;

    public ServicioEmpresarial(String nombre, double costoBase, int empleados) {
        super(nombre, costoBase);
        this.empleados = empleados;
    }

    public int getEmpleados() {
        return empleados;
    }

    public double calcularCosto() {
        return getCostoBase() + (empleados * 20);
    }
}

class Streaming extends ServicioSuscripcion {
    private int pantallas;
    private boolean premiumExtra;

    public Streaming(String nombre, double costoBase, int meses, int pantallas, boolean premiumExtra) {
        super(nombre, costoBase, meses);
        this.pantallas = pantallas;
        this.premiumExtra = premiumExtra;
    }

    public double calcularCosto() {
        double costo = super.calcularCosto();
        costo = costo + (pantallas * 50);
        if (premiumExtra) {
            costo = costo + 100;
        }
        return costo;
    }
}

class Musica extends ServicioSuscripcion {
    private String calidad;

    public Musica(String nombre, double costoBase, int meses, String calidad) {
        super(nombre, costoBase, meses);
        this.calidad = calidad;
    }

    public double calcularCosto() {
        double costo = super.calcularCosto();
        if (calidad.equals("baja")) {
            costo = costo + 0;
        } else if (calidad.equals("media")) {
            costo = costo + 50;
        } else if (calidad.equals("alta")) {
            costo = costo + 100;
        } else if (calidad.equals("premium")) {
            costo = costo + 200;
        }
        return costo;
    }
}

class Cloud extends ServicioEmpresarial {
    private int almacenamiento;
    private String tipoEmpresa;

    public Cloud(String nombre, double costoBase, int empleados, int almacenamiento, String tipoEmpresa) {
        super(nombre, costoBase, empleados);
        this.almacenamiento = almacenamiento;
        this.tipoEmpresa = tipoEmpresa;
    }

    public double calcularCosto() {
        double costo = super.calcularCosto();
        costo = costo + (almacenamiento * 5);
        if (tipoEmpresa.equals("Corporativo")) {
            costo = costo + 500;
        }
        return costo;
    }
}