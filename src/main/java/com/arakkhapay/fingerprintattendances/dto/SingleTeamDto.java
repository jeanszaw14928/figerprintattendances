package com.arakkhapay.fingerprintattendances.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SingleTeamDto {

	private String teamName;
	private Long totalRank;
	
	public SingleTeamDto(String teamName, Long totalRank) {
		this.teamName = teamName;
		this.totalRank = totalRank;
	}
	
}
