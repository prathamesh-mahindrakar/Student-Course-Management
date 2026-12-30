package com.studentmanagement.service;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentmanagement.dto.DashboardStatsDTO;
import com.studentmanagement.repo.CourseRepo;
import com.studentmanagement.repo.EntrollmentRepo;
import com.studentmanagement.repo.StudentRepo;

@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private StudentRepo studentRepo;

    @Autowired
    private CourseRepo courseRepo;

    @Autowired
    private EntrollmentRepo entrollmentRepo;

    @Override
    public DashboardStatsDTO getDashboardStats() {

        long totalStudents = studentRepo.count();

        long totalCourses = courseRepo.count();

        String topPerformingCourse = geTopPerformingCourse();

        // Get current month
        YearMonth currentMonth = YearMonth.now();

        // First day of current month
        LocalDateTime startDate =
                currentMonth.atDay(1).atStartOfDay();

        // First day of next month
        LocalDateTime endDate =
                currentMonth.plusMonths(1)
                        .atDay(1)
                        .atStartOfDay();

        // Count students registered this month
        long studentEnrolledThisMonth =
        	    entrollmentRepo.countDistinctStudentByEnrolledDateBetween(
        	        startDate, endDate);

        DashboardStatsDTO dashboardStatsDTO = new DashboardStatsDTO();

        dashboardStatsDTO.setTotalStudents(totalStudents);

        dashboardStatsDTO.setTotalCourses(totalCourses);

        dashboardStatsDTO.setTopPerformingCourse(topPerformingCourse);

        dashboardStatsDTO.setStudentEnrolledThisMonth(studentEnrolledThisMonth);

        return dashboardStatsDTO;
    }

    public String geTopPerformingCourse() {

        return entrollmentRepo.findAll().stream()
                .collect(Collectors.groupingBy(
                        e -> e.getCourse().getCourseCode(),
                        Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("N/A");
    }
}