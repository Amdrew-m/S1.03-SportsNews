public class MotorcyclingNews extends News {

    // ATRIBUTOS
    private String team;

    public MotorcyclingNews(String headlines, String team) {
        super(headlines);

        this.team = team;
    }


    //METODOS

    public String getTeam() {
        return team;
    }


    @Override
    public double calculatePrice() {
        double price = 100.0;

        if ("Honda".equalsIgnoreCase(team) ||
                "Yamaha".equalsIgnoreCase(team)) {
            price += 50.0;
        }
        return price;
    }


    @Override
    public int calculateScore() {
        int score = 3;
        if ("Honda".equalsIgnoreCase(team) ||
                "Yamaha".equalsIgnoreCase(team)) {
            score += 3;
        }
        return score;

    }


}
