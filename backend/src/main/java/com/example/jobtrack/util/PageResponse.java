package com.example.jobtrack.util;

import java.util.*;
public record PageResponse<T>(List<T> content, int page, int size, long totalElements, int totalPages) {}
