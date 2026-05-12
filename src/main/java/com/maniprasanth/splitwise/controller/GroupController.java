package com.maniprasanth.splitwise.controller;

import com.maniprasanth.splitwise.dto.*;
import com.maniprasanth.splitwise.service.GroupService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/group")
public class GroupController {
    public final GroupService groupService;
    public GroupController(GroupService groupService){
        this.groupService = groupService;
    }

    @PostMapping("/create")
    public ResponseEntity<GroupResponseDto> createGroup(@RequestBody GroupRequestDto requestDto){
        GroupResponseDto responseDto = groupService.createGroup(requestDto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @GetMapping("/{groupId}")
    public ResponseEntity<GroupResponseDto> getGroup(@PathVariable Integer groupId,
                                                          GroupRequestDto request){
        GroupResponseDto response = groupService.getGroup(groupId);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @DeleteMapping("/groupId")
    public ResponseEntity<Void> deleteGroupId(@PathVariable Integer groupId){
        groupService.deleteGroup(groupId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping("/{groupId}/addUser")
    public ResponseEntity<GroupResponseDto> addUser(@PathVariable Integer groupId,
                                                    @RequestBody AddUserRequestDto request){
        GroupResponseDto response = groupService.addUser(groupId,request);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PostMapping("/{groupId}/addExpense")
    public ResponseEntity<ExpenseResponseDto> addExpense(@PathVariable Integer groupId,
                                                         @RequestBody ExpenseRequestDto request){
        ExpenseResponseDto response = groupService.addExpense(groupId,request);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }
    @GetMapping("/{groupId}/getAllExpenses")
    public ResponseEntity<List<ExpenseResponseDto>> getAllExpenses(@PathVariable Integer groupId,
                                                             ExpenseRequestDto request){
        List<ExpenseResponseDto> response = groupService.getAllExpenses(groupId);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
}
