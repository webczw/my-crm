package com.webczw.my.crm.controller;

import com.webczw.my.crm.exception.CrmException;
import com.webczw.my.crm.service.IProjectService;
import com.webczw.my.crm.vo.ProjectQueryVO;
import com.webczw.my.crm.vo.ProjectVO;
import com.webczw.my.crm.vo.ResultVO;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/project")
public class ProjectController {

    @Resource
    private IProjectService projectService;

    @PostMapping("/queryList")
    public ResultVO<List<ProjectVO>> queryProjectList(@RequestBody ProjectQueryVO queryVO) throws CrmException {
        return projectService.queryProjectList(queryVO);
    }
}
