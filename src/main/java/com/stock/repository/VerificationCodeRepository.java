//package com.stock.repository;
//
//import com.stock.modal.VerificationCode;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//
//public class VerificationCodeRepository extends JpaRepository<VerificationCode, Long> {
//	public VerificationCode findByUserId(Long userId);
//
//}
package com.stock.repository;

import com.stock.modal.VerificationCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // ✅ Marks this as a Spring Data Repository
public interface VerificationCodeRepository extends JpaRepository<VerificationCode, Long> {
    
    // ✅ Fix method declaration (Ensure the entity has a `userId` field)
    VerificationCode findByUserId(Long userId);
}

