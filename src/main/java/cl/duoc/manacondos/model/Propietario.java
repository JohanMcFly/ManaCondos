package cl.duoc.manacondos.model;

public class Propietario
{
    private String rut;
    private String nombre;

    public Propietario(String rut, String nombre)
    {
        setRut(rut);
        setNombre(nombre);
    }

    public String getRut()
    {
        return rut;
    }

    public String getNombre()
    {
        return nombre;
    }

    public void setRut(String rut)
    {
        if (rut == null || rut.isBlank())
        {
            throw new IllegalArgumentException("El rut no puede estar vacío");
        }
        String limpio = limpiarRut(rut);
        if (limpio.length() < 8 || limpio.length() > 9)
        {
            throw new IllegalArgumentException("El rut debe tener 7 u 8 números + el dígito verificador");
        }
        String numero = limpio.substring(0,limpio.length() - 1);
        String digito = limpio.substring(limpio.length() - 1);

        try
        {
            Integer.parseInt(numero);
        }
        catch (NumberFormatException e)
        {
            throw new IllegalArgumentException("El rut solo puede tener números antes del guión");
        }
        if (!digito.equals("K"))
        {
            try
            {
                Integer.parseInt(digito);
            }
            catch (NumberFormatException e)
            {
                throw new IllegalArgumentException("El dígito verificador puede ser un número o K");
            }
        }
        this.rut = numero + "-" + digito;
    }

    private String limpiarRut(String rut)
    {
        return rut.replace(".", "").replace("-", "").trim().toUpperCase();
    }

    public void setNombre(String nombre)
    {
        if (nombre == null || nombre.isBlank())
        {
            throw new IllegalArgumentException("El nombre del propietario no puede estar vacío");
        }
        this.nombre = nombre.trim();
    }

}
