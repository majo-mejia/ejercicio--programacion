package co.edu.uniquindio.poo.model;

import java.util.ArrayList;
import java.util.Comparator;

public class Empresa {
    private ArrayList<Empleado> empleados = new ArrayList<>();

    public void agregarEmpleado(Empleado e) { empleados.add(e); }

    public void mostrarTodos() {
        empleados.forEach(Empleado::mostrarInformacion);
    }

    public Empleado buscarPorDocumento(String doc) {
        return empleados.stream()
                .filter(e -> e.documento.equals(doc))
                .findFirst().orElse(null);
    }

    public Empleado empleadoMayorSalario() {
        return empleados.stream()
                .max(Comparator.comparingDouble(Empleado::calcularSalarioNeto))
                .orElse(null);
    }

    public float calcularNominaTotal() {
        return (float) empleados.stream()
                .mapToDouble(Empleado::calcularSalarioNeto).sum();
    }

    public void mostrarResumenesPago() {
        empleados.stream()
                .map(Empleado::generarResumenPago)
                .forEach(System.out::println);
    }
}