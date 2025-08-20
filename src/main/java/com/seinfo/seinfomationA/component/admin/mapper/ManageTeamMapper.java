package com.seinfo.seinfomationA.component.admin.mapper;

import com.seinfo.seinfomationA.component.admin.model.ManageTeamModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface ManageTeamMapper {

    List<Map<String, Object>> selectTeamListForAdmin(Map<String, Object> param);
    void InsertSaveData(List<ManageTeamModel> list) throws Exception;
    void deleteData(@Param("userUid") int userUid) throws Exception;
}
