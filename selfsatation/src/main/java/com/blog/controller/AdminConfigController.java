package com.blog.controller;

import com.blog.common.Result;
import com.blog.entity.SysConfig;
import com.blog.service.SysConfigService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/config")
public class AdminConfigController {

    private final SysConfigService sysConfigService;

    public AdminConfigController(SysConfigService sysConfigService) {
        this.sysConfigService = sysConfigService;
    }

    @GetMapping
    public String list(Model model) {
        List<SysConfig> configs = sysConfigService.getAllConfigs();
        model.addAttribute("configs", configs);
        return "admin/config-list";
    }

    @PostMapping("/update")
    @ResponseBody
    public Result<Void> updateConfig(@RequestParam String key, @RequestParam String value) {
        boolean success = sysConfigService.updateConfigValue(key, value);
        if (success) {
            return Result.success("配置更新成功");
        }
        return Result.error("配置更新失败");
    }
}
