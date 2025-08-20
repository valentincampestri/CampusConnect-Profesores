package com.campusconnect.teachersportal.common.errors;

public final class ErrorCodes {
    public static final String UNAUTHORIZED = "UNAUTHORIZED";
    public static final String FORBIDDEN_ROLE = "FORBIDDEN_ROLE";
    public static final String ATTENDANCE_TOO_EARLY = "ATTENDANCE_TOO_EARLY";
    public static final String INVALID_CLASS_DATE = "INVALID_CLASS_DATE";
    public static final String GRADE_OUT_OF_RANGE = "GRADE_OUT_OF_RANGE";
    public static final String INVALID_AVAILABILITY_VALUE = "INVALID_AVAILABILITY_VALUE";
    public static final String AVAILABILITY_DUPLICATE_BLOCK = "AVAILABILITY_DUPLICATE_BLOCK";
    
    // Future canteen errors (for documentation)
    public static final String INSUFFICIENT_FUNDS = "INSUFFICIENT_FUNDS";
    public static final String CANCELLATION_WINDOW_CLOSED = "CANCELLATION_WINDOW_CLOSED";
    
    private ErrorCodes() {}
}
