package com.stock.service;

import java.util.List;

import com.stock.domain.OrderType;
import com.stock.modal.Coin;
import com.stock.modal.Order;
import com.stock.modal.OrderItem;
import com.stock.modal.User;

public interface OrderService {
	Order createOrder(User user,OrderItem orderItem,OrderType orderType);
     Order getOrderById(Long userId) throws Exception;
     List<Order> getAllOrdersofUser(Long userId,OrderType orderType,String assetSymbol );
     Order processOrder(Coin coin,double quantity,OrderType orderType,User user) throws Exception;
     
}
