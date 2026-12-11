package cl.duoc.manacondos.model;

public class Estacionamiento extends Unidad implements Ubicable
{
    public static final String TIPO    = "Estacionamiento";
    public static final String PREFIJO = "EST";
    public static final double METROS_MINIMOS = 10;
    public static final double METROS_MAXIMOS = 30;
    public static final double LIMITE_TRAMO   = 15;
    public static final double CUOTA_PEQUENO  = 10000;
    public static final double CUOTA_GRANDE   = 15000;

    private boolean techado;
    private int nivel;

    public Estacionamiento(String codigo, double metrosCuadrados, Propietario propietario, boolean techado, int nivel)
    {
        super(codigo, metrosCuadrados, propietario);
        setTechado(techado);
        setNivel(nivel);
    }

    public Estacionamiento(String codigo, double metrosCuadrados, Propietario propietario, String estado, boolean techado, int nivel)
    {
        super(codigo, metrosCuadrados, propietario, estado);
        setTechado(techado);
        setNivel(nivel);
    }

    public boolean isTechado()
    {
        return techado;
    }

    public int getNivel()
    {
        return nivel;
    }

    public void setTechado(boolean techado)
    {
        this.techado = techado;
    }

    public void setNivel(int nivel)
    {
        if (nivel < -3 || nivel > -1)
        {
            throw new IllegalArgumentException("El nivel debe ser un número entero entre -3 y -1");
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
        if (getMetrosCuadrados() <= LIMITE_TRAMO)
        {
            return CUOTA_PEQUENO;
        }
        else
        {
            return CUOTA_GRANDE;
        }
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
