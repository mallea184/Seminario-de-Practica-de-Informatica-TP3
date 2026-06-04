package model;

/**
 * Clase abstracta que representa la base del inventario minero.
 * Implementa el pilar de ABSTRACCIÓN y ENCAPSAMIENTO.
 */
public abstract class Producto {
    // Atributos encapsulados (privados)
    private int idProducto;
    private String codigo;
    private String nombre;
    private int stock;
    private int stockMinimo;

    // Constructor por defecto (vacío) requerido por convención
    public Producto() {}

    // Constructor parametrizado para la inicialización explícita de objetos
    public Producto(int idProducto, String codigo, String nombre, int stock, int stockMinimo) {
        this.idProducto = idProducto;
        this.codigo = codigo;
        this.nombre = nombre;
        this.stock = stock;
        this.stockMinimo = stockMinimo;
    }

    /**
     * Método abstracto para ser resuelto por las clases derivadas.
     * Implementa el pilar de POLIMORFISMO.
     */
    public abstract boolean requiereReposicion();

    // Métodos públicos de acceso (Getters y Setters)
    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public int getStockMinimo() { return stockMinimo; }
    public void setStockMinimo(int stockMinimo) { this.stockMinimo = stockMinimo; }
}