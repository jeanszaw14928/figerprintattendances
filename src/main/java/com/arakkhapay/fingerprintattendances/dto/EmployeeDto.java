package com.arakkhapay.fingerprintattendances.dto;

import com.arakkhapay.fingerprintattendances.fingerprintenum.EmployeeStatus;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class EmployeeDto {

	private Long id;
	private String pin;
	private String name;
	private Long workId;
	private EmployeeStatus status = EmployeeStatus.ACTIVE;
}
