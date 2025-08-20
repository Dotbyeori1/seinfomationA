package com.seinfo.seinfomationA.component.admin.model;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Generated;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Generated
@ApiModel(value = "WebApi manageTeam DTO", description = "팀관리 DTO 객체")
public class ManageTeamModel {

    @ApiModelProperty(name = "userUid", value = "userUid")
    private int userUid;

    @ApiModelProperty(name = "userEmail", value = "이메일")
    private String userEmail;

    @ApiModelProperty(name = "userPhone", value = "모바일")
    private String userPhone;

    @ApiModelProperty(name = "userNm", value = "이름")
    private String userNm;

    @ApiModelProperty(name = "userRole", value = "권한")
    private String userRole;
}
