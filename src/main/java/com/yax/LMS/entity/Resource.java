package com.yax.LMS.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
//@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
//@DiscriminatorColumn(name = "resource_type") use this when strategy = InheritanceType.SINGLE_TABLE

@Inheritance(strategy = InheritanceType.JOINED)
public class Resource{

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	private String name;
	private Integer size;
	private String url;
	@OneToOne
	@JoinColumn(name = "lecture_id")
	private Lecture lecture;
}
