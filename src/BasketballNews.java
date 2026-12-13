public class BasketballNews extends News{
    //ATRIBUTOS
    private String competition;
    private String club;


    //CONTRUCTOR
    public BasketballNews(String headline, String competition, String club){
        super(headline);

        this.competition = competition;
        this.club = club;

    }
    //METODOS
    public String getCompetition(){
        return  competition;

    }
    public String getClub(){
        return club;
    }

    @Override
    public double calculatePrice(){
        double price = 250.0;
        if("Euroliga".equalsIgnoreCase(competition)){
             price += 75.0;
        }if ("Barcelona".equalsIgnoreCase(club) || "Madrid".equalsIgnoreCase(club)){
            price += 75.0;
        }
        return price;
    }
    @Override
    public  int calculateScore(){
        int score = 4;

        if("Euroliga".equalsIgnoreCase(competition)) {
            score += 3;
        }if("ACB".equalsIgnoreCase(competition)) {
            score += 2;
        }if ("Barcelona".equalsIgnoreCase(club) || "Madrid".equalsIgnoreCase(club)){
            score += 1;
        }
        return score;
    }


}
