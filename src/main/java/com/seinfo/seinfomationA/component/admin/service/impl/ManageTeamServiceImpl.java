package com.seinfo.seinfomationA.component.admin.service.impl;

import com.seinfo.seinfomationA.component.admin.mapper.ManageTeamMapper;
import com.seinfo.seinfomationA.component.admin.model.TeamMangerModel;
import com.seinfo.seinfomationA.component.admin.model.TeamModel;
import com.seinfo.seinfomationA.component.admin.service.ManageTeamService;
import com.seinfo.seinfomationA.util.response.CodeCoreResultList;
import com.seinfo.seinfomationA.util.response.ResponseEntityUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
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
        List<Map<String, Object>> teamMemberList = manageTeamMapper.selectTeamMemberList(null);
        List<Map<String, Object>> teamList = manageTeamMapper.selectTeamList(null);
        mv.setViewName("seinfo/admin/teamManage");
        mv.addObject("teamList", teamList);
        mv.addObject("teamMemberList", teamMemberList);
        return mv;
    }


    @Override
    public ResponseEntity<?> reloadTeamManagerList(Map<String, Object> param) {

        List<Map<String, Object>> teamList = manageTeamMapper.selectTeamMemberList(param);

        return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_SUCCESS, "S001", teamList);
    }

    @Override
    @Transactional
    public ResponseEntity<?> deleteTeamManger(List<TeamMangerModel> list) throws Exception {
        for(TeamMangerModel data : list){
            manageTeamMapper.deleteTeamManger(data.getUserUid());
        }
        return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_SUCCESS, "S001", "삭제되었습니다.");
    }

    @Override
    @Transactional
    public ResponseEntity<?> upsertTeamManager(List<TeamMangerModel> list) throws Exception {
        String regUserId = SecurityContextHolder.getContext().getAuthentication().getName();
        for(TeamMangerModel data : list){
            data.setRegUserId(regUserId);
        }
        manageTeamMapper.upsertTeamManger(list);
        return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_SUCCESS, "S001", "저장되었습니다.");
    }

    @Override
    public ModelAndView loadTeamListPage() {
        ModelAndView mv = new ModelAndView();
        List<Map<String, Object>> teamMemberList = manageTeamMapper.selectMemberList();
        List<Map<String, Object>> teamList = manageTeamMapper.selectTeamList(null);
        mv.setViewName("seinfo/admin/teamlist");
        mv.addObject("teamMemberList", teamMemberList);
        mv.addObject("teamList", teamList);
        return mv;
    }

    @Override
    public ResponseEntity<?> reloadTeamList(Map<String, Object> param) {
        List<Map<String, Object>> teamList = manageTeamMapper.selectTeamList(param);
        return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_SUCCESS, "S001", teamList);
    }


    @Override
    public ResponseEntity<?> upsertTeam(List<TeamModel> list) throws Exception {
        manageTeamMapper.upsertTeam(list);
        for(TeamModel data : list){
            if(data.getTeamManager() != null) {
                Map<String, Object> param = new HashMap<>();
                param.put("teamNo", data.getTeamNo());
                param.put("userUid", data.getTeamManager());
                manageTeamMapper.updateTeamManger(param);
            }
        }
        return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_SUCCESS, "S001", "저장되었습니다.");
    }

    @Override
    public ResponseEntity<?> deleteTeam(List<TeamModel> list) throws Exception {
        for(TeamModel data : list){
            manageTeamMapper.deleteTeam(data.getTeamNo());
        }
        return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_SUCCESS, "S001", "삭제되었습니다.");
    }
}
