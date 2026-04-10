package com.bonussystem.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class EmployeeTest {

    @Test
    void shouldStoreAndReturnAllFields() {
        Employee employee = new Employee("Alice", 10, 85, 5, 2, true);

        assertThat(employee.getName()).isEqualTo("Alice");
        assertThat(employee.getYearsOfService()).isEqualTo(10);
        assertThat(employee.getPerformanceScore()).isEqualTo(85);
        assertThat(employee.getCompletedProjects()).isEqualTo(5);
        assertThat(employee.getAbsenceDays()).isEqualTo(2);
        assertThat(employee.isTeamLeader()).isTrue();
    }

    @Test
    void shouldHandleNonTeamLeader() {
        Employee employee = new Employee("Bob", 3, 60, 2, 0, false);

        assertThat(employee.getName()).isEqualTo("Bob");
        assertThat(employee.isTeamLeader()).isFalse();
    }
}
