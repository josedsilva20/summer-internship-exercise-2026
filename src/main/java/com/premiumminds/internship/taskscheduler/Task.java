package com.premiumminds.internship.taskscheduler;

import java.util.Collection;
import java.util.Set;

import com.premiumminds.internship.exceptions.HasLinearDependencyException;

import java.util.HashSet;

public class Task {

    private final String id;
    private final int priority;
    private final Set<String> dependencies;
    private TaskStatus status;
    private int nDependencies;

    public Task(String id, int priority, Set<String> dependencies) {
        this.id = id;
        this.priority = priority;
        this.dependencies = new HashSet<>(dependencies);
        this.status = TaskStatus.PENDING;
        this.nDependencies = dependencies.size();
    }

    public String getId() {
        return id;
    }

    public int getNDependencies(){
        return nDependencies;
    }

    public int getPriority() {
        return priority;
    }

    public Set<String> getDependencies() {
        return dependencies;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public boolean isDependencyValid(Collection<Task> tasks) throws HasLinearDependencyException{
        for (Task task: tasks){
            if (task.getDependencies().contains(this.getId()))
                throw new HasLinearDependencyException("Circular dependency in task " + task.getId());
        }
        return true;
    }

    @Override
    public boolean equals(Object task){
        if (this == task)
            return true; 
        if (!(task instanceof Task))
            return false;

        return this.getId().equals(((Task)task).getId());
    }

    @Override
    public int hashCode(){
        return this.id.hashCode();
    }

    
}
