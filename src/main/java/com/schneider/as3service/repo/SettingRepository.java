package com.schneider.as3service.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.schneider.as3service.model.Setting;

public interface SettingRepository extends JpaRepository<Setting, Long>{

	Setting findByDescription(String description);
}
