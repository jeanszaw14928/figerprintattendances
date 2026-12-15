package com.arakkhapay.fingerprintattendances.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class TeamCountDto {
	
	private String rankname;
	private String work;
	private Long totalRank;
	
	public TeamCountDto(String rankname,String work, Long totalRank) {
		this.rankname = rankname;
		this.work = work;
		this.totalRank = totalRank;
	}
}
