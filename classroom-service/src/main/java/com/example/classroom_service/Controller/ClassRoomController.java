package com.example.classroom_service.Controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.classroom_service.Dto.ClassRoomRequest;
import com.example.classroom_service.Dto.ClassRoomResponse;
import com.example.classroom_service.Dto.ClassRoomResponseSt;
import com.example.classroom_service.Dto.ClassRoomResponseTc;
import com.example.classroom_service.Dto.ClassRoomSearch;
import com.example.classroom_service.Service.IClassRoomService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/classroom")
public class ClassRoomController {

    private final IClassRoomService service;

    @GetMapping
    public ResponseEntity<Page<ClassRoomResponse>> getAll(Pageable pageable) {
        return ResponseEntity.ok(service.getAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClassRoomResponseSt> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<ClassRoomResponseTc> create(@Valid @RequestBody ClassRoomRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClassRoomResponseTc> update(@Valid @RequestBody ClassRoomRequest request,
            @PathVariable Long id) {
        return ResponseEntity.ok(service.update(request, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/search")
    public ResponseEntity<Page<ClassRoomResponse>> search(@RequestBody ClassRoomSearch classRoomSearch, Pageable pageable){
        return ResponseEntity.ok(service.search(classRoomSearch, pageable));
    }

}
