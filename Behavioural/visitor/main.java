package com.pm.DesignPattrens.Behavioural.visitor;

import java.util.ArrayList;
import java.util.List;

public class main {
public static void main(String[] args) {
	List<Item> items = new ArrayList<>();
	  items.add(new PhysicalProduct("Shoes", 1.2));
      items.add(new DigitalProduct("Ebook", 100));
      items.add(new GiftCard("TUF500", 500));
      
      ItemVisitor invoiceItemVisitor = new InvoiceVisitor();
      ItemVisitor shiItemVisitor = new ShippingCostVisitor();
      
      for(Item item: items)
      {
    	  item.accept(shiItemVisitor);
    	  item.accept(invoiceItemVisitor);
    	  System.out.println(" ");
      }
}
}
