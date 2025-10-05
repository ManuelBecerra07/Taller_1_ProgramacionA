package com.example.bank_app.repository;

import com.example.bank_app.model.CuentaBancaria;
import com.example.bank_app.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CuentaBancariaRepository extends JpaRepository<CuentaBancaria, Long> {
    List<CuentaBancaria> findByPropietario(Usuario propietario);
}
