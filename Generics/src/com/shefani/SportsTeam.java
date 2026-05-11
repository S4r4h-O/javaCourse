package com.shefani;

import java.util.ArrayList;
import java.util.List;

public class SportsTeam<T extends Player, S> {

  private final List<T> members = new ArrayList<>();
  private final String teamName;
  private int totalLosses = 0;
  private int totalTies = 0;
  private int totalWins = 0;
  private S affiliation;

  public SportsTeam(String teamName) {
    this.teamName = teamName;
  }

  public SportsTeam(String teamName, S affiliation) {
    this.teamName = teamName;
    this.affiliation = affiliation;
  }

  public void addTeamMember(T player) {
    if (!members.contains(player)) {
      members.add(player);
    }
  }

  public void listTeamMembers() {
    System.out.print(teamName + " Roster:");
    System.out.println((affiliation == null ? "" : " AFFILIATION: " + affiliation));
    for (T t : members) {
      System.out.println(t.name());
    }
  }

  public int ranking() {
    return (totalLosses * 2) + totalTies + 1;
  }

  @Override
  public String toString() {
    return teamName + " (Ranked " + ranking() + ")";
  }

  public String setScore(int ourScore, int theirScore) {
    String message = "lost to";
    if (ourScore > theirScore) {
      totalWins++;
      message = "beat";
    } else if (ourScore == theirScore) {
      totalTies++;
      message = "tied";
    } else {
      totalLosses++;
    }
    return message;
  }
}
