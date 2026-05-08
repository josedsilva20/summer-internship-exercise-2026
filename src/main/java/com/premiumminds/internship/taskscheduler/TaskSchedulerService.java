package com.premiumminds.internship.taskscheduler;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

import com.premiumminds.internship.exceptions.HasLinearDependencyException;

public class TaskSchedulerService implements ITaskSchedulerService {

    @Override
    public List<Task> getEligibleTasks(Collection<Task> tasks){
        TreeSet<Task> tasksTree = new TreeSet<>(new TaskByDependenciesAndPriorityComparator());
        Iterator<Task> iterator =  tasksTree.iterator();
        List<Task> result = new ArrayList<>();
        List<String> errors = new ArrayList<>();

        tasksTree.addAll(tasks);

        while (iterator.hasNext()){
            Task tsk = iterator.next();
            try{
                if (tsk.isDependencyValid(tasksTree)){
                    result.add(tsk);
                }             
            }
            catch(HasLinearDependencyException hcde){
                errors.add(hcde.getMessage());
                iterator.remove();
            }
        }

        if (!errors.isEmpty()) {
            throw new IllegalArgumentException(String.join("\n", errors));
        }

        return result;
    }

    @Override
    public List<Task> getExecutionOrder(Collection<Task> tasks) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
