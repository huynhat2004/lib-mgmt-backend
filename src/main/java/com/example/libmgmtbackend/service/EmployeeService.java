package com.example.libmgmtbackend.service;

import com.example.libmgmtbackend.dto.EmployeeDTO;
import com.example.libmgmtbackend.dto.PageResponseDTO;
import com.example.libmgmtbackend.entity.Employee;
import com.example.libmgmtbackend.exceptions.ResourceNotFoundException;
import com.example.libmgmtbackend.repositories.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;
    public PageResponseDTO<EmployeeDTO> searchEmployees(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Employee> employeePage = employeeRepository.searchEmployees(keyword, pageable);
        List<EmployeeDTO> content = employeePage.getContent().stream().map(emp -> new EmployeeDTO(
                emp.getId(),
                emp.getCode(),
                emp.getFullName(),
                emp.getEmail(),
                emp.getPhone(),
                emp.getAddress(),
                emp.getStatus(),
                emp.getRole(),
                emp.getCreatedAt()
        )).collect(Collectors.toList());

        PageResponseDTO<EmployeeDTO> response = new PageResponseDTO<>();
        response.setContent(content);
        response.setPageNo(employeePage.getNumber());
        response.setPageSize(employeePage.getSize());
        response.setTotalElements(employeePage.getTotalElements());
        response.setTotalPages(employeePage.getTotalPages());
        response.setLast(employeePage.isLast());
        return response;
    }

    public EmployeeDTO createEmployee(EmployeeDTO dto) {
        Employee emp = new Employee();
        emp.setCode(dto.getCode());
        emp.setFullName(dto.getFullName());
        emp.setEmail(dto.getEmail());
        emp.setPhone(dto.getPhone());
        emp.setAddress(dto.getAddress());
        emp.setStatus(dto.getStatus() != null ? dto.getStatus() : "Đang làm việc");
        emp.setRole(dto.getRole());
        emp.setCreatedAt(new Date());

        emp = employeeRepository.save(emp);
        dto.setId(emp.getId());
        dto.setCreatedAt(emp.getCreatedAt());
        return dto;
    }

    public EmployeeDTO updateEmployee(Integer id, EmployeeDTO dto) {
        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nhân viên"));

        emp.setCode(dto.getCode());
        emp.setFullName(dto.getFullName());
        emp.setEmail(dto.getEmail());
        emp.setPhone(dto.getPhone());
        emp.setAddress(dto.getAddress());
        emp.setStatus(dto.getStatus());
        emp.setRole(dto.getRole());

        emp = employeeRepository.save(emp);
        dto.setId(emp.getId());
        dto.setCreatedAt(emp.getCreatedAt());
        return dto;
    }

    public void deleteEmployee(Integer id) {
        if (!employeeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không tìm thấy nhân viên");
        }
        employeeRepository.deleteById(id);
    }
}
