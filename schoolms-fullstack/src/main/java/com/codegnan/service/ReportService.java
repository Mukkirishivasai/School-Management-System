package com.codegnan.service;


import java.util.List;

import com.codegnan.dto.response.analytics.ExamLeaderboardResponse;
import com.codegnan.dto.response.analytics.ExamSummaryResponse;
import com.codegnan.dto.response.analytics.StudentCompareResponse;
import com.codegnan.dto.response.analytics.StudentTrendResponse;


public interface ReportService {


    ExamLeaderboardResponse getExamLeaderboard(Integer examId);


    List<ExamSummaryResponse> getExamSummary(Integer minTotalScore);


    StudentCompareResponse compareStudents(Integer studentIdA, Integer studentIdB, Integer examId);


    StudentTrendResponse getStudentTrend(Integer studentId, Integer subjectId);
}
