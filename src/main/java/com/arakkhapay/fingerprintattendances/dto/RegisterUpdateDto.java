package com.arakkhapay.fingerprintattendances.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
// for update device register dto
public class RegisterUpdateDto {

	private String deviceModel;
	private boolean active = true;
}
