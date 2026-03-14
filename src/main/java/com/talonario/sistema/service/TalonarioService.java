package com.talonario.sistema.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.talonario.sistema.model.Talonario;

@Service
public class TalonarioService {

    private List<Talonario> lista = new ArrayList<>();

    public List<Talonario> listar() {
        return lista;
    }

    public Talonario guardar(Talonario talonario) {
        lista.add(talonario);
        return talonario;
    }
}