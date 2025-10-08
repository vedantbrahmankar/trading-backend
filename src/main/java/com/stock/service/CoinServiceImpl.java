////package com.stock.service;
////
////import java.net.http.HttpHeaders;
////import java.util.List;
////
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.http.HttpEntity;
////import org.springframework.http.HttpMethod;
////import org.springframework.http.ResponseEntity;
////import org.springframework.stereotype.Service;
////import org.springframework.web.client.RestTemplate;
////
////import com.fasterxml.jackson.core.type.TypeReference;
////import com.fasterxml.jackson.databind.ObjectMapper;
////import com.stock.modal.Coin;
////import com.stock.repository.CoinRepository;
////
////@Service
////public class CoinServiceImpl implements CoinService {
////	@Autowired
////    private CoinRepository coinRepository;
////	@Autowired
////	private ObjectMapper objectMapper;
////	@Override
////	public List<Coin> getCoinList(int page) {
////		// TODO Auto-generated method stub
////		String url="https://api.coingecko.com/api/v3/coins/markets?vs_currency=usd&per_page=10&page="+page;
////		RestTemplate restTemplate=new RestTemplate();
////		try {
////			HttpHeaders headers= new HttpHeaders();
////			HttpEntity<String> entity= new HttpEntity<String>("parameters",headers);
////			ResponseEntity<String> response= restTemplate.exchange(url, HttpMethod.GET,entity,String.class);
////			List<Coin> coinList=objectMapper.readValue(response.getBody(),
////					new TypeReference<List<Coin>>(){});
////		}
////		catch(HttpClientErrorException | HttpServerErrorExcepton e) {
////			throw new Exception(e.getMessage());
////		}
////		
////		return List.of();
////	}
////
////	@Override
////	public String getMarketChart(String coinId, int days) {
////		// TODO Auto-generated method stub
////		return "";
////	}
////
////	@Override
////	public String getCoinDetails(String coinId) {
////		// TODO Auto-generated method stub
////		return "";
////	}
////
////	@Override
////	public Coin findById(String coinId) {
////		// TODO Auto-generated method stub
////		return null;
////	}
////
////	@Override
////	public String searchCoins(String keyword) {
////		// TODO Auto-generated method stub
////		return null;
////	}
////
////	@Override
////	public String getTop50CoinsByMarketCapRank() {
////		// TODO Auto-generated method stub
////		return null;
////	}
////
////	@Override
////	public String GetTradingCoins() {
////		// TODO Auto-generated method stub
////		return null;
////	}
////
////}
////
package com.stock.service;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;  // Corrected import
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;  // Corrected spelling
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.stock.modal.Coin;
import com.stock.repository.CoinRepository;

@Service
public class CoinServiceImpl implements CoinService {
    @Autowired
    private CoinRepository coinRepository;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @Override
    public List<Coin> getCoinList(int page)  {
        String url = "https://api.coingecko.com/api/v3/coins/markets?vs_currency=usd&per_page=10&page=" + page;
        RestTemplate restTemplate = new RestTemplate();
        
        try {
            HttpHeaders headers = new HttpHeaders();  // Corrected import
            HttpEntity<String> entity = new HttpEntity<>("parameters", headers);
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
            List<Coin> coinList = objectMapper.readValue(response.getBody(),
                    new TypeReference<List<Coin>>() {});
            return coinList;
        } 
        catch (HttpClientErrorException | HttpServerErrorException | JsonProcessingException e) {  // Corrected exception spelling
            throw new RuntimeException(e.getMessage());  // Fixed exception handling
        }
        
        
    }

    @Override
    public String getMarketChart(String coinId, int days) {
    	String url = "https://api.coingecko.com/api/v3/coins/"+coinId+"/market_chart?vs_currency=usd&days=" + days;
        RestTemplate restTemplate = new RestTemplate();
        
        try {
            HttpHeaders headers = new HttpHeaders();  // Corrected import
            HttpEntity<String> entity = new HttpEntity<>("parameters", headers);
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
           return response.getBody();        } 
        catch (HttpClientErrorException | HttpServerErrorException e) {  // Corrected exception spelling
            throw new RuntimeException(e.getMessage());  // Fixed exception handling
        }
    }

