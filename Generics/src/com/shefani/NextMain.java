package com.shefani;

public class NextMain {

  static void main(String[] args) {
    var philly = new Affiliation("Philadelphia, PA", "city", "US");

    SportsTeam<BaseballPlayer, Affiliation> phillies =
        new SportsTeam<>("Philadelphia Phillies", philly);
    SportsTeam<BaseballPlayer, Affiliation> astros = new SportsTeam<>("Houston Astros");
    scoreResult(phillies, 3, astros, 5);

    SportsTeam<FootballPlayer, Affiliation> afc = new SportsTeam<>("Adelaide Crows");
    var tex = new FootballPlayer("Tex Walker", "Centre half forward");
    afc.addTeamMember(tex);
    afc.listTeamMembers();

    SportsTeam<VolleyballPlayer, Affiliation> adelaide = new SportsTeam<>("Adelaide Storm");
    adelaide.addTeamMember(new VolleyballPlayer("N Roberts", "Setter"));
    adelaide.listTeamMembers();

    var canberra = new SportsTeam<VolleyballPlayer, Affiliation>("Canberra Heat");
    canberra.addTeamMember(new VolleyballPlayer("B Black", "Opposite"));
    canberra.listTeamMembers();
    scoreResult(canberra, 0, adelaide, 1);
  }

  public static <T extends Player, S extends Affiliation> void scoreResult(
      SportsTeam<T, S> team1, int t1Score, SportsTeam<T, S> team2, int t2Score) {
    String message = team1.setScore(t1Score, t2Score);
    team2.setScore(t2Score, t1Score);
    System.out.printf("%s %s %s %n", team1, message, team2);
  }
}
