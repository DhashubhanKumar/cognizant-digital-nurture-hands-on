package com.staff.projection;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StaffSummaryDTO {
    private String fullName;
    private String teamName;
    private String designation;
}
