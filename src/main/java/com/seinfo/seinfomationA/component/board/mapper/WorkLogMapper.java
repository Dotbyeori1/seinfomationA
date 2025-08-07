package com.seinfo.seinfomationA.component.board.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.seinfo.seinfomationA.component.board.Model.WorkLogModel;

@Mapper
public interface WorkLogMapper {
    
     // 저장
    int insertWorkLog(WorkLogModel workLog);

    // 단일 조회
    WorkLogModel selectWorkLogById(Long id);

    // 사용자 이메일 기반 목록 조회
    List<Map<String,Object>> selectWorkLogsByUserEmail(String userEmail);

    // 수정
    int updateWorkLog(WorkLogModel workLog);

    // 삭제
    int deleteWorkLog(Long id);
    
    //전체 일정 목록 조회 자바에서 권한 체크
    //List<Map<String,Object>> selectAllWorkLogs();  

    //전체 일정 목록 조회 sql에서 권한 체크
    List<Map<String,Object>> selectAllWorkLogs(@Param("isAdmin") boolean isAdmin,
                                           @Param("currentUserEmail") String currentUserEmail);
    
}
