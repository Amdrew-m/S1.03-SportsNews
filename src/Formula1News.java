public class Formula1News extends News {

    //ATRIBUTOS
    private String team;

    public Formula1News(String headline, String team){
        super(headline);

        this.team = team;
    }


    //METODOS
     public String getTeam(){
        return team;
     }


     @Override
    public double calculatePrice(){
        double price = 100.0;
            if ("Ferrari".equalsIgnoreCase(team) ||
                "Mercedes".equalsIgnoreCase(team)){
                price += 50.0;
            }
            return price;
     }

     @Override
    public int calculateScore(){
        int score = 4;
         if ("Ferrari".equalsIgnoreCase(team) ||
                 "Mercedes".equalsIgnoreCase(team)){
             score += 2;
         }
         return score;

     }


}
