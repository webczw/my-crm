package com.webczw.my.crm.service.impl;

import com.webczw.my.crm.exception.CrmException;
import com.webczw.my.crm.service.IProjectService;
import com.webczw.my.crm.util.ResultUtils;
import com.webczw.my.crm.vo.ProjectQueryVO;
import com.webczw.my.crm.vo.ProjectVO;
import com.webczw.my.crm.vo.ResultVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ProjectService implements IProjectService {
    private final Logger LOG = LoggerFactory.getLogger(ProjectService.class);

    @Override
    public ResultVO<List<ProjectVO>> queryProjectList(ProjectQueryVO queryVO) throws CrmException {
        List<ProjectVO> projectList = new ArrayList<>();
        try {
            for (int i = 1; i <= queryVO.getDataSize(); i++) {
                Long projectId = Long.parseLong((i * 1000) + "");
                ProjectVO projectVO = new ProjectVO();
                projectVO.setProjectId(projectId);
                projectVO.setProjectCode(UUID.randomUUID().toString());
                projectVO.setProjectName("项目" + i);
                projectVO.setPlanStartDate(new Date());
                Calendar date = Calendar.getInstance();
                date.add(Calendar.DAY_OF_MONTH, i);
                projectVO.setPlanEndDate(date.getTime());
                projectVO.setProjectAddress("项目地址" + i);
                projectList.add(projectVO);
            }
        } catch (Exception ex) {
            throw new CrmException("查询项目信息异常", ex);
        }
        return ResultUtils.success(projectList);
    }
}
