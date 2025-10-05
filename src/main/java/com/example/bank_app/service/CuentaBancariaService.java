package com.example.bank_app.service;

import com.example.bank_app.model.CuentaBancaria;
import com.example.bank_app.model.Usuario;
import com.example.bank_app.repository.CuentaBancariaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CuentaBancariaService {

    private final CuentaBancariaRepository cuentaRepo;

    public CuentaBancariaService(CuentaBancariaRepository cuentaRepo) {
        this.cuentaRepo = cuentaRepo;
    }

    public List<CuentaBancaria> getCuentasByUsuario(Usuario usuario) {
       return cuentaRepo.findByPropietario(usuario);
    }

    public List<CuentaBancaria> getAllCuentas() {
        return cuentaRepo.findAll();
    }

    public CuentaBancaria getCuentaById(Long id) {
        return cuentaRepo.findById(id).orElse(null);
    }

    public void saveCuenta(CuentaBancaria cuenta) {
        cuentaRepo.save(cuenta);
    }
}

