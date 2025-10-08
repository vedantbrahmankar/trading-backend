//package com.stock.service;
//
//import java.util.Optional;
//
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.stock.modal.Coin;
//import com.stock.modal.User;
//import com.stock.modal.Watchlist;
//import com.stock.repository.WatchlistRepository;
//@Service
//public class WatchlistServiceImpl implements WatchlistService {
//	@Autowired
//	private WatchlistRepository watchlistRepository;
//
//	@Override
//	public Watchlist findUserWatchlist(Long userId) throws Exception {
//		Watchlist watchlist=watchlistRepository.findByUserId(userId);
//		// TODO Auto-generated method stub
//		if(watchlist==null) {
//			throw new Exception("Watchlist not found"); 
//		}
//		return watchlist;
//	}
//
//	@Override
//	public Watchlist createWatchlist(User user) {
//		// TODO Auto-generated method stub
//		Watchlist watchlist=new Watchlist();
//		watchlist.setUser(user);
//		return watchlistRepository.save(watchlist);
//	}
//
//	@Override
//	public Watchlist findById(Long id) throws Exception {
//		// TODO Auto-generated method stub
//		Optional<Watchlist> watchlistOptional=watchlistRepository.findById(id);
//		if(watchlistOptional.isEmpty()) {
//			throw new Exception("Watchlist not found");
//		}
//		
//		return watchlistOptional.get();
//	}
//
//	@Override
//	public Coin addItemToWatchlist(Coin coin, User user) throws Exception {
//		// TODO Auto-generated method stub
//		Watchlist watchlist=findUserWatchlist(user.getId());
//		if(watchlist.getCoins().contains(coin)) {
//			watchlist.getCoins().remove(coin);
//		}
//		else watchlist.getCoins().add(coin);
//		watchlistRepository.save(watchlist);
//		return coin;
//	}
//
//}
package com.stock.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.stock.modal.Coin;
import com.stock.modal.User;
import com.stock.modal.Watchlist;
import com.stock.repository.WatchlistRepository;

import java.util.Optional;

@Service
public class WatchlistServiceImpl implements WatchlistService {

    @Autowired
    private WatchlistRepository watchlistRepository;

    // Custom Exception for Watchlist Not Found
    public static class WatchlistNotFoundException extends RuntimeException {
        public WatchlistNotFoundException(String message) {
            super(message);
        }
    }

    @Override
    public Watchlist findUserWatchlist(Long userId) {
        Watchlist watchlist = watchlistRepository.findByUserId(userId);
        if (watchlist == null) {
            throw new WatchlistNotFoundException("Watchlist not found for userId: " + userId);
        }
        return watchlist;
    }

    @Override
    public Watchlist createWatchlist(User user) {
        Watchlist watchlist = new Watchlist();
        watchlist.setUser(user);
        return watchlistRepository.save(watchlist);
    }

    @Override
    public Watchlist findById(Long id) {
        Optional<Watchlist> watchlistOptional = watchlistRepository.findById(id);
        if (watchlistOptional.isEmpty()) {
            throw new WatchlistNotFoundException("Watchlist not found for id: " + id);
        }
        return watchlistOptional.get();
    }

    @Override
    public Coin addItemToWatchlist(Coin coin, User user) {
        // Find the user's watchlist
        Watchlist watchlist = findUserWatchlist(user.getId());
        
        // Check if the coin is already in the watchlist
        if (watchlist.getCoins().contains(coin)) {
            watchlist.getCoins().remove(coin);  // Remove the coin if it exists
        } else {
            watchlist.getCoins().add(coin);  // Add the coin if it doesn't exist
        }

        // Save the updated watchlist and return the coin
        watchlistRepository.save(watchlist);
        return coin; // or return updated watchlist if needed
    }

}
