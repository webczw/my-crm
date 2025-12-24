package com.webczw.my.crm.service;

import com.webczw.my.crm.exception.CrmException;
import com.webczw.my.crm.vo.ProjectQueryVO;
import com.webczw.my.crm.vo.ProjectVO;
import com.webczw.my.crm.vo.ResultVO;

import java.util.List;

public interface IProjectService {
    ResultVO<List<ProjectVO>> queryProjectList(ProjectQueryVO queryVO) throws CrmException;
}
