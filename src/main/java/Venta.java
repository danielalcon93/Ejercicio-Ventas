import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@AllArgsConstructor
@Getter
@Setter
public class Venta {

    private long id;
    private String producto;
    private String categoria;
    private String pais;
    private int cantidad;
    private double precioUnitario;
    private LocalDate fecha;
    private MetodoPago metodoPago;


    //toString
    @Override
    public String toString() {
        return "ID: " + id +
                " | " + producto +
                " | " + categoria +
                " | " + pais +
                " | " + cantidad + " uds x " + precioUnitario + "€ = " + getTotalLinea() + "€" +
                " | " + fecha +
                " | " + metodoPago;
    }

    //Metodo
    public double getTotalLinea(){
        return cantidad*precioUnitario;
    }


}
