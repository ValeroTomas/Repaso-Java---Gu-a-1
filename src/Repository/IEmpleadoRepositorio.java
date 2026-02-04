package Repository;

import Model.Empleado;

import java.util.List;

public interface IEmpleadoRepositorio {
    void guardar(Empleado empleado);
    List<Empleado> listarTodos();
    Empleado buscarPorId(long id);
    void eliminar(long id);
}
