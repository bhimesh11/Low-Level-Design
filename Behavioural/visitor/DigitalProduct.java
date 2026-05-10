package com.pm.DesignPattrens.Behavioural.visitor;

public class DigitalProduct implements Item {
String name;
int downloadSizeInMB;
public DigitalProduct(String name, int downloadSizeInMB) {
	super();
	this.name = name;
	this.downloadSizeInMB = downloadSizeInMB;
}

public void accept (ItemVisitor visitor)
{
	visitor.visit(this);
}
	
}