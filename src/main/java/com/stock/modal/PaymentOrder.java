//package com.stock.modal;
//
//import com.stock.domain.PaymentMethod;
//import com.stock.domain.PaymentOrderStatus;
//
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.ManyToOne;
//
//public class PaymentOrder {
//	@Id
//	@GeneratedValue(strategy=GenerationType.AUTO)
//	private Long id;
//	private Long amount;
//	private PaymentOrderStatus status;
//	private PaymentMethod paymentMethod;
//	@ManyToOne
//	private User user;
//	public Long getId() {
//		return id;
//	}
//	public void setId(Long id) {
//		this.id = id;
//	}
//	public Long getAmount() {
//		return amount;
//	}
//	public void setAmount(Long amount) {
//		this.amount = amount;
//	}
//	public PaymentOrderStatus getStatus() {
//		return status;
//	}
//	public void setStatus(PaymentOrderStatus status) {
//		this.status = status;
//	}
//	public PaymentMethod getPaymentMethod() {
//		return paymentMethod;
//	}
//	public void setPaymentMethod(PaymentMethod paymentMethod) {
//		this.paymentMethod = paymentMethod;
//	}
//	public User getUser() {
//		return user;
//	}
//	public void setUser(User user) {
//		this.user = user;
//	}
//
//}
package com.stock.modal;

import com.stock.domain.PaymentMethod;
import com.stock.domain.PaymentOrderStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;

@Entity
public class PaymentOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Long amount;

    @Enumerated(EnumType.STRING)
    private PaymentOrderStatus status;

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    @ManyToOne
    private User user;

    // Getters & Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAmount() {
        return amount;
    }

    public void setAmount(Long amount) {
        this.amount = amount;
    }

    public PaymentOrderStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentOrderStatus status) {
        this.status = status;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
