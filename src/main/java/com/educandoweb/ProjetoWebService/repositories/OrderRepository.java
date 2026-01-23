package com.educandoweb.ProjetoWebService.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.educandoweb.ProjetoWebService.entities.Order;


public interface OrderRepository extends JpaRepository<Order, Long>{

}
