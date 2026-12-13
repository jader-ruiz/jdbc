package org.jeruiz.jdbc.proyectos.umantenedor.repo;

import java.util.List;

public interface Repo<T> {
    List<T> listar();
    T porId(int id);
    void guardar(T t);
    void eliminar(int id);
}