    @Override
    public String getCoinDetails(String coinId) {
    	String url = "https://api.coingecko.com/api/v3/coins/"+coinId;
        RestTemplate restTemplate = new RestTemplate();
        
        try {
            HttpHeaders headers = new HttpHeaders();  // Corrected import
            HttpEntity<String> entity = new HttpEntity<>("parameters", headers);
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
            JsonNode jsonNode=objectMapper.readTree(response.getBody());
            Coin coin=new Coin();
            coin.setId(jsonNode.get("id").asText());
            coin.setName(jsonNode.get("name").asText());
            coin.setSymbol(jsonNode.get("symbol").asText());
            coin.setImage(jsonNode.get("image").get("large").asText());
            JsonNode marketData=jsonNode.get("market_data");
            coin.setCurrentPrice(marketData.get("current_price").get("usd").asDouble());
            coin.setMarketCap(marketData.get("market_cap").get("usd").asLong());
            coin.setMarketCapRank(marketData.get("market_cap_rank").asInt());
            coin.setTotalVolume(marketData.get("total_volume").get("usd").asLong());
            coin.setHigh24h(marketData.get("high24h").get("usd").asDouble());
            coin.setLow24h(marketData.get("Low24h").get("usd").asDouble());
            coin.setPriceChange24h(marketData.get("price_change2_4h").get("usd").asDouble());
            coin.setPriceChangePercentage24h(marketData.get("price_change2_24h").get("usd").asDouble());
            coin.setMarketCapChange24h(marketData.get("market_cap_change_24h").asLong());
            coin.setMarketCapChangePercentage24h(marketData.get("market_cap_change_percentage_24h").asLong());
            coin.setTotalSupply(marketData.get("total_supply").get("usd").asLong());
            coinRepository.save(coin);
            return response.getBody();        
            } 
        catch (HttpClientErrorException | HttpServerErrorException | JsonProcessingException e) {  // Corrected exception spelling
            throw new RuntimeException(e.getMessage());  // Fixed exception handling
        }
    }
    

    @Override
    public Coin findById(String coinId) throws Exception {
    	Optional<Coin> optionalCoin=coinRepository.findById(coinId);
    	if(optionalCoin.isEmpty()) throw new Exception("coin not found");
        return optionalCoin.get();
    }

    @Override
    public String searchCoins(String keyword) {
    	String url = "https://api.coingecko.com/api/v3/search?query="+keyword;
        RestTemplate restTemplate = new RestTemplate();
        
        try {
            HttpHeaders headers = new HttpHeaders();  // Corrected import
            HttpEntity<String> entity = new HttpEntity<>("parameters", headers);
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
           return response.getBody();        } 
        catch (HttpClientErrorException | HttpServerErrorException e) {  // Corrected exception spelling
            throw new RuntimeException(e.getMessage());  // Fixed exception handling
        }
    }

    @Override
    public String getTop50CoinsByMarketCapRank() {
    	String url = "https://api.coingecko.com/api/v3/coins/markets/vs_currency=usd&per_page=50&page=1";
        RestTemplate restTemplate = new RestTemplate();
        
        try {
            HttpHeaders headers = new HttpHeaders();  // Corrected import
            HttpEntity<String> entity = new HttpEntity<>("parameters", headers);
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
           return response.getBody();        } 
        catch (HttpClientErrorException | HttpServerErrorException e) {  // Corrected exception spelling
            throw new RuntimeException(e.getMessage());  // Fixed exception handling
        }
    }

    @Override
    public String getTradingCoins() {
    	String url = "https://api.coingecko.com/api/v3/search/trading";
        RestTemplate restTemplate = new RestTemplate();
        
        try {
            HttpHeaders headers = new HttpHeaders();  // Corrected import
            HttpEntity<String> entity = new HttpEntity<>("parameters", headers);
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
           return response.getBody();        } 
        catch (HttpClientErrorException | HttpServerErrorException e) {  // Corrected exception spelling
            throw new RuntimeException(e.getMessage());  // Fixed exception handling
        }
    }

	@Override
	public String searchCoin(String keyword) {
		// TODO Auto-generated method stub
		return null;
	}
}
