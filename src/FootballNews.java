public class FootballNews extends  News{

        //Atributos
        private String competition;
        private String club;
        private String player;

    public FootballNews( String headline, String competition, String club,String player){
        super(headline);

        //Constructor
        this.competition = competition;
        this.club = club;
        this.player = player;

    }

    //metodos
    public String getCompetition(){
        return  competition;
    }
    public String getClub(){
        return club;
    }
    public String getPlayer(){
        return player;
    }

    @Override
    public double calculatePrice(){
        double price = 300.0;

       if("Champions League".equalsIgnoreCase(competition)){
           price += 100.0;
       }if ("Barcelona".equalsIgnoreCase(club) || "Madrid".equalsIgnoreCase(club)){
           price += 100;
        }if ("Ferran Torres".equalsIgnoreCase(player) || "Benzema".equalsIgnoreCase(player)){
           price += 50.0;
        }
       return price;
    }

    @Override
    public int calculateScore(){
        int score = 5;

        if("Champions League".equalsIgnoreCase(competition)){
            score += 3;
        }if(("Liga".equalsIgnoreCase(competition))){
            score +=2;
        }if("Barcelona".equalsIgnoreCase(club) || "Madrid".equalsIgnoreCase(club)){
            score += 1;
        }if ("Ferran Torres".equalsIgnoreCase(player) || "Benzema".equalsIgnoreCase(player)){
           score += 1;
        }
        return score;

    }



}
