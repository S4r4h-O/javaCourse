package com.shefani;

public class Main {

  static void main(String[] args) {

    BaseballTeam phillies = new BaseballTeam("Philadelphia Phillies");
    BaseballTeam astros = new BaseballTeam("Houston Astros");
    scoreResult(phillies, 3, astros, 5);

    var harper = new BaseballPlayer("B Harper", "Right Fielder");
    var marsh = new BaseballPlayer("B Marsh", "Right Fielder");
    phillies.addTeamMember(harper);
    phillies.addTeamMember(marsh);
    phillies.listTeamMembers();
  }

  public static void scoreResult(BaseballTeam team1, int t1Score, BaseballTeam team2, int t2Score) {
    String message = team1.setScore(t2Score, t1Score);
    team2.setScore(t2Score, t1Score);
    System.out.printf("%s %s %s %n", team1, message, team2);
  }
}
