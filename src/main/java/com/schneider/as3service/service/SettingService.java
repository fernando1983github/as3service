package com.schneider.as3service.service;

import org.springframework.stereotype.Service;

import com.schneider.as3service.model.Setting;
import com.schneider.as3service.repo.SettingRepository;

@Service("settingService")
public class SettingService {
	
	final private SettingRepository settingRepository;

	public SettingService(SettingRepository settingRepository) {
		this.settingRepository = settingRepository;
	}
	
	public Setting settingByDescription(String description) {
		return settingRepository.findByDescription(description);
	}

}
