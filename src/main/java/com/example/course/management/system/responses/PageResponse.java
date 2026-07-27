package com.example.course.management.system.responses;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse<T> {

    private List<T> items;

    private int page;

    private int size;

    private long totalItems;

    private int totalPages;

    private boolean last;
}