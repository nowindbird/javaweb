package com.blog.service;

import com.blog.entity.SysConfig;

import java.util.List;

public interface SysConfigService {

    String getConfigValue(String key);

    boolean updateConfigValue(String key, String value);

    List<SysConfig> getAllConfigs();
}
