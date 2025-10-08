package com.stock.service;

import java.util.List;

import com.stock.modal.Coin;

public interface CoinService {
	List<Coin> getCoinList(int page);
	String getMarketChart(String coinId,int days);
	String getCoinDetails(String coinId);
    Coin findById(String coinId) throws Exception;
    String searchCoin(String keyword);
    String getTop50CoinsByMarketCapRank();
    String getTradingCoins();
	String searchCoins(String keyword);
}
