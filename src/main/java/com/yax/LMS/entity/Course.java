package com.yax.LMS.entity;

import java.util.List;

import lombok.EqualsAndHashCode;
import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class Course extends BaseEntity{

	private String courseName;

	private String description;

	@ManyToAny
	@JoinTable(name = "authors_courses",
			joinColumns = { @JoinColumn(name = "course_id") },
			inverseJoinColumns = {
			@JoinColumn(name = "author_id") })
	private List<Author> authors;
	
	@OneToMany(mappedBy = "course")
	private List<Section> sections; 
}
