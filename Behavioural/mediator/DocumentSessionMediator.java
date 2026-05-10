package com.pm.DesignPattrens.Behavioural.mediator;


//mediator here

public interface DocumentSessionMediator  {
void broadcastChange(String change,User sender );
void join(User user);
}
