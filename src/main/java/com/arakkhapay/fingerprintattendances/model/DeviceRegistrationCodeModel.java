package com.arakkhapay.fingerprintattendances.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "device_register_code")
public class DeviceRegistrationCodeModel {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	// ဘယ် employee အတွက် ထုတ်ပေးထားတာလဲ
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "employee_id", nullable = false)
	private EmployeeModel employee;
	
	// Registration Code ရဲ့ Hash
	@Column(nullable = false, unique = true, length=255)
	private String codeHash;
	
	// Code သက်တမ်း ကုန်းဆုံးချိန်
	@Column(nullable=false)
	private LocalDateTime expiresAt;
	
	// အသုံးပြုပြီးလား(တစ်ကြိမ်သုံးပြီးပြီလား)
	@Column(nullable = false)
	private boolean used = false;
	
	// Code ထုတ်ပေးချိန်
	@Column(nullable = false)
	private LocalDateTime createdAt;
	
	// Code အသုံးပြုပြီးချိန်
	private LocalDateTime usedAt;
	
	@PrePersist
	public void onCreate() {
		createdAt = LocalDateTime.now();
	}
}
