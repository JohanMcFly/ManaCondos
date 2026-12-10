package cl.duoc.manacondos.model;

public abstract class Unidad
{
    public static final String PENDIENTE  = "Pendiente";
    public static final String PAGADO     = "Pagado";
    public static final String CONCILIADO = "Conciliado";

    private String codigo;
    private double metrosCuadrados;
    private Propietario propietario;
    private String estado;

    protected Unidad(String codigo, double metrosCuadrados, Propietario propietario)
    {
        setCodigo(codigo);
        setMetrosCuadrados(metrosCuadrados);
        setPropietario(propietario);
        setEstado(PENDIENTE);

    }
    protected Unidad(String codigo, double metrosCuadrados, Propietario propietario, String estado)
    {
        setCodigo(codigo);
        setMetrosCuadrados(metrosCuadrados);
        setPropietario(propietario);
        setEstado(estado);
    }

    public String getCodigo()
    {
        return codigo;
    }

    public double getMetrosCuadrados()
    {
        return metrosCuadrados;
    }

    public Propietario getPropietario()
    {
        return propietario;
    }

    public String getEstado()
    {
        return estado;
    }

    public void setCodigo(String codigo)
    {
        if (codigo == null || codigo.isBlank())
        {
            throw new IllegalArgumentException("El código no puede estar vacío");
        }
        String valor = codigo.trim().toUpperCase();

        if (!valor.startsWith(getPrefijo() + "-") || valor.length() != 7)
        {
            throw new IllegalArgumentException("El código debe tener el formato " + getPrefijo() + "-000.");
        }
        try
        {
            Integer.parseInt (valor.substring(4));
        }
        catch (NumberFormatException e)
        {
            throw new IllegalArgumentException("El código debe terminar con 3 números");
        }

        this.codigo = valor;
    }

    public void setMetrosCuadrados(double metrosCuadrados)
    {
        if (metrosCuadrados < getMetrosMinimos() || metrosCuadrados > getMetrosMaximos())
        {
            throw new IllegalArgumentException("Los metros cuadrados de " + getTipo() + " no pueden ser menores a " +
                      getMetrosMinimos() + " y no pueden ser mayores a " + getMetrosMaximos() + "." );
        }

        this.metrosCuadrados = metrosCuadrados;
    }

    public void setPropietario(Propietario propietario)
    {
        if (propietario == null)
        {
            throw new IllegalArgumentException("La unidad debe tener un propietario");
        }
        this.propietario = propietario;
    }

    public void setEstado(String estado) {
        if (estado == null || !(estado.equalsIgnoreCase(PENDIENTE)
                || estado.equalsIgnoreCase(PAGADO)
                || estado.equalsIgnoreCase(CONCILIADO))) {
            throw new IllegalArgumentException("El estado debe ser Pendiente, Pagado o Conciliado");
        }

        this.estado = estado;
    }

    public abstract String getTipo();

    public abstract double calcularGastoComun();

    public abstract String getPrefijo();

    public abstract double getMetrosMinimos();

    public abstract double getMetrosMaximos();


}
