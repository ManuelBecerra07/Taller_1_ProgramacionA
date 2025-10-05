package com.example.bank_app.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bank_app.model.*;


public interface AccountRepository extends JpaRepository<Account, Long> {
    // Corregido: el atributo en Account es 'user', no 'owner'
    List<Account> findByUser(Usuario user);
}
