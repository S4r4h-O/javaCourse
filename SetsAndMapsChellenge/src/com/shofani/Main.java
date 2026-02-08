package com.shofani;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

  public static void main(String[] args) {

    Set<Task> tasks = TaskData.getTasks("all");
    sortAndPrint("All tasks", tasks);

    Comparator<Task> sortByPriority = Comparator.comparing(Task::getPriority);
    Set<Task> annsTasks = TaskData.getTasks("Ann");
    sortAndPrint("Ann's tasks", annsTasks, sortByPriority);

    Set<Task> bobsTasks = TaskData.getTasks("Bob");
    Set<Task> carolsTasks = TaskData.getTasks("Carol");
    List<Set<Task>> sets = List.of(annsTasks, bobsTasks, carolsTasks);

    Set<Task> assignedTasks = getUnion(sets);
    sortAndPrint("Assigned tasks", assignedTasks);

    Set<Task> everyTask = getUnion(List.of(tasks, assignedTasks));
    sortAndPrint("The true all tasks", everyTask);

    Set<Task> missingTasks = getDifference(everyTask, tasks);
    sortAndPrint("Missing tasks", missingTasks);

    Set<Task> unassignedTasks = getDifference(tasks, assignedTasks);
    sortAndPrint("Unassigned tasks", unassignedTasks, sortByPriority);

    Set<Task> overlap =
        getUnion(
            List.of(
                getIntersect(annsTasks, bobsTasks),
                getIntersect(carolsTasks, bobsTasks),
                getIntersect(annsTasks, carolsTasks)));
    sortAndPrint("Assigned to multiples", overlap, sortByPriority);

    List<Task> overlapping = new ArrayList<>();
    for (Set<Task> set : sets) {
      Set<Task> dupes = getIntersect(set, overlap);
      overlapping.addAll(dupes);
    }

    Comparator<Task> priorityNatural = sortByPriority.thenComparing(Comparator.naturalOrder());
    sortAndPrint("Overlapping", overlapping, priorityNatural);
  }

  private static Set<Task> getUnion(List<Set<Task>> sets) {
    Set<Task> union = new HashSet<>();
    for (var taskSet : sets) {
      union.addAll(taskSet);
    }
    return union;
  }

  private static Set<Task> getIntersect(Set<Task> a, Set<Task> b) {
    Set<Task> intersect = new HashSet<>(a);
    intersect.retainAll(b);
    return intersect;
  }

  private static Set<Task> getDifference(Set<Task> a, Set<Task> b) {
    Set<Task> result = new HashSet<>(a);
    result.removeAll(b);
    return result;
  }

  private static void sortAndPrint(
      String header, Collection<Task> collection, Comparator<Task> comparator) {
    System.out.println("-".repeat(90));
    System.out.println(header);
    System.out.println("-".repeat(90));

    List<Task> list = new ArrayList<>(collection);
    list.sort(comparator);
    list.forEach(System.out::println);
  }

  private static void sortAndPrint(String header, Collection<Task> collection) {
    sortAndPrint(header, collection, null);
  }
}