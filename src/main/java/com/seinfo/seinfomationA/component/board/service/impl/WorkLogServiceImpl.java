package com.seinfo.seinfomationA.component.board.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.seinfo.seinfomationA.component.board.Model.WorkLogModel;
import com.seinfo.seinfomationA.component.board.mapper.WorkLogMapper;
import com.seinfo.seinfomationA.component.board.service.WorkLogService;

import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WorkLogServiceImpl  implements WorkLogService{
    
      private final WorkLogMapper workLogMapper;

    @Override // 부모 클래스 이름이나 매개변수가 변경될 경우 @Override가 달려 있으면 오류를 바로 알수있다.가독성,정확하게 같은 메서드가 있는지 검사 등등 그냥 붙여주자.
    public WorkLogModel getWorkLogById(Long id) {
        return workLogMapper.selectWorkLogById(id);
    }

    @Override
    public List<Map<String,Object>> getWorkLogsByUserEmail(String userEmail) {
        return workLogMapper.selectWorkLogsByUserEmail(userEmail);
    }

    @Override
    public int updateWorkLog(WorkLogModel workLog) {
        return workLogMapper.updateWorkLog(workLog);
    }

    @Override
    public int deleteWorkLog(Long id) {
        return workLogMapper.deleteWorkLog(id);
    }

    // 📝 일지 저장
   @Override
public int insertWorkLog(WorkLogModel workLog) {

    int result = workLogMapper.insertWorkLog(workLog);
    return result;
    }

    //권한에따른 조회
@Override
public List<Map<String,Object>> getAllWorkLogs(boolean isAdmin, String currentUserEmail) {
    return workLogMapper.selectAllWorkLogs(isAdmin, currentUserEmail); // 권한은 SQL에서 처리
}

    /*자바에서 권한 체크 
     @Override
public List<Map<String,Object>> getAllWorkLogs(boolean isAdmin, String currentUserEmail) {
    List<Map<String,Object>> allLogs = workLogMapper.selectAllWorkLogs();

    return allLogs.stream()
        .filter(log -> {
            String isPrivate = (String) log.get("isPrivate");
            String authorEmail = (String) log.get("userEmail");

            // 비공개 글은 관리자 또는 작성자 본인만 볼 수 있음
            if ("Y".equals(isPrivate)) {
                return isAdmin || currentUserEmail.equals(authorEmail);
            }
            return true; // 공개 글은 모두 볼 수 있음
        })
        .toList();
}
*/
// 범위날짜 로직 2025 08 06 추가
    @Override
public int insertWorkLogRange(WorkLogModel workLog) {
    if (workLog.getStartDate() == null || workLog.getEndDate() == null) {
        return 0; // 날짜 범위가 없으면 아무 것도 저장하지 않음
    }

    int count = 0;
    LocalDate currentDate = workLog.getStartDate();

    while (!currentDate.isAfter(workLog.getEndDate())) { //날짜 범위만큼 반복하면서 WorkLogModel을 새로 만들어 저장
        WorkLogModel dailyLog = new WorkLogModel();
        dailyLog.setUserEmail(workLog.getUserEmail());
        dailyLog.setTitle(workLog.getTitle());
        dailyLog.setContent(workLog.getContent());
        dailyLog.setWorkDate(currentDate); // 단일 날짜 저장
        dailyLog.setHours(workLog.getHours());
        dailyLog.setCategory(workLog.getCategory());
        dailyLog.setIsPrivate(workLog.getIsPrivate());
        dailyLog.setFileGrpId(workLog.getFileGrpId());

        count += workLogMapper.insertWorkLog(dailyLog);
        currentDate = currentDate.plusDays(1);
    }

    return count;
}


}