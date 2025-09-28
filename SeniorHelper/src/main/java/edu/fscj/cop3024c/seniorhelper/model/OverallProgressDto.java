package edu.fscj.cop3024c.seniorhelper.model;

import java.util.List;

public class OverallProgressDto {
    private Integer userId;
    private List<ModuleProgressDto> modules;

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public List<ModuleProgressDto> getModules() { return modules; }
    public void setModules(List<ModuleProgressDto> modules) { this.modules = modules; }
}
