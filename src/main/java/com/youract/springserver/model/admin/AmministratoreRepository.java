package com.youract.springserver.model.admin;

import jakarta.transaction.Transactional;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface AmministratoreRepository extends JpaRepository<Amministratore, Integer> {


    Optional<Amministratore> findByUsernameAdminAndPasswordAdmin(String usernameAdmin,String passwordAdmin);
    Amministratore findByEmailAdmin(String emailAdmin);
    Amministratore findByIdAdmin(int idAdmin);
    Optional<Amministratore> findByUsernameAdmin(String usernameAdmin);



}
