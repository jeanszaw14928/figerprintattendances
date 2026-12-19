package com.arakkhapay.fingerprintattendances.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="employeedevices")
@Setter
@Getter
public class EmployeeDeviceModel {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	//Employee တစ်ယောက်မှာ Device တစ်လုံးပဲ ရှိမယ်
	@OneToOne(fetch = FetchType.LAZY,optional = false)
	@JoinColumn(
			name = "employee_id",
			nullable = false,
			unique = true
			)
	private EmployeeModel employee;
	
	// Browser ကနေ ရရှိလာမယ့် UUID
	@Column(nullable = false, unique = true, length = 100)
	private String deviceId;
	
	// Device က Request ပို့လာတဲ့ Ip
	private String ipAddress;
	
	// Register လုပ်တဲ့ အချိန်
	private LocalDateTime registeredAt;
	
	// နောက်ဆုံး အသုံးပြုတဲ့အချိန်
	private LocalDateTime lastSeenAt;
	
	// Device ခွင့်ပြုထားခြင်း ရှိ/မရှိ
	private boolean active = true;
	
	// Secure Token ရဲ့ hash ကိုသာ သိမ်းမယ်
	@Column(nullable = false, unique= true, length=255)
	private String deviceTokenHash;
	
	@PrePersist
	public void onCreate() {
		registeredAt = LocalDateTime.now();
	}
}
