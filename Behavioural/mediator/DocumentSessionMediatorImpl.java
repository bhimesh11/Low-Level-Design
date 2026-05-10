package com.pm.DesignPattrens.Behavioural.mediator;

import java.util.ArrayList;
import java.util.List;

public class DocumentSessionMediatorImpl implements DocumentSessionMediator {

	private List<User> users = new ArrayList<>();

	public void broadcastChange(String change, User sender) {
		
		for (User user : users) {
			if (user != sender) {
				user.recivedChanged(change, sender);
			}
		System.out.println("User dont have access to make changes");
		}
	}

	@Override
	public void join(User user) {
		users.add(user);

	}

}
