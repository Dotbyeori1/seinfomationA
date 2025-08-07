package com.seinfo.seinfomationA.component.admin.service.impl;

import com.seinfo.seinfomationA.component.admin.mapper.AdminMapper;
import com.seinfo.seinfomationA.component.admin.service.AdminService;
import com.seinfo.seinfomationA.util.response.CodeCoreResultList;
import com.seinfo.seinfomationA.util.response.ResponseEntityUtil;
import com.seinfo.seinfomationA.util.security.AuthUtil;
import com.seinfo.seinfomationA.util.token.TokenUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Slf4j
public class AdminServiceImpl implements AdminService {

    private final AdminMapper adminMapper;
    private final AuthUtil authUtil;
    private final ResponseEntityUtil responseEntityUtil;
    private final TokenUtils tokenUtils;

    @Override
    public ModelAndView getRequestList(int page) {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("seinfo/admin/requestList");

        if (!authUtil.isRoleInTokenAndAuth("ADMIN")) {
            mv.addObject("message", "권한이 불충분 합니다.");
            return mv;
        }

        // 전체 레코드 수 조회
        int totalRecords = adminMapper.getRequestListCountForAdmin();

        // 페이지 정보 계산
        int pageSize = 10;
        int totalPages = Math.max(1, (int) Math.ceil((double) totalRecords / pageSize)); // 최소 1페이지 보장
        int cPage = Math.max(1, Math.min(page, totalPages)); // 현재 페이지 범위 제한
        int startRow = (cPage - 1) * pageSize;

        // 리스트 조회
        Map<String, Object> param = new HashMap<>();
        param.put("startRow", startRow);
        param.put("pageSize", pageSize);
        List<Map<String, Object>> requestList = adminMapper.selectRequestListForAdmin(param);

        Map<String, Object> pageResult = new HashMap<>();
        pageResult.put("cPage", cPage);
        pageResult.put("totalPages", totalPages);
        pageResult.put("hPrev", cPage > 1);
        pageResult.put("hNext", cPage < totalPages);

        mv.addObject("requestList", requestList);
        mv.addObject("pageResult", pageResult);

        return mv;
    }

    @Override
    public ResponseEntity<?> reloadRequestList(int page) {
        if (!authUtil.isRoleInTokenAndAuth("ADMIN")) {
            return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_FAILED, "E001","권한이 불충분 합니다.");
        }

        // 전체 레코드 수 조회
        int totalRecords = adminMapper.getRequestListCountForAdmin();

        // 페이지 정보 계산
        int pageSize = 10;
        int totalPages = Math.max(1, (int) Math.ceil((double) totalRecords / pageSize)); // 최소 1페이지 보장
        int cPage = Math.max(1, Math.min(page, totalPages)); // 현재 페이지 범위 제한
        int startRow = (cPage - 1) * pageSize;

        // 리스트 조회
        Map<String, Object> param = new HashMap<>();
        param.put("startRow", startRow);
        param.put("pageSize", pageSize);
        List<Map<String, Object>> requestList = adminMapper.selectRequestListForAdmin(param);

        Map<String, Object> pageResult = new HashMap<>();
        pageResult.put("cPage", cPage);
        pageResult.put("totalPages", totalPages);
        pageResult.put("hPrev", cPage > 1);
        pageResult.put("hNext", cPage < totalPages);

        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("requestList", requestList);
        resultMap.put("pageResult", pageResult);

        return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_SUCCESS, "S001", resultMap);
    }

    @Override
    public ResponseEntity<?> getRequestDetail(Map<String, Object> param) {
        if (!authUtil.isRoleInTokenAndAuth("ADMIN")) {
            return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_FAILED, "E001", "변경 실패");
        }
        Map<String, Object> ppsDetailMap = adminMapper.selectPpsDetail(param);

        return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_SUCCESS, "S001", ppsDetailMap);
    }

    @Override
    @Transactional
    public ResponseEntity<?> updateProposalState(Map<String, Object> param) throws Exception {
        if (!authUtil.isRoleInTokenAndAuth("ADMIN")) {
            return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_FAILED, "E001",  "변경 실패");
        }

        if(Objects.equals("Y", param.get("modRequest"))){
            param.put("chiefManager", tokenUtils.getClaimsByValue(TokenUtils.TOKEN_USER_ID));
            param.put("userEmail", tokenUtils.getClaimsByValue(TokenUtils.TOKEN_USER_ID));
        }

        adminMapper.updateProposalState(param);

        return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_SUCCESS, "S001", "S001");
    }

    @Override
    @Transactional
    public ResponseEntity<?> sendModRequest(Map<String, Object> param) throws Exception {
        if (!authUtil.isRoleInTokenAndAuth("ADMIN")) {
            return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_FAILED, "E001",  "변경 실패");
        }

        param.put("requestYn", "M");
        param.put("answerYn", "R");
        param.put("drawTitle", "제안서 수정요청 안내");
        param.put("userEmail", tokenUtils.getClaimsByValue(TokenUtils.TOKEN_USER_ID));
        param.put("stateLrtp", "20");
        param.put("startRtp", "30");

        adminMapper.insertModRequestCont(param);
        adminMapper.updateProposalState(param);

        return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_SUCCESS, "S001", "S001");
    }

    @Override
    public ResponseEntity<?> updateLastResult(Map<String, Object> param) throws Exception {
        if (!authUtil.isRoleInTokenAndAuth("ADMIN")) {
            return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_FAILED, "E001",  "변경 실패");
        }

        param.put("userEmail", tokenUtils.getClaimsByValue(TokenUtils.TOKEN_USER_ID));
        adminMapper.updateProposalResult(param);

        return this.responseEntityUtil.getResponseEntity(CodeCoreResultList.RESULT_CODE_SUCCESS, "S001", "S001");
    }
}
