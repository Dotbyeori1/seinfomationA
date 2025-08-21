package com.seinfo.seinfomationA.component.board.Model;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Data
public class WorkLogGroupModel {
      private String title;           // 대표 제목 (첫 번째 업무일지 기준 또는 그룹 이름)
    private LocalDate workDate;     // 일정 날짜
    private String category;        // 대표 업무 분류 (첫 번째 업무일지 기준)
    private String userEmail;       // 작성자 이메일
    private String fileGrpId;       // 첨부파일 그룹 ID

    private List<WorkLogModel> workLogs; // ✅ 해당 날짜의 모든 업무일지 리스트
    /*member/list API 응답으로 사용
    프론트에서 event.extendedProps.workLogs로 접근
    모달에 그리드로 여러 행을 보여줄 수 있음
    
*/

@Override
public String toString() {
    return "WorkLogGroupModel{" +
            "title='" + title + '\'' +
            ", workDate=" + workDate +
            ", category='" + category + '\'' +
            ", userEmail='" + userEmail + '\'' +
            ", fileGrpId='" + fileGrpId + '\'' +
            ", workLogs=" + (workLogs != null ? workLogs.size() + "건" : "null") +
            '}';
}

}
