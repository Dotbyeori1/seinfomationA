package com.seinfo.seinfomationA.component.board.Model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class WorkLogModel {
    
    private Long id;                    // 업무일지 고유번호
    private String userEmail;           // 작성자 이메일
    private String title;              // 제목
    private String content;            // 상세 내용
    private LocalDate workDate;        // 단일 날짜 저장용 업무 수행일
    private LocalDateTime createdAt;   // 작성 시간
    private LocalDateTime updatedAt;   // 수정 시간
    private String  isPrivate;         // 비공개 여부

    private Long userId;         // 사용자 고유 ID
    private Double hours;        // 업무 소요 시간
    private String category;     // 업무 분류
    private String fileGrpId;  // 2025 07 30 추가 첨부파일 그룹 ID (공통파일 연동용)

    private LocalDate startDate; // 범위 시작 DB에 저장 안됨 (요청 처리용) 2025 08 06 추가
    private LocalDate endDate;   // 범위 끝 DB에 저장 안됨 (요청 처리용) 2025 08 06 추가

}
