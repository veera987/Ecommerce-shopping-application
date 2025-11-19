package com.shopping.service;

import com.shopping.dao.CartDao;
import com.shopping.dto.Cart;

public class CartService {
CartDao cartDAO=new CartDao();
public void addcartdetails(Cart cartDetails) {
	if(cartDAO.insertCartDetails(cartDetails)) {
		System.out.println("Product added to the cart");
	}
	else {
		System.out.println("Server 500");
	}
}
}
