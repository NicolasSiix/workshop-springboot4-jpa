package com.educandoweb.ProjetoWebService.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.educandoweb.ProjetoWebService.entities.User;


public interface UserRepository extends JpaRepository<User, Long>{

}
