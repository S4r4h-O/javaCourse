package com.shefani;

import java.util.ArrayList;
import java.util.List;

public class BaseballTeam {

  private final List<BaseballPlayer> members = new ArrayList<>();
  private final String teamName;
  private int totalLosses = 0;
  private int totalTies = 0;
  private int totalWins = 0;

  public BaseballTeam(String teamName) {
    this.teamName = teamName;
  }

  public void addTeamMember(BaseballPlayer player) {
    if (!members.contains(player)) {
      members.add(player);
    }
  }

  public void listTeamMembers() {
    System.out.println(teamName + " Roster:");
    System.out.println(members);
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
