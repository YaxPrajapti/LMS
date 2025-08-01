package com.yax.LMS.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class Lecture extends BaseEntity{

	private String name;

	@ManyToOne
	@JoinColumn(name = "section_id")
	private Section section;

	@OneToOne
	@JoinColumn(name = "resource_id")
	private Resource resource;
}
