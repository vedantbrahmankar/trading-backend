package com.stock.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stock.modal.Watchlist;

public interface WatchlistRepository extends JpaRepository<Watchlist,Long> {
	Watchlist findByUserId(Long userId);
	

}
