package com.infnet.professor.responses;

public record StudentStatusResponse(Long studentId, String studentName, String studentCpf, Double grade) {}
