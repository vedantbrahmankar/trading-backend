package com.stock.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stock.modal.Coin;

public interface CoinRepository extends JpaRepository<Coin,String> {

}
