package com.arakkhapay.fingerprintattendances.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeDeviceDto {

	private Long employeeId;
	private String ipAddress;
	private String deviceModel;
	private boolean active = true;
}
