package cl.duoc.manacondos.model;

public class Bodega extends Unidad implements Ubicable
{
    public static final String TIPO = "Bodega";
    public static final String PREFIJO = "BOD";
    public static final double METROS_MINIMOS = 2;
    public static final double METROS_MAXIMOS = 20;
    public static final double CARGO_BASE = 3000;
    public static final double PRECIO_X_METRO = 800;

    private int nivel;
    private boolean ventilacion;

    public Bodega(String codigo, double metrosCuadrados, Propietario propietario, int nivel, boolean ventilacion)
    {
        super(codigo, metrosCuadrados, propietario);
        setNivel(nivel);
        setVentilacion(ventilacion);
    }

    public Bodega(String codigo, double metrosCuadrados, Propietario propietario, String estado, int nivel, boolean ventilacion)
    {
        super(codigo, metrosCuadrados, propietario, estado);
        setNivel(nivel);
        setVentilacion(ventilacion);
    }

    public int getNivel()
    {
        return nivel;
    }

    public boolean isVentilacion()
    {
        return ventilacion;
    }

    public void setVentilacion(boolean ventilacion)
    {
        this.ventilacion = ventilacion;
    }

    public void setNivel(int nivel)
    {
        if (nivel < -2 || nivel > 0)
        {
            throw new IllegalArgumentException("Los niveles de bodega deben estar entre -2 y 0");
        }
        this.nivel = nivel;
    }

    @Override
    public String getTipo()
    {
        return TIPO;
    }

    @Override
    public double calcularGastoComun()
    {
        return getMetrosCuadrados() * PRECIO_X_METRO + CARGO_BASE;
    }

    @Override
    public String getPrefijo()
    {
        return PREFIJO;
    }

    @Override
    public double getMetrosMinimos()
    {
        return METROS_MINIMOS;
    }

    @Override
    public double getMetrosMaximos()
    {
        return METROS_MAXIMOS;
    }
}
