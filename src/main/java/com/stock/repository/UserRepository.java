package com.stock.repository;


import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.stock.modal.User;

public interface UserRepository extends JpaRepository<User,Long>{
	User findByEmail(String email);

	
}
