package com.talonario.sistema.service;

import java.util.List;
import com.talonario.sistema.model.Talonario;

public interface ITalonarioService {

    List<Talonario> listar();

    Talonario guardar(Talonario t);

    Talonario buscar(int id);

    String eliminar(int id);
}