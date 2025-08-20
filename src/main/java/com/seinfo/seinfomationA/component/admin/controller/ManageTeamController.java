package com.seinfo.seinfomationA.component.admin.controller;

import com.seinfo.seinfomationA.component.admin.model.ManageTeamModel;
import com.seinfo.seinfomationA.component.admin.service.ManageTeamService;
import com.seinfo.seinfomationA.util.response.CodeCoreResultList;
import com.seinfo.seinfomationA.util.response.ResponseEntityUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
@Slf4j
public class ManageTeamController {

    private final ManageTeamService manageTeamService;
    private final ResponseEntityUtil responseEntityUtil;

    @GetMapping("/teamManage")
    public ModelAndView teamManagePage() {
        return manageTeamService.loadTeamManagePage();
    }

    @PostMapping("/reloadTeamManage")
    public ResponseEntity<?> reloadTeamManage(@RequestBody Map<String, Object> param) {
        return manageTeamService.reloadTeamList(param);
    }

    @PostMapping("/saveData")
    public ResponseEntity<?> saveData(@RequestBody List<ManageTeamModel> list) throws Exception {
        try {
            list.forEach(m ->
                    log.info("row uid={}, name={}, email={}, role={}",
                            m.getUserUid(), m.getUserNm(), m.getUserEmail(), m.getUserRole())
            );
            return manageTeamService.insertSaveData(list);
        }catch (Exception e) {
            log.error("saveData >>> Exception >>> {}", e.getMessage());
            Map<String, Object> rtnMap = new HashMap<>();
            rtnMap.put("message", e.getMessage());
            return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_FAILED, "S001", rtnMap);
        }
    }

    @PostMapping("/deleteData")
    public ResponseEntity<?> deleteData(@RequestBody List<ManageTeamModel> list) throws Exception {
        try {
            return manageTeamService.deleteData(list);
        }catch (Exception e) {
            log.error("deleteData >>> Exception >>> {}", e.getMessage());
            Map<String, Object> rtnMap = new HashMap<String, Object>();
            rtnMap.put("message", e.getMessage());
            return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_FAILED, "S001", rtnMap);
        }
    }
}
