package cl.duoc.manacondos.model;

public class Departamento extends Unidad
{
    public static final String TIPO = "Departamento";
    public static final String PREFIJO = "DEP";
    public static final double PRECIO_X_METRO = 1500;
    public static final double METROS_MINIMOS = 20;
    public static final double METROS_MAXIMOS = 200;

    private int piso;
    private int dormitorios;

    public Departamento(String codigo, double metrosCuadrados, Propietario propietario, int piso, int dormitorios)
    {
        super(codigo, metrosCuadrados, propietario);
        setPiso(piso);
        setDormitorios(dormitorios);

    }

    public Departamento(String codigo, double metrosCuadrados, Propietario propietario, String estado, int piso, int dormitorios)
    {
        super(codigo, metrosCuadrados, propietario, estado);
        setPiso(piso);
        setDormitorios(dormitorios);
    }

    public int getPiso()
    {
        return piso;
    }

    public int getDormitorios()
    {
        return dormitorios;
    }

    public void setPiso(int piso)
    {
        if (piso < 1 || piso>20)
        {
            throw new IllegalArgumentException("El piso debe estar entre 1 y 20");
        }
        this.piso = piso;
    }

    public void setDormitorios(int dormitorios)
    {
        if (dormitorios < 1 || dormitorios > 4)
        {
            throw new IllegalArgumentException("Los dormitorios deben estar entre 1 y 4");
        }
        this.dormitorios = dormitorios;
    }

    @Override
    public String getTipo()
    {
        return TIPO;
    }

    @Override
    public double calcularGastoComun()
    {
        return getMetrosCuadrados() * PRECIO_X_METRO;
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
