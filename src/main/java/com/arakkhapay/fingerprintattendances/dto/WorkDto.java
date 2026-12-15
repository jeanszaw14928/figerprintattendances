package com.arakkhapay.fingerprintattendances.dto;

import com.arakkhapay.fingerprintattendances.fingerprintenum.WorkEnum;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WorkDto {
	private Long id;
	private String rankname;
	private String work;
	private WorkEnum workenum = WorkEnum.ACTIVE;
}
