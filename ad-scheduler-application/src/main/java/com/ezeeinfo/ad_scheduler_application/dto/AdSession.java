package com.ezeeinfo.ad_scheduler_application.dto;

import java.util.ArrayList;
import java.util.List;

import com.ezeeinfo.ad_scheduler_application.model.Ad;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdSession {
    private Integer triggerMinute;
	private Integer sessionDurationSeconds;
	private List<Ad> ads= new ArrayList<>(); ;
}
