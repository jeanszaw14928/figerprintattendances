package com.arakkhapay.fingerprintattendances.model;

import java.time.LocalDateTime;

import com.arakkhapay.fingerprintattendances.fingerprintenum.EmployeeStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="employees")
@Getter
@Setter
public class EmployeeModel {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(unique = true, nullable = false)
	private String pin;
	
	@Column(nullable = false)
	private String name;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "work_id")
	private WorkModel work;
	
	@Enumerated(EnumType.STRING)
	private EmployeeStatus status = EmployeeStatus.ACTIVE;
	
	@Column(nullable = false)
	private String password;
	
	@Column(nullable = false, length = 30)
	private String role = "EMPLOYEE";
	
	private LocalDateTime createdAt;
	
	// secure token ရဲ့ hashကိုသာ သိမ်းမယ်
	// @Column(nullable = false, unique=true, length =255)
	// private String deviceTokenHash;
	
	@PrePersist
	public void onCreate() {
		createdAt = LocalDateTime.now();
	}
}
