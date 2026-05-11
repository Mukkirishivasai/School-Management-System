package com.codegnan.controller;


import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.dto.response.ApiResponse;
import com.codegnan.dto.response.analytics.PassFailReportResponse;
import com.codegnan.dto.response.analytics.StudentExamScoresResponse;
import com.codegnan.dto.response.analytics.StudentFullPerformanceResponse;
import com.codegnan.dto.response.analytics.SubjectAverageResponse;
import com.codegnan.dto.response.analytics.TopPerformerResponse;
import com.codegnan.service.PerformanceService;


@RestController
@RequestMapping("/api/performance")
public class PerformanceController {


    private static final Logger log = LoggerFactory.getLogger(PerformanceController.class);


    private final PerformanceService performanceService;


    public PerformanceController(PerformanceService performanceService) {
        this.performanceService = performanceService;
    }


    @GetMapping("/students/{studentId}")
    public ResponseEntity<ApiResponse<StudentFullPerformanceResponse>> getFullPerformanceReport(
            @PathVariable Integer studentId) {


        log.info("GET /api/performance/students/{}", studentId);


        StudentFullPerformanceResponse report =
                performanceService.getFullPerformanceReport(studentId);


        return ResponseEntity.ok(ApiResponse.success(report));
    }


    @GetMapping("/students/{studentId}/exams/{examId}")
    public ResponseEntity<ApiResponse<StudentExamScoresResponse>> getStudentPerformanceInExam(
            @PathVariable Integer studentId,
            @PathVariable Integer examId) {


        log.info("GET /api/performance/students/{}/exams/{}", studentId, examId);


        StudentExamScoresResponse result =
                performanceService.getStudentPerformanceInExam(studentId, examId);


        return ResponseEntity.ok(ApiResponse.success(result));
    }


    @GetMapping("/subjects/averages")
    public ResponseEntity<ApiResponse<List<SubjectAverageResponse>>>
    getSubjectAverages() {


        log.info("GET /api/performance/subjects/averages");


        List<SubjectAverageResponse> averages =
                performanceService.getSubjectAverages();


        return ResponseEntity.ok(ApiResponse.success(averages, averages.size()));
    }


    @GetMapping("/top-performers")
    public ResponseEntity<ApiResponse<List<TopPerformerResponse>>> getTopPerformers(
            @RequestParam(required = false) Integer limit,
            @RequestParam(required = false) Integer examId) {


        log.info("GET /api/performance/top-performers — limit={}, examId={}", limit, examId);


        List<TopPerformerResponse> topPerformers =
                performanceService.getTopPerformers(limit, examId);


        return ResponseEntity.ok(ApiResponse.success(topPerformers, topPerformers.size()));
    }


    @GetMapping("/exams/{examId}/pass-fail")
    public ResponseEntity<ApiResponse<PassFailReportResponse>> getPassFailReport(
            @PathVariable Integer examId,
            @RequestParam(required = false) Integer passThreshold) {


        log.info("GET /api/performance/exams/{}/pass-fail — passThreshold={}", examId, passThreshold);


        PassFailReportResponse report =
                performanceService.getPassFailReport(examId, passThreshold);


        return ResponseEntity.ok(ApiResponse.success(report));
    }
}


