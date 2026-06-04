package model;

/**
 * Clase que representa materiales críticos (ej. explosivos, repuestos de excavadoras).
 * Implementa los pilares de HERENCIA y POLIMORFISMO.
 */
public class InsumoCritico extends Producto {
    private String areaDestino;

    // Constructor parametrizado que invoca al constructor de la clase padre (super)
    public InsumoCritico(int idProducto, String codigo, String nombre, int stock, int stockMinimo, String areaDestino) {
        super(idProducto, codigo, nombre, stock, stockMinimo);
        this.areaDestino = areaDestino;
    }

    // Sobreescritura polimórfica del método de control de alertas
    @Override
    public boolean requiereReposicion() {
        // Alerta crítica: se activa si el stock cae por debajo del mínimo más un 20% de seguridad
        return this.getStock() <= (this.getStockMinimo() * 1.2);
    }

    public String getAreaDestino() { return areaDestino; }
    public void setAreaDestino(String areaDestino) { this.areaDestino = areaDestino; }
}