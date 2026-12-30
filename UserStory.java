package com.epam.rd.autotasks.sprintplanning.tickets;

public class UserStory extends Ticket {
    private final UserStory[] dependencies;

    public UserStory(int id, String name, int estimate, UserStory... dependencies) {
        super(id, name, estimate);
        this.dependencies = dependencies;
    }

    public UserStory[] getDependencies() {
        UserStory[] copy = new UserStory[dependencies.length];
        for(int i=0; i<dependencies.length; i++) {
            copy[i] = dependencies[i];
        }
        return copy;
    }

    @Override
    public void complete() {
        for(int i=0; i<dependencies.length; i++) {
            if(!dependencies[i].isCompleted()) {
                return;
            }
        }
        super.complete();
    }

    @Override
    public String toString() {
        return "[US " +getId() + "] " + getName();
    }
}
