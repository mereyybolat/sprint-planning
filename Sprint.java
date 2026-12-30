package com.epam.rd.autotasks.sprintplanning;

import com.epam.rd.autotasks.sprintplanning.tickets.Bug;
import com.epam.rd.autotasks.sprintplanning.tickets.Ticket;
import com.epam.rd.autotasks.sprintplanning.tickets.UserStory;

public class Sprint {

    private final int timeCapacity;
    private final int ticketsLimit;
    private final Ticket[] tickets;
    private int ticketsCount = 0;
    private int totalEstimate = 0;

    public Sprint(int capacity, int ticketsLimit) {
        this.timeCapacity = capacity;
        this.ticketsLimit = ticketsLimit;
        this.tickets = new Ticket[ticketsLimit];
    }
    private boolean canAdd(Ticket ticket) {
        if(ticket == null)
            return false;
        if(ticket.isCompleted())
            return false;
        if(ticketsCount >= ticketsLimit)
            return false;
        if(totalEstimate + ticket.getEstimate() > timeCapacity)
            return false;
        return true;
    }
    private void add(Ticket ticket) {
        tickets[ticketsCount] = ticket;
        ticketsCount++;
        totalEstimate += ticket.getEstimate();
    }
    private boolean isInSprint(Ticket ticket){
        for(int i=0; i<ticketsCount; i++){
            if(tickets[i] == ticket){
                return true;
            }
        }
        return false;
    }

    public boolean addUserStory(UserStory userStory) {
        if(!canAdd(userStory)){
            return false;
        }
        UserStory[] deps = userStory.getDependencies();
        for(int i=0; i<deps.length; i++){
            if(!deps[i].isCompleted() && !isInSprint(deps[i])){
                return false;
            }
        }
        add(userStory);
        return true;
    }

    public boolean addBug(Bug bugReport) {
        if(!canAdd(bugReport)){
            return false;
        }
        add(bugReport);
        return true;
    }

    public Ticket[] getTickets() {
        Ticket[] copy = new Ticket [ticketsCount];
        for(int i=0; i<ticketsCount; i++){
            copy[i] = tickets[i];
        }
        return copy;
    }

    public int getTotalEstimate() {
        return totalEstimate;
    }
}
