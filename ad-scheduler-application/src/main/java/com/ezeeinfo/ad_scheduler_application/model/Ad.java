package com.ezeeinfo.ad_scheduler_application.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Ad {
//    @Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long id;
	private String name;
	private Integer durationSeconds;
	
}
