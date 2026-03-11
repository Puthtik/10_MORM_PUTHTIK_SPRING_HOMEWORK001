package org.example._0_morm_puthtik_spring_homework001;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/v1/tickets")
public class TicketController {
    List<Ticket> Tickets = new ArrayList<>();
    private  AtomicLong atomicLong = new AtomicLong(6L);

    public TicketController(){
        Tickets.add(new Ticket(1L,"Pojim","16-09-2024","PP","SR",50.00,"Not-Pain","Walk-In",001));
        Tickets.add(new Ticket(2L ,"Tik","14-07-2024","PP","SR",50.00,"Paid","Walk-In",002));
        Tickets.add(new Ticket(3L ,"Sok","14-07-2024","PP","SR",50.00,"Paid","Walk-In",003));
        Tickets.add(new Ticket(4L ,"Sav","14-08-2024","PP","SR",50.00,"Paid","Booking",004));
        Tickets.add(new Ticket(5L ,"Sun","14-08-2024","PP","SR",50.00,"Paid","Booking",005));
    }

    @PostMapping("/ticket")
    public Ticket createTicket(@RequestBody TicketRequest request){
        Ticket tk = new Ticket();
                tk.setTicketId(atomicLong.getAndIncrement());
                tk.setPassengerName(request.getPassengerName());
                tk.setTravelDate(request.getTravelDate());
                tk.setSourceStation(request.getSourceStation());
                tk.setDestinationStation(tk.getDestinationStation());
                tk.setPrice(request.getPrice());
                tk.setPaymentStatus(request.getPaymentStatus());
                tk.setTicketStatus(request.getTicketStatus());
                tk.setSeatNumber(request.getSeatNumber());

                Tickets.add(tk);
        return tk;
    }

    @GetMapping("/allTicket")
    public List<Ticket> getAllTickets(){
        return Tickets;
    }

    @GetMapping("/{id}")
    public Ticket getTicketById(@PathVariable("id") Long id){
        for(Ticket tk : Tickets){
            if (tk.getTicketId().equals(id)) {
                return tk;
            }
        }
        return null;
    }

    @PutMapping("/{id}")
    public Ticket updateTicketById(@PathVariable("id") Long ticketId, @RequestBody TicketRequest request){
        for (Ticket tk : Tickets){
            if (tk.getTicketId().equals(ticketId)) {
                tk.setPassengerName(request.getPassengerName());
                tk.setTravelDate(request.getTravelDate());
                tk.setSourceStation(request.getSourceStation());
                tk.setDestinationStation(tk.getDestinationStation());
                tk.setPrice(request.getPrice());
                tk.setPaymentStatus(request.getPaymentStatus());
                tk.setTicketStatus(request.getTicketStatus());
                tk.setSeatNumber(request.getSeatNumber());

                return tk;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteTicketById(@PathVariable("id") Long ticketId){
        for (Ticket tk : Tickets){
            if (tk.getTicketId().equals(ticketId)){
                Tickets.remove(tk);
                return "Deleted Successfully!";
            }
        }
        return "Cannot Find Ticket By Id...";
    }

    @GetMapping("/search")
    public Ticket searchByName(@RequestParam("name") String name){
        for (Ticket tk : Tickets){
            if (tk.getPassengerName().equals(name)){
                return tk;
            }
        }
        return null;
    }

    @GetMapping("/filter")
    public List<Ticket> filterByStatusAndTravelDate(@RequestParam("ticketStatus") String ticketStatus, @RequestParam("date") String date){
        List<Ticket> filterTicket = new ArrayList<>();
        for (Ticket tk : Tickets){
            if (tk.getTicketStatus().equals(ticketStatus) && tk.getTravelDate().equals(date)){
                filterTicket.add(tk);
            }
        }
        if (filterTicket.isEmpty()){
            return null;
        }
        else  return filterTicket;
    }



}
