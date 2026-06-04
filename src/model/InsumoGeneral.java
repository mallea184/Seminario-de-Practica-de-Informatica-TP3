package model;

/**
 * Clase que representa insumos generales del depósito.
 * Implementa los pilares de HERENCIA y POLIMORFISMO.
 */
public class InsumoGeneral extends Producto {

    public InsumoGeneral(int idProducto, String codigo, String nombre, int stock, int stockMinimo) {
        super(idProducto, codigo, nombre, stock, stockMinimo);
    }

    // Sobreescritura polimórfica del método conforme a reglas generales de negocio
    @Override
    public boolean requiereReposicion() {
        // Alerta estándar: se activa estrictamente cuando el stock es menor o igual al mínimo
        return this.getStock() <= this.getStockMinimo();
    }
}