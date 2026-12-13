public abstract class News {

    private String headline ;
    private String text = "";
    private int score = 0;
    private double price = 0.0;


    //constructor inicializar el titular
    public News(String headline ){
        this.headline = headline;

    }
        //Modificar y Consultar texto
    public void setText(String text){
        this.text = text;
    }
    public String getText(){
        return text;
    }

    // Modificar Y Consultar titulo
    public void setHeadline(String headline){
        this.headline = headline;
    }
    public String getHeadline(){
        return headline;
    }

    //Modificar y Consultar  precio
    public  void setPrice(double price){
        this.price = price;
    }
    public double getPrice(){
        return price;
    }

    //Modificar y Consultar score
    public  void setScore(int score){
        this.score = score;
    }
    public int getScore(){
        return score;
    }

    public abstract double calculatePrice();

    public  abstract int calculateScore();






}
