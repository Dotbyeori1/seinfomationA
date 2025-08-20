package com.seinfo.seinfomationA.component.admin.service;

import com.seinfo.seinfomationA.component.admin.model.ManageTeamModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;
import java.util.Map;

public interface ManageTeamService {

    ModelAndView loadTeamManagePage();
    ResponseEntity<?> reloadTeamList(Map<String, Object> param);
    ResponseEntity<?> deleteData(List<ManageTeamModel> list) throws Exception;
    ResponseEntity<?> insertSaveData(List<ManageTeamModel> list) throws Exception;
}
