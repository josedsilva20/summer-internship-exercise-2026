package com.premiumminds.internship.taskscheduler;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.TreeSet;

public class TaskSchedulerService implements ITaskSchedulerService {

    @Override
    public List<Task> getEligibleTasks(Collection<Task> tasks) {
        //throw new UnsupportedOperationException("Not implemented yet");
        TreeSet<Task> tasksTree = new TreeSet<>(new TaskByDependenciesAndPriorityComparator());

        tasksTree.addAll(tasks);


        return new ArrayList<>(tasksTree);
    }

    @Override
    public List<Task> getExecutionOrder(Collection<Task> tasks) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

   // public boolean removeCircularDependencies(Collection<Task> tasks){
        
   // }
}
