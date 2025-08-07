package com.seinfo.seinfomationA.component.admin.controller;

import com.seinfo.seinfomationA.component.admin.service.AdminService;
import com.seinfo.seinfomationA.util.response.CodeCoreResultList;
import com.seinfo.seinfomationA.util.response.ResponseEntityUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.Map;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
@Slf4j
public class AdminController {

    private final AdminService adminService;
    private final ResponseEntityUtil responseEntityUtil;

    @GetMapping("/requestList")
    public ModelAndView ppsHistoryListPageForAdmin(@RequestParam(defaultValue = "1") int page) {
        return adminService.getRequestList(page);
    }

    @GetMapping("/reloadRequestList")
    public ResponseEntity<?> reloadPpsHistoryList(@RequestParam(defaultValue = "1") int page) {
        return adminService.reloadRequestList(page);
    }

    @PostMapping(value = "/ppsHistoryDetail", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> ppsHistoryDetail(@RequestBody Map<String, Object> param) {
        return adminService.getRequestDetail(param);
    }

    @PostMapping(value = "/updateProposalState", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updateProposalState(@RequestBody Map<String, Object> param) {
        try {
            return adminService.updateProposalState(param);
        }catch (Exception e) {
            log.error("updateProposalState >>> Exception >>> {}", e.getMessage());
            return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_FAILED, "S001", e.getMessage());
        }
    }

    @PostMapping(value = "/modRequest", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> sendModRequest(@RequestBody Map<String, Object> param) {
        try {
            return adminService.sendModRequest(param);
        }catch (Exception e) {
            log.error("sendModRequest >>> Exception >>> {}", e.getMessage());
            return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_FAILED, "S001", e.getMessage());
        }
    }

    @PostMapping(value = "/updateLastResult", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updateLastResult(@RequestBody Map<String, Object> param) {
        try {
            return adminService.updateLastResult(param);
        }catch (Exception e) {
            log.error("updateLastResult >>> Exception >>> {}", e.getMessage());
            return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_FAILED, "S001", e.getMessage());
        }
    }


}
