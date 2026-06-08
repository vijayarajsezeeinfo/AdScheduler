package com.ezeeinfo.ad_scheduler_application.dto;

import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShowResponse {

	private Object show;
	private Map<String, Double> adPercentage;
}
