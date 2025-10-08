//package com.stock.service;
//
//import com.stock.domain.VerificationType;
//import com.stock.modal.User;
//import com.stock.modal.VerificationCode;
//
//public interface VerificationCodeService {
//	VerificationCode sendVerificationCode(User user, VerificationType verificationType);
//    VerificationCode getVerificationCodeById(Long id) throws Exception;
//    VerificationCode getVerificationCodeByUser(User user);
//
//    void deleteVerificationCodeById(VerificationCode verificationCode);
//}
package com.stock.service;

import com.stock.domain.VerificationType;
import com.stock.modal.User;
import com.stock.modal.VerificationCode;

public interface VerificationCodeService {
    VerificationCode sendVerificationCode(User user, VerificationType verificationType);
    
    VerificationCode getVerificationCodeById(Long id) throws Exception;

    // Fix: Change parameter from User to Long userId
    VerificationCode getVerificationCodeByUser(Long userId); 

    void deleteVerificationCodeById(VerificationCode verificationCode);
}
