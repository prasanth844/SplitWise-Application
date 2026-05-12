package com.maniprasanth.splitwise;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SplitwiseApplication {

	public static void main(String[] args) {
		SpringApplication.run(SplitwiseApplication.class, args);
	}

}
// -- user controller
// injects UserService

// POST /user/create

// GET /user/{userId}

// DELETE /user/{userId}

// -- group controller
// POST /group/create
// GET /group/{groupId}
// DELETE /group/{groupId}
// POST /group/{groupId}/addUser
// POST /group/{groupId}/addExpense
// GET  /group/{groupId}/getAllExpenses
// Service, Controller, Repository



/*
User APIs

	- POST /user/create {**
		name: String
	}
	- GET /user/{userId}
	- DELETE /user/{userId}**
	- POST /user/{userId}/pay {
		amount: int
		receivingUserId: int
	}
		- check if receiving and paying user are in at least one common group
		- update balances

Group APIs

	- POST /group/create {
		userIds : int[]
		name: String
	}
	- GET /group/{groupId}
	- DELETE /group/{groupId}
	- POST /group/{groupId}/addUser {
		userIds : int[]
	}
	- POST /group/{groupId}/deleteUser {
		userIds : int[]
	}
	- POST /group/{groupId}/addExpense {
		name: String
		amount: Float
		userId: int
	}
		- calculate amount per user = amount/number of people in group
		- for every except paying user, update balance with negative
		- for paying user

	- GET /group/{groupId}/getAllExpenses
	- GET /group/{groupId}/simplify

 */