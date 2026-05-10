package com.pm.DesignPattrens.structural.Facade;

 class PaymentService {

    public void makePayment(String accountNumber , Double amount)
    {
        System.out.println("Payment of ₹" + amount + " successful for account " + accountNumber);
    }
}

class seatReservationService{
     public void reserveSeat(String movieId,String seatNumber)
     {
         System.out.println("Seat " + seatNumber + " reserved for movie " + movieId);
     }
}

class NotificationService{
    public void sendBookingConfirmation(String userEmail) {
        System.out.println("Booking confirmation sent to " + userEmail);
    }
}

class LoyaltyPointsService{
     public void loyaltyPoints(String accountNumber, long loyaltyPoints) {
         System.out.println(loyaltyPoints + " loyalty points added to account " + accountNumber);
     }
}
class TicketService{
    public void generateTicket(String movieId, String seatNumber) {
        System.out.println("Ticket generated for movie " + movieId + ", Seat: " + seatNumber);
    }
}