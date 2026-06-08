package com.ezeeinfo.ad_scheduler_application.model;

import java.util.ArrayList;
import java.util.List;

import com.ezeeinfo.ad_scheduler_application.dto.AdSession;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Show {
//    @Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long id;
	private String name;
	private Integer durationMinutes;
	private List<AdSession> adSessions=new ArrayList<AdSession>();
}
