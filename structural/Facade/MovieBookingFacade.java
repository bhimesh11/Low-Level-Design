package com.pm.DesignPattrens.structural.Facade;

public class MovieBookingFacade {

    private PaymentService paymentService;
    private seatReservationService seatReservationService;
    private NotificationService notificationService;
    private LoyaltyPointsService loyaltyPointsService;
    private TicketService ticketService;

    public MovieBookingFacade() {
        this.paymentService = new PaymentService();
        this.seatReservationService = new seatReservationService();
        this.notificationService = new NotificationService();
        this.loyaltyPointsService = new LoyaltyPointsService();
        this.ticketService = new TicketService();
    }

    public void bookMovieTicket(String accountNumber,
                                String movieId,
                                String seatNumber,
                                String userEmail,
                                double amount)
    {
        paymentService.makePayment(accountNumber,amount);
        seatReservationService.reserveSeat(movieId,seatNumber);
        ticketService.generateTicket(movieId,seatNumber);
        loyaltyPointsService.loyaltyPoints(accountNumber,50);
        notificationService.sendBookingConfirmation(userEmail);

        System.out.println("Movie ticket booking completed successfully!");
    }
    }

