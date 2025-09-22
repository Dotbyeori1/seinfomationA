package com.seinfo.seinfomationA.component.admin.mapper;

import com.seinfo.seinfomationA.component.admin.model.TeamMangerModel;
import com.seinfo.seinfomationA.component.admin.model.TeamModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface ManageTeamMapper {

    List<Map<String, Object>> selectTeamMemberList(Map<String, Object> param);
    List<Map<String, Object>> selectMemberList();
    void upsertTeamManger(List<TeamMangerModel> list) throws Exception;
    void updateTeamManger(Map<String, Object> param) throws Exception;
    void deleteTeamManger(@Param("userUid") int userUid) throws Exception;
    List<Map<String, Object>> selectTeamList(Map<String, Object> param);
    void upsertTeam(List<TeamModel> list) throws Exception;
    void deleteTeam(@Param("teamNo") int teamNo) throws Exception;
}
