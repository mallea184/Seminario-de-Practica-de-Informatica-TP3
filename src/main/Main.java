package main;

import model.Producto;
import model.InsumoCritico;
import model.InsumoGeneral;
import service.InventarioServicio;
import exception.StockInsuficienteException;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InventarioServicio inventario = new InventarioServicio();
        Scanner scanner = new Scanner(System.in);
        
        // Precarga de objetos usando constructores parametrizados
        inventario.registrarProducto(new InsumoCritico(1, "CRIT-01", "Explosivo Indugel", 50, 20, "Extraccion"));
        inventario.registrarProducto(new InsumoGeneral(2, "GEN-01", "Casco de Seguridad de Obra", 15, 10));
        inventario.registrarProducto(new InsumoCritico(3, "CRIT-02", "Filtro de Aire Extractor", 8, 10, "Ventilacion"));

        int opcion = 0;

        do {
            System.out.println("\n================================================");
            System.out.println("  SISTEMA DE GESTION DE INVENTARIO - MINA SAN JUAN");
            System.out.println("================================================");
            System.out.println("1. Consultar Stock (Listar todo el Inventario)");
            System.out.println("2. Registrar Entrada de Material");
            System.out.println("3. Registrar Salida de Material (Descontar)");
            System.out.println("4. Buscar Producto por Codigo");
            System.out.println("5. Salir del Sistema");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); 

                switch (opcion) {
                    case 1:
                        System.out.println("\n--- INVENTARIO ACTUAL ---");
                        for (Producto p : inventario.obtenerProductos()) {
                            System.out.print("[" + p.getCodigo() + "] " + p.getNombre() + " | Stock: " + p.getStock());
                            if (p.requiereReposicion()) {
                                System.out.println(" -> ⚠️ ALERTA: REQUERIR REPOSICION");
                            } else {
                                System.out.println(" -> ✅ OK");
                            }
                        }
                        break;

                    case 2:
                        System.out.print("Ingrese el codigo del producto: ");
                        String codEntrada = scanner.nextLine();
                        Producto prodEntrada = inventario.buscarPorCodigo(codEntrada);
                        
                        if (prodEntrada != null) {
                            System.out.print("Cantidad de unidades a ingresar: ");
                            int cantEntrada = scanner.nextInt();
                            prodEntrada.setStock(prodEntrada.getStock() + cantEntrada);
                            System.out.println("✅ Stock actualizado. Cantidad actual: " + prodEntrada.getStock());
                        } else {
                            System.out.println("❌ Codigo de producto no encontrado.");
                        }
                        break;

                    case 3:
                        System.out.print("Ingrese el codigo del producto a retirar: ");
                        String codSalida = scanner.nextLine();
                        System.out.print("Cantidad de unidades a retirar: ");
                        int cantSalida = scanner.nextInt();

                        try {
                            inventario.registrarSalida(codSalida, cantSalida);
                        } catch (StockInsuficienteException e) {
                            System.out.println(e.getMessage());
                        }
                        break;

                    case 4:
                        System.out.print("Ingrese el codigo a buscar: ");
                        String codBuscar = scanner.nextLine();
                        Producto prodBuscado = inventario.buscarPorCodigo(codBuscar);
                        
                        if (prodBuscado != null) {
                            System.out.println("\n📌 Producto Encontrado:");
                            System.out.println("Nombre: " + prodBuscado.getNombre());
                            System.out.println("Stock Actual: " + prodBuscado.getStock());
                            System.out.println("Stock Minimo Configurado: " + prodBuscado.getStockMinimo());
                        } else {
                            System.out.println("❌ No se encontro ningun insumo con el codigo provisto.");
                        }
                        break;

                    case 5:
                        System.out.println("Saliendo del sistema de control operacional. ¡Hasta luego!");
                        break;

                    default:
                        System.out.println("❌ Opcion invalida. Intente de nuevo.");
                }

            } catch (InputMismatchException e) {
                System.out.println("❌ Error critico: Debe ingresar un numero entero valido en el menu.");
                scanner.nextLine(); 
                opcion = 0; 
            }

        } while (opcion != 5);

        scanner.close();
    }
}
