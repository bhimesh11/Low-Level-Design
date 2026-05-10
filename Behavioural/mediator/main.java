package com.pm.DesignPattrens.Behavioural.mediator;

public class main {
	
	public static void main(String[] args) {
		DocumentSessionMediatorImpl mediator = new DocumentSessionMediatorImpl();
		
		User alice = new User("Alice",mediator);
		User bob = new User("Bob",mediator);
		User charlie = new User("Charlie",mediator);
		
		//adding users into list
		mediator.join(alice);
		mediator.join(bob);
		mediator.join(charlie);
		
	    // Users making changes
	    alice.makeChange("Added project title");
	    bob.makeChange("Corrected grammar in paragraph 2");
	    
		
	}

}

