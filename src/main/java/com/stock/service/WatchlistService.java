package com.stock.service;

import com.stock.modal.Coin;
import com.stock.modal.User;
import com.stock.modal.Watchlist;

public interface WatchlistService {
        Watchlist findUserWatchlist(Long userId) throws Exception;
        Watchlist createWatchlist(User user);
        Watchlist findById(Long id) throws Exception;
        Coin addItemToWatchlist(Coin coin,User user) throws Exception;
}
