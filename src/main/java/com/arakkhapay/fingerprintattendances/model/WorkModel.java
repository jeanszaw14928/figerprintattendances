package com.arakkhapay.fingerprintattendances.model;



import com.arakkhapay.fingerprintattendances.fingerprintenum.WorkEnum;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="works")
@Getter
@Setter
public class WorkModel {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String rankname;
	private String work;
	// work enum
	@Enumerated(EnumType.STRING)
	private WorkEnum workenum = WorkEnum.ACTIVE;
}
