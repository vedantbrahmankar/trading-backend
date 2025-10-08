package com.stock.service;

import java.util.List;

import com.stock.modal.Asset;
import com.stock.modal.Coin;
import com.stock.modal.User;

public interface AssetService {
	Asset createAsset(User user,Coin coin,double quantity);
	Asset getAssetById(Long assetId) throws Exception;
	List<Asset> getUserAssets(Long userId);
	Asset updateAsset(Long assetId,double quantity) throws Exception;
	Asset findAssetByUserIdAndCoinId(Long userId,String coinId);
	void deleteAsset(Long assetId);
	List<Asset> getUsersAssets(Long id);

}
