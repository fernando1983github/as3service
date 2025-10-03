package com.schneider.as3service.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "SETTINGS")
@NamedQuery(name = "Setting.findAll", query = "SELECT s FROM Setting s")
public class Setting {

	@Id
	@SequenceGenerator(name = "SETTINGS_ID_GENERATOR", sequenceName = "SETTINGS_ID_SEQ", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SETTINGS_ID_GENERATOR")
	private Long id;

	@Column(name = "DESCRIPTION")
	private String description;

	@Column(name = "VALUE")
	private String value;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

}
