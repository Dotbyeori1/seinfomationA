package com.seinfo.seinfomationA.component.board.service;

import com.seinfo.seinfomationA.component.board.Model.FreeBoardModel;

import org.springframework.http.ResponseEntity;
import org.springframework.web.servlet.ModelAndView;

import java.util.Map;

public interface FreeBoardService {

    ModelAndView loadFreeBoardBoardPage(int page, String keyword, String searchType, String freeBoardNo);

    ResponseEntity<?> reloadFreeBoardList(Map<String, Object> param);   // 자유게시판 목록 조회

    ResponseEntity<?> likePost(Map<String, Object> param) throws Exception;   // 추천 기능

    ResponseEntity<?> registFreeBoard(FreeBoardModel freeBoardModel);

    ModelAndView getFreeBoardDetail(Map<String, Object> param);

    ResponseEntity<?> reloadFreeBoardDetail(Map<String, Object> param);

    ResponseEntity<?> deleteFreeBoard(Map<String, Object> param) throws Exception;

}
