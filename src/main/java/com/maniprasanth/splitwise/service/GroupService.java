package com.maniprasanth.splitwise.service;

import com.maniprasanth.splitwise.dto.*;
import com.maniprasanth.splitwise.model.Balance;
import com.maniprasanth.splitwise.model.Expense;
import com.maniprasanth.splitwise.model.Group;
import com.maniprasanth.splitwise.model.User;
import com.maniprasanth.splitwise.repository.BalanceRepository;
import com.maniprasanth.splitwise.repository.ExpenseRepository;
import com.maniprasanth.splitwise.repository.GroupRepository;
import com.maniprasanth.splitwise.repository.UserRepository;
import org.springframework.stereotype.Service;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GroupService {
    public final GroupRepository groupRepository;
    public final UserRepository userRepository;
    public final BalanceRepository balanceRepository;
    public final ExpenseRepository expenseRepository;
    public GroupService(GroupRepository groupRepository,
                        UserRepository userRepository,
                        BalanceRepository balanceRepository,
                        ExpenseRepository expenseRepository) {
        this.groupRepository = groupRepository;
        this.userRepository = userRepository;
        this.balanceRepository = balanceRepository;
        this.expenseRepository = expenseRepository;
    }

    public GroupResponseDto createGroup(GroupRequestDto request){

        List<User> users = userRepository.findAllById(request.getUserIds());

        Group group = new Group();
        group.setName(request.getName());
        group.setUsers(users);

        Group savedGroup = groupRepository.save(group);

        GroupResponseDto response = new GroupResponseDto();
        response.setId(savedGroup.getId());
        response.setName(savedGroup.getName());

        List<String> memberNames = savedGroup.getUsers()
                .stream()
                .map(User::getName)
                .collect(Collectors.toList());
        response.setMemberNames(memberNames);
        return response;
    }

    public GroupResponseDto getGroup(int groupId){
        Group group = groupRepository.findById(groupId)
                .orElseThrow(()->
                        new RuntimeException("group not found"+groupId));

        GroupResponseDto responseDto = new GroupResponseDto();
        responseDto.setId(group.getId());
        responseDto.setName(group.getName());

        List<String> memberNames = group.getUsers()
                .stream()
                .map(User::getName)
                .collect(Collectors.toList());

        responseDto.setMemberNames(memberNames);
        return responseDto;
    }

    public void deleteGroup(Integer id){
        if(!groupRepository.existsById(id)){
            throw new RuntimeException("group not fount"+id);
        }
        groupRepository.deleteById(id);
    }

    public GroupResponseDto addUser(Integer groupId, AddUserRequestDto request){
        Group group = groupRepository.findById(groupId)
                .orElseThrow(()->
                        new RuntimeException("group not found"+groupId));

        List<User> usersToAdd = userRepository.findAllById(request.getUserIds());

        List<User> existingUser = group.getUsers();
        existingUser.addAll(usersToAdd);
        group.setUsers(existingUser);

        Group savedGroup = groupRepository.save(group);

        GroupResponseDto responseDto = new GroupResponseDto();
        responseDto.setId(savedGroup.getId());
        responseDto.setName(savedGroup.getName());

        List<String> memberNames = savedGroup.getUsers()
                .stream()
                .map(User::getName)
                .collect(Collectors.toList());
        responseDto.setMemberNames(memberNames);
        return responseDto;
    }

    public ExpenseResponseDto addExpense(Integer groupId, ExpenseRequestDto request){
        Group group = groupRepository.findById(groupId)
                .orElseThrow(()->
                        new RuntimeException("group not found"+groupId));

        User paidBy = userRepository.findById(request.getUserId())
                .orElseThrow(()->
                        new RuntimeException("user not fount"+request.getUserId()));

        Expense expense = new Expense();
        expense.setName(request.getName());
        expense.setAmount(request.getAmount());
        expense.setGroup(group);
        expense.setPaidBy(paidBy);

        Expense savedExpense = expenseRepository.save(expense);

        BigDecimal splitAmount = request.getAmount()
                .divide(BigDecimal.valueOf(group.getUsers().size()),
                        2,
                        RoundingMode.HALF_UP);

        for(User member :group.getUsers()){
            if(Objects.equals(member.getId() ,paidBy.getId())){
                continue;
            }
            //check if exists
            Optional<Balance> existingBalance = balanceRepository.
                    findByPayingUserAndReceivingUser(member,paidBy);

            if(existingBalance.isPresent()){
                Balance balance = existingBalance.get();
                balance.setAmount(balance.getAmount().add(splitAmount));
                balanceRepository.save(balance);
            }else{
                Balance newBalance = new Balance();
                newBalance.setPayingUser(member);
                newBalance.setReceivingUser(paidBy);
                newBalance.setAmount(splitAmount);
                balanceRepository.save(newBalance);
            }
        }
        ExpenseResponseDto responseDto = new ExpenseResponseDto();
        responseDto.setId(savedExpense.getId());
        responseDto.setName(savedExpense.getName());
        responseDto.setAmount(savedExpense.getAmount());
        responseDto.setPaidByName(paidBy.getName());
        return responseDto;
    }

    public List<ExpenseResponseDto> getAllExpenses(Integer groupId) {
        Group group = groupRepository.findById(groupId).
                orElseThrow(()->
                        new RuntimeException("group not found"+groupId));
        
        List<Expense> expenses = expenseRepository.findByGroup(group);

        return group.getExpenses()
                .stream()
                .map(expense -> {
                    ExpenseResponseDto dto = new ExpenseResponseDto();
                    dto.setId(expense.getId());
                    dto.setName(expense.getName());
                    dto.setAmount(expense.getAmount());
                    dto.setPaidByName(expense.getPaidBy().getName());
                    return dto;
                })
                .collect(Collectors.toList());
    }
}
