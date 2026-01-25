package com.educandoweb.ProjetoWebService.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.educandoweb.ProjetoWebService.entities.OrderItem;
import com.educandoweb.ProjetoWebService.entities.pk.OrderItemPK;


public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemPK>{

}