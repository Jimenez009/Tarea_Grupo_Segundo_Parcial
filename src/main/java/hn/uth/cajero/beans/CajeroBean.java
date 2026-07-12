package hn.uth.cajero.beans;

import hn.uth.cajero.modelos.Cliente;
import hn.uth.cajero.modelos.Transaccion;
import hn.uth.cajero.servicios.GestionDatos;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named(value = "cajeroBean")
@SessionScoped
public class CajeroBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<Cliente> clientes;
    private List<Transaccion> historial;
    private Cliente clienteAutenticado;


    private String numeroCuenta;
    private String pin;
    private double monto;

    @PostConstruct
    public void inicializar() {
        this.clientes = GestionDatos.obtenerClientes();
        this.historial = GestionDatos.obtenerTransacciones();
        this.clienteAutenticado = null;
    }


    public void procesarRetiro() {
        Cliente cliente = autenticar();
        if (cliente == null) {
            return;
        }

        if (monto <= 0) {
            agregarMensaje(FacesMessage.SEVERITY_ERROR, "Error", "El monto debe ser mayor a 0");
            return;
        }

        if (cliente.getSaldo() < monto) {
            agregarMensaje(FacesMessage.SEVERITY_ERROR, "Error", "Saldo insuficiente para realizar el retiro");
            return;
        }

        cliente.setSaldo(cliente.getSaldo() - monto);
        registrarTransaccion(cliente, "RETIRO");
        agregarMensaje(FacesMessage.SEVERITY_INFO, "Éxito",
                String.format("Retiro de L. %.2f realizado. Nuevo saldo: L. %.2f", monto, cliente.getSaldo()));
        limpiarFormulario();
    }


    public void procesarDeposito() {
        Cliente cliente = autenticar();
        if (cliente == null) {
            return;
        }

        if (monto <= 0) {
            agregarMensaje(FacesMessage.SEVERITY_ERROR, "Error", "El monto debe ser mayor a 0");
            return;
        }

        cliente.setSaldo(cliente.getSaldo() + monto);
        registrarTransaccion(cliente, "DEPOSITO");
        agregarMensaje(FacesMessage.SEVERITY_INFO, "Éxito",
                String.format("Depósito de L. %.2f realizado. Nuevo saldo: L. %.2f", monto, cliente.getSaldo()));
        limpiarFormulario();
    }


    public void consultarSaldo() {

        clienteAutenticado = null;

        Cliente cliente = autenticar();
        if (cliente == null) {
            return;
        }


        clienteAutenticado = cliente;
        agregarMensaje(FacesMessage.SEVERITY_INFO, "Consulta de Saldo",
                String.format("Su saldo actual es: L. %.2f", cliente.getSaldo()));


        limpiarFormulario();
    }


    private Cliente autenticar() {
        if (numeroCuenta == null || numeroCuenta.trim().isEmpty()) {
            agregarMensaje(FacesMessage.SEVERITY_ERROR, "Error", "Ingrese el número de cuenta");
            return null;
        }

        if (pin == null || pin.trim().isEmpty()) {
            agregarMensaje(FacesMessage.SEVERITY_ERROR, "Error", "Ingrese el PIN");
            return null;
        }

        Cliente cliente = GestionDatos.buscarCliente(numeroCuenta, clientes);

        if (cliente == null) {
            agregarMensaje(FacesMessage.SEVERITY_ERROR, "Error", "La cuenta no existe");
            return null;
        }

        if (!cliente.getPin().equals(pin)) {
            agregarMensaje(FacesMessage.SEVERITY_ERROR, "Error", "PIN incorrecto");
            return null;
        }

        return cliente;
    }


    private void registrarTransaccion(Cliente cliente, String tipo) {
        Transaccion transaccion = new Transaccion(cliente.getNumeroCuenta(), tipo, monto);
        historial.add(transaccion);
        GestionDatos.guardarClientes(clientes);
        GestionDatos.guardarTransaccion(transaccion);
    }


    public String finalizarOperacion() {
        limpiarFormulario();
        this.clienteAutenticado = null;
        return "index?faces-redirect=true";
    }


    private void agregarMensaje(FacesMessage.Severity severidad, String titulo, String detalle) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(severidad, titulo, detalle));
    }


    public void limpiarFormulario() {
        this.numeroCuenta = null;
        this.pin = null;
        this.monto = 0;
    }

    // Getters y Setters
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public List<Transaccion> getHistorial() {
        return historial;
    }

    public Cliente getClienteAutenticado() {
        return clienteAutenticado;
    }
}