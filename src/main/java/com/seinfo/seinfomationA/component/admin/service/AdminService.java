package com.seinfo.seinfomationA.component.admin.service;

import org.springframework.http.ResponseEntity;
import org.springframework.web.servlet.ModelAndView;

import java.util.Map;

public interface AdminService {

    ModelAndView getRequestList(int page);

    ResponseEntity<?> reloadRequestList(int page);

    ResponseEntity<?> getRequestDetail(Map<String, Object> param);

    ResponseEntity<?> updateProposalState(Map<String, Object> param) throws Exception;

    ResponseEntity<?> sendModRequest(Map<String, Object> param) throws Exception;

    ResponseEntity<?> updateLastResult(Map<String, Object> param) throws Exception;
}
