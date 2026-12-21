package com.arakkhapay.fingerprintattendances.dto;

import com.arakkhapay.fingerprintattendances.fingerprintenum.DeviceEnum;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeDeviceDto {

	private Long employeeId;
	private String ipAddress;
	private String deviceModel;
	private DeviceEnum active = DeviceEnum.ACTIVE;
}
