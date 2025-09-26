package com.infnet.professor.responses;

public record GradeResponse(Long gradeId, Long studentId, String studentName, Long disciplineId, String disciplineName, Double grade) {}

