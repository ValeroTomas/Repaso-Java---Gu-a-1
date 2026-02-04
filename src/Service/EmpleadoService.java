package Service;

import Model.Empleado;
import Repository.IEmpleadoRepositorio;

public class EmpleadoService {

    private final IEmpleadoRepositorio empleadoRepositorio;

    public EmpleadoService(IEmpleadoRepositorio empleadoRepositorio) {
        this.empleadoRepositorio = empleadoRepositorio;
    }

    public void guardarEmpleado(Empleado empleado) {
        if (empleado == null) {
            throw new IllegalArgumentException("El empleado no puede ser nulo");
        } else if (empleado.getSalario() < 0) {
            throw new IllegalArgumentException("El salario no puede ser negativo");
        }
        empleadoRepositorio.guardar(empleado);
    }

    public void listarEmpleados() {
        empleadoRepositorio.listarTodos();
    }
}
