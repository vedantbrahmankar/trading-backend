package com.stock.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stock.modal.Coin;
import com.stock.modal.User;
import com.stock.modal.Watchlist;
import com.stock.service.CoinService;
import com.stock.service.UserService;
import com.stock.service.WatchlistService;
@RestController
@RequestMapping("/api/watchlist")
public class WatchlistController {
	@Autowired
	private  WatchlistService watchlistService;
	@Autowired
	private  UserService userService;
	@Autowired
	private CoinService coinService;
    @GetMapping("/user")
    public ResponseEntity<Watchlist> getUserWatchList(
    		@RequestHeader("Authorization") String jwt)throws Exception{
    	User user=userService.findUserProfileByJwt(jwt);
    	Watchlist watchlist=watchlistService.findUserWatchlist(user.getId());
    	return ResponseEntity.ok(watchlist);
    }
//    @PostMapping("/create")
//    public ResponseEntity<Watchlist> createWatchlist(
//    		@RequestHeader("Authorization") String jwt)throws UserException{
//    	User user=userService.findUserProfileByJwt(jwt);
//    	Watchlist createWatchList=watchlistService.createWatchlist(user);
//    	return ResponseEntity.status(HttpStatus.CREATED).body(createdWatchList);
//    }
    @GetMapping("/{watchlistId}")
    public ResponseEntity<Watchlist> getWatchlistById(
    @PathVariable Long watchlistId)throws Exception{
    	Watchlist watchlist=watchlistService.findById(watchlistId);
    	return ResponseEntity.ok(watchlist);
    }
    @PatchMapping("/add/coin/{coinId}")
    public ResponseEntity<Coin> addItemToWatchlist(
    		@RequestHeader("Authorization") String jwt,
    		@PathVariable String coinId)throws Exception{
    	User user=userService.findUserProfileByJwt(jwt);
    	Coin coin=coinService.findById(coinId);
    	Coin addedCoin=watchlistService.addItemToWatchlist(coin, user);
    	return ResponseEntity.ok(addedCoin);
    }
}
