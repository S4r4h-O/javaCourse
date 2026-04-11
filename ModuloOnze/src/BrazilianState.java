public enum BrazilianState {
  AC("Acre", 2),
  AL("Alagoas", 4),
  AP("Amapá", 2),
  AM("Amazonas", 2),
  BA("Bahia", 5),
  CE("Ceará", 3),
  DF("Distrito Federal", 1),
  ES("Espírito Santo", 6),
  GO("Goiás", 1),
  MA("Maranhão", 3),
  MT("Mato Grosso", 1),
  MS("Mato Grosso do Sul", 1),
  MG("Minas Gerais", 6),
  PA("Pará", 2),
  PB("Paraíba", 4),
  PR("Paraná", 9),
  PE("Pernambuco", 4),
  PI("Piauí", 4),
  RJ("Rio de Janeiro", 7),
  RN("Rio Grande de Norte", 4),
  RS("Rio Grande do Sul", 0),
  RO("Rondônia", 2),
  RR("Roraíma", 2),
  SC("Santa Catarina", 9),
  SP("São Paulo", 8),
  SE("Sergipe", 5),
  TO("Tocantins", 1);

  private final String name;
  private final int code;

  BrazilianState(String name, int code) {
    this.name = name;
    this.code = code;
  }

  public String getName() {
    return name;
  }

  public int getCode() {
    return code;
  }
}
