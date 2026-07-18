/*
 * Created by Pavithra
 */

package com.employeemanagement.repository;

import com.employeemanagement.entity.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    private Employee employee;

    @BeforeEach
    void setUp() {
        employee = Employee.builder()
                .name("Jane Smith")
                .email("jane@example.com")
                .department("HR")
                .position("Manager")
                .salary(new BigDecimal("90000.00"))
                .dateOfJoining(LocalDate.of(2022, 5, 10))
                .build();

        employeeRepository.save(employee);
    }

    @Test
    void existsByEmail_WhenEmailExists_ShouldReturnTrue() {
        assertThat(employeeRepository.existsByEmail("jane@example.com")).isTrue();
    }

    @Test
    void existsByEmail_WhenEmailNotExists_ShouldReturnFalse() {
        assertThat(employeeRepository.existsByEmail("unknown@example.com")).isFalse();
    }

    @Test
    void findByEmail_WhenExists_ShouldReturnEmployee() {
        Optional<Employee> found = employeeRepository.findByEmail("jane@example.com");

        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Jane Smith");
        assertThat(found.get().getDepartment()).isEqualTo("HR");
    }

    @Test
    void findByDepartment_ShouldReturnPagedResults() {
        Page<Employee> page = employeeRepository.findByDepartment("HR", PageRequest.of(0, 10));

        assertThat(page.getContent()).hasSize(1);
        assertThat(page.getContent().get(0).getDepartment()).isEqualTo("HR");
    }

    @Test
    void findByDepartment_WhenNoneMatch_ShouldReturnEmptyPage() {
        Page<Employee> page = employeeRepository.findByDepartment("Finance", PageRequest.of(0, 10));

        assertThat(page.getContent()).isEmpty();
    }

    @Test
    void findByNameContainingIgnoreCase_ShouldReturnMatchingEmployees() {
        Page<Employee> page = employeeRepository.findByNameContainingIgnoreCase("jane", PageRequest.of(0, 10));

        assertThat(page.getContent()).hasSize(1);
        assertThat(page.getContent().get(0).getName()).isEqualTo("Jane Smith");
    }

    @Test
    void findByNameContainingIgnoreCase_CaseInsensitive_ShouldReturnMatchingEmployees() {
        Page<Employee> page = employeeRepository.findByNameContainingIgnoreCase("JANE", PageRequest.of(0, 10));

        assertThat(page.getContent()).hasSize(1);
    }

    @Test
    void save_ShouldPersistEmployee() {
        Employee newEmployee = Employee.builder()
                .name("Bob Johnson")
                .email("bob@example.com")
                .department("IT")
                .position("Developer")
                .salary(new BigDecimal("70000.00"))
                .dateOfJoining(LocalDate.now())
                .build();

        Employee saved = employeeRepository.save(newEmployee);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("Bob Johnson");
    }

    @Test
    void delete_ShouldRemoveEmployee() {
        employeeRepository.delete(employee);

        assertThat(employeeRepository.existsByEmail("jane@example.com")).isFalse();
        assertThat(employeeRepository.findById(employee.getId())).isEmpty();
    }
}
