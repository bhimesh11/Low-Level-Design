package com.pm.DesignPattrens.Behavioural.mediator;

public class User {

	protected String name;
	protected DocumentSessionMediator mediator;
	
	
	 public User(String name, DocumentSessionMediator mediator) {
		super();
		this.name = name;
		this.mediator = mediator;
	}
	// Method for users to make a change
    public void makeChange(String change) {
        System.out.println(name + " edited the document: " + change);
        mediator.broadcastChange(change, this);
    }
    public void recivedChanged(String change,User sender)
    {
        System.out.println(name + " saw change from " + sender.name + ": \"" + change + "\"");
}

}