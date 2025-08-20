package com.seinfo.seinfomationA.component.admin.service.impl;

import com.seinfo.seinfomationA.component.admin.mapper.ManageTeamMapper;
import com.seinfo.seinfomationA.component.admin.model.ManageTeamModel;
import com.seinfo.seinfomationA.component.admin.service.ManageTeamService;
import com.seinfo.seinfomationA.util.response.CodeCoreResultList;
import com.seinfo.seinfomationA.util.response.ResponseEntityUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class ManageTeamServiceImpl implements ManageTeamService {

    private final ResponseEntityUtil responseEntityUtil;
    private final ManageTeamMapper manageTeamMapper;


    @Override
    public ModelAndView loadTeamManagePage() {
        ModelAndView mv = new ModelAndView();
        List<Map<String, Object>> teamList = manageTeamMapper.selectTeamListForAdmin(null);
        mv.setViewName("seinfo/admin/teamManage");
        mv.addObject("teamList", teamList);
        return mv;
    }


    @Override
    public ResponseEntity<?> reloadTeamList(Map<String, Object> param) {

        List<Map<String, Object>> teamList = manageTeamMapper.selectTeamListForAdmin(param);

        return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_SUCCESS, "S001", teamList);
    }

    @Override
    @Transactional
    public ResponseEntity<?> deleteData(List<ManageTeamModel> list) throws Exception {
        for(ManageTeamModel data : list){
            manageTeamMapper.deleteData(data.getUserUid());
        }
        return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_SUCCESS, "S001", "삭제되었습니다.");
    }

    @Override
    @Transactional
    public ResponseEntity<?> insertSaveData(List<ManageTeamModel> list) throws Exception {
        manageTeamMapper.InsertSaveData(list);
        return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_SUCCESS, "S001", "저장되었습니다.");
    }
}
