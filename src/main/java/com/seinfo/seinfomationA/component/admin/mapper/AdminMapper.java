package com.seinfo.seinfomationA.component.admin.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface AdminMapper {

    List<Map<String, Object>> selectRequestListForAdmin(Map<String, Object> param);
    int getRequestListCountForAdmin();
    Map<String, Object> selectPpsDetail(Map<String, Object> param);
    void updateProposalState(Map<String, Object> param) throws Exception;
    void insertModRequestCont(Map<String, Object> param) throws Exception;
    void updateProposalResult(Map<String, Object> param) throws Exception;
}
