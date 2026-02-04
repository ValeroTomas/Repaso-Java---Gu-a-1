package Repository;

import Exc.EmpleadoException;
import Model.Empleado;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;


import java.io.File;
import java.io.IOException;
import java.util.*;

import java.util.List;


public class EmpleadoRepositorioImpl implements IEmpleadoRepositorio {

    private final File archivoJson = new File("empleados.json");
    private final ObjectMapper objectMapper = new ObjectMapper();

    public EmpleadoRepositorioImpl() {
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    @Override
    public void guardar(Empleado empleado) {
        List<Empleado> empleados = leerArchivo();

        if (empleados.stream().anyMatch(e -> Objects.equals(e.getNombre(), empleado.getNombre()))) {
            throw new EmpleadoException("Ya existe un empleado con ese nombre");
        } else if (empleados.stream().anyMatch(e -> Objects.equals(e.getId(), empleado.getId()))) {
            throw new EmpleadoException("Ya existe un empleado con ese id");
        }
        empleados.add(empleado);
        guardarArchivo(empleados);
    }

    @Override
    public List<Empleado> listarTodos() {
        List<Empleado> listaEmpleados = leerArchivo();
        if (listaEmpleados.isEmpty()) {
            throw new EmpleadoException("No hay empleados registrados");
        }
        return listaEmpleados;
    }

    @Override
    public Empleado buscarPorId(long id) {
        List<Empleado> listaEmpleados = leerArchivo();
        for (Empleado empleado : listaEmpleados) {
            if (empleado.getId() == id) return empleado;
        }
        System.out.println("No existe un empleado con ese id");
        return null;
    }

    @Override
    public void eliminar(long id) {
        List<Empleado> listaEmpleados = leerArchivo();
        if (listaEmpleados.stream().anyMatch(e -> Objects.equals(e.getId(), id))) {
            listaEmpleados.removeIf(e -> Objects.equals(e.getId(), id));
            guardarArchivo(listaEmpleados);
        }

    }

    private void guardarArchivo(List<Empleado> empleados) {
        try {
            objectMapper.writeValue(this.archivoJson, empleados);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private List<Empleado> leerArchivo() {
        List<Empleado> listaEmpleados = new ArrayList<>();

        if (!archivoJson.exists()) return listaEmpleados;

        try {
            listaEmpleados = objectMapper.readValue(archivoJson, new TypeReference<List<Empleado>>() {
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
        return listaEmpleados;
    }


}
