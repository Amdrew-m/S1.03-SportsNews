import java.util.ArrayList;

public class TennisNews extends News{

    //ATRIBUTOS
    private String competition  ;
    private ArrayList<String> playersList;


    //CONSTRUCTOR
    public TennisNews(String headline ,String competition,ArrayList<String> tennisPlayers){
        super(headline);
        this.competition = competition;
        this.playersList = tennisPlayers;

    }


    //METODOS

    //de consulta
    public String getCompetition(){
        return competition;
    }
    public ArrayList<String> getTennisPlayer(){
        return playersList;
    }


    @Override
    public double calculatePrice(){
        double  price = 150.0;
           for (int i= 0; i< playersList.size(); i++){
               String currenList = playersList.get(i);
               if("Federer".equalsIgnoreCase(currenList) ||
               "Nadal".equalsIgnoreCase(currenList) ||
               "Djokovic".equalsIgnoreCase(currenList)){
                   price += 100.0;
                   break;
               }
           }
           return price;


    }

    @Override
    public int calculateScore(){
       int score = 4;

        for (int i= 0; i< playersList.size(); i++){
            String currenList = playersList.get(i);
            if("Federer".equalsIgnoreCase(currenList) ||
                    "Nadal".equalsIgnoreCase(currenList) ||
            "Djokovic".equalsIgnoreCase(currenList)){
                score += 3;
                break;
            }
        }

       return score;
    }

}
