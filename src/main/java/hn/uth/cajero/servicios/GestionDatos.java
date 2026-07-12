package hn.uth.cajero.servicios;

import hn.uth.cajero.modelos.Cliente;
import hn.uth.cajero.modelos.Transaccion;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestionDatos {


    private static final String RUTA_BASE = "C:\\Cajero\\Cajero\\datos\\";

    private static final String ARCHIVO_CLIENTES = RUTA_BASE + "clientes.csv";
    private static final String ARCHIVO_TRANSACCIONES = RUTA_BASE + "transacciones.csv";

    static {

        File carpeta = new File(RUTA_BASE);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
    }

    public static List<Cliente> obtenerClientes() {
        List<Cliente> clientes = new ArrayList<>();
        File archivo = new File(ARCHIVO_CLIENTES);

        if (!archivo.exists()) {

            return crearClientesDefecto();
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] datos = linea.split(",");
                if (datos.length >= 3) {
                    try {
                        Cliente cliente = new Cliente(datos[0], datos[1], Double.parseDouble(datos[2]));
                        clientes.add(cliente);
                    } catch (NumberFormatException e) {
                        System.err.println("Error al parsear saldo: " + e.getMessage());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer archivo de clientes: " + e.getMessage());
        }

        return clientes;
    }

    private static List<Cliente> crearClientesDefecto() {
        List<Cliente> clientes = new ArrayList<>();

        clientes.add(new Cliente("11112222", "1234", 5000.00));
        clientes.add(new Cliente("33334444", "4321", 1500.00));
        clientes.add(new Cliente("55556666", "1111", 8000.00));
        clientes.add(new Cliente("77778888", "2222", 300.00));
        clientes.add(new Cliente("99990000", "5678", 12500.00));

        guardarClientes(clientes);
        return clientes;
    }


    public static void guardarClientes(List<Cliente> clientes) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO_CLIENTES))) {
            for (Cliente cliente : clientes) {
                // Asegúrate de que el método toString() en tu clase Cliente retorne: cuenta,pin,saldo
                bw.write(cliente.getNumeroCuenta() + "," + cliente.getPin() + "," + cliente.getSaldo());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al guardar archivo de clientes: " + e.getMessage());
        }
    }


    public static List<Transaccion> obtenerTransacciones() {
        List<Transaccion> transacciones = new ArrayList<>();
        File archivo = new File(ARCHIVO_TRANSACCIONES);

        if (!archivo.exists()) {
            return transacciones;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] datos = linea.split(",");
                if (datos.length >= 3) {
                    try {
                        Transaccion t = new Transaccion(datos[0], datos[1], Double.parseDouble(datos[2]));
                        transacciones.add(t);
                    } catch (NumberFormatException e) {
                        System.err.println("Error al parsear transacción: " + e.getMessage());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer archivo de transacciones: " + e.getMessage());
        }

        return transacciones;
    }

    public static void guardarTransaccion(Transaccion transaccion) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO_TRANSACCIONES, true))) {

            bw.write(transaccion.toString());
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Error al guardar transacción: " + e.getMessage());
        }
    }


    public static Cliente buscarCliente(String numeroCuenta, List<Cliente> clientes) {
        for (Cliente cliente : clientes) {
            if (cliente.getNumeroCuenta().equals(numeroCuenta)) {
                return cliente;
            }
        }
        return null;
    }
}