package com.pm.DesignPattrens.Behavioural.visitor;

public class PhysicalProduct implements Item {
String name;
Double weight;
public PhysicalProduct(String name, Double weight) {
	super();
	this.name = name;
	this.weight = weight;
}

 public void accept(ItemVisitor visitor)
 {
	 visitor.visit(this);
 }
}
