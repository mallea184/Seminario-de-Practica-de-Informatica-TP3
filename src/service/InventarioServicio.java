package service;

import model.Producto;
import exception.StockInsuficienteException;
import java.util.ArrayList;
import java.util.List;

public class InventarioServicio {
    private List<Producto> productos;

    public InventarioServicio() {
        this.productos = new ArrayList<>();
    }

    public void registrarProducto(Producto producto) {
        productos.add(producto);
    }

    public List<Producto> obtenerProductos() {
        return productos;
    }

    // Algoritmo de Búsqueda Secuencial por Código de Insumo
    public Producto buscarPorCodigo(String codigo) {
        for (Producto p : productos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        return null;
    }

    public void registrarSalida(String codigo, int cantidad) throws StockInsuficienteException {
        Producto producto = buscarPorCodigo(codigo);
        
        if (producto == null) {
            System.out.println("❌ Error: El producto con codigo " + codigo + " no existe.");
            return;
        }

        if (producto.getStock() < cantidad) {
            throw new StockInsuficienteException("❌ Movimiento Rechazado: Stock insuficiente. Disponible: " 
                    + producto.getStock() + " unidades. Solicitado: " + cantidad);
        }

        producto.setStock(producto.getStock() - cantidad);
        System.out.println("✅ Salida registrada con exito. Nuevo stock de " + producto.getNombre() + ": " + producto.getStock());
    }
}