package com.example.libmgmtbackend.service;

import com.example.libmgmtbackend.dto.PageResponseDTO;
import com.example.libmgmtbackend.dto.ReaderDTO;
import com.example.libmgmtbackend.entity.Reader;
import com.example.libmgmtbackend.repositories.BorrowRecordRepository;
import com.example.libmgmtbackend.repositories.ReaderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReaderService {

    @Autowired
    private ReaderRepository readerRepository;

    @Autowired
    private BorrowRecordRepository borrowRecordRepository;

    public PageResponseDTO<ReaderDTO> searchReaders(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Reader> readerPage = readerRepository.searchReaders(keyword, pageable);
        List<ReaderDTO> content = readerPage.getContent().stream().map(reader -> {
            long borrowingCount = borrowRecordRepository.countByReaderIdIdAndStatus(reader.getId(), "BORROWED");
            ReaderDTO dto = new ReaderDTO();
            dto.setId(reader.getId());
            dto.setCode(reader.getCode());
            dto.setFullName(reader.getFullName());
            dto.setEmail(reader.getEmail());
            dto.setPhone(reader.getPhone());
            dto.setStatus(reader.getStatus());
            dto.setCreatedAt(reader.getCreatedAt());
            dto.setCurrentlyBorrowingCount((int) borrowingCount);
            return dto;
        }).collect(Collectors.toList());
        PageResponseDTO<ReaderDTO> response = new PageResponseDTO<>();
        response.setContent(content);
        response.setPageNo(readerPage.getNumber());
        response.setPageSize(readerPage.getSize());
        response.setTotalElements(readerPage.getTotalElements());
        response.setTotalPages(readerPage.getTotalPages());
        response.setLast(readerPage.isLast());
        return response;
    }

    public ReaderDTO createReader(ReaderDTO readerDTO) {
        Reader reader = new Reader();
        reader.setCode(readerDTO.getCode());
        reader.setFullName(readerDTO.getFullName());
        reader.setEmail(readerDTO.getEmail());
        reader.setPhone(readerDTO.getPhone());
        reader.setStatus(readerDTO.getStatus() != null ? readerDTO.getStatus() : "ACTIVE");
        reader.setCreatedAt(new Date());
        reader = readerRepository.save(reader);
        readerDTO.setId(reader.getId());
        readerDTO.setCreatedAt(reader.getCreatedAt());
        readerDTO.setCurrentlyBorrowingCount(0);
        return readerDTO;
    }

    public ReaderDTO updateReader(Integer id, ReaderDTO readerDTO) {
        Reader reader = readerRepository.findById(id).orElseThrow(() -> new com.example.libmgmtbackend.exceptions.ResourceNotFoundException("Reader not found"));
        reader.setFullName(readerDTO.getFullName());
        reader.setEmail(readerDTO.getEmail());
        reader.setPhone(readerDTO.getPhone());
        reader.setStatus(readerDTO.getStatus());
        reader = readerRepository.save(reader);
        return readerDTO;
    }

    public void deleteReader(Integer id) {
        readerRepository.deleteById(id);
    }
}
