package com.premiumminds.internship.taskscheduler;

import java.util.Comparator;

public class TaskByDependenciesAndPriorityComparator implements Comparator<Task> {
    
    @Override
    public int compare(Task t1, Task t2){
        int nDepenciesComparator = Integer.compare(t1.getNDependencies(), t2.getNDependencies());

        if (nDepenciesComparator != 0)
            return nDepenciesComparator;

        return Integer.compare(t1.getPriority(), t2.getPriority());
    }
}
