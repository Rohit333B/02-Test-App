package com.rb.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "REST_TOURIST")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tourist implements Serializable {

	@Id
	@SequenceGenerator(name = "gen1", sequenceName = "TID_SEQ", initialValue = 1000, allocationSize = 1)
	@GeneratedValue(generator = "gen1", strategy = GenerationType.AUTO)
	private Integer tid;
	@Column(length = 20)
	@Nonnull
	private String tname;
	@Column(length = 20)
	@Nonnull
	private String taddrs;
	@Column(length = 20)
	@Nonnull
	private String packageType;
	@Nonnull
	private Double budget;
	@Nonnull
	private LocalDateTime startDate;
	@Nonnull
	private LocalDateTime endDate;
}
