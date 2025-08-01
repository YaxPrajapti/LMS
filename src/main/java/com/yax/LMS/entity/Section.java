package com.yax.LMS.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@NoArgsConstructor
public class Section extends BaseEntity{

	private String name;

	private Integer sectionOrder;
	
	@ManyToOne
	@JoinColumn(name = "course_id") 
	private Course course;

	@OneToMany(mappedBy = "section")
	private List<Lecture> lectures;
}
