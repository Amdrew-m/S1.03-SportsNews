import  java.util.ArrayList;

public class Reporter{
    //atributos
    private String name;
    private final String dni;
    private static double salary = 1500;
    private ArrayList<News> newsList = new ArrayList<>();

     //constructor
     public Reporter(String name, String dni){
         this.name = name;
         this.dni = dni;
     }


     //METODOS
     public void addNews(News news){
           newsList.add(news);

     }

    public ArrayList<News> getNewsList() {
        return new ArrayList<>(newsList);
    }

    public boolean deleteNews(String headline){

         for (int i = 0; i <newsList.size(); i++){
            News currentNews = newsList.get(i);
            if(currentNews.getHeadline().equalsIgnoreCase(headline)){
                newsList.remove(i);
                return  true;
            }
         }
         return false;
    }

    public String getName(){
         return name;
    }
    public String getDni(){
         return dni;
    }

    public static void setSalary(double salary){
        Reporter.salary = salary;
    }
    public static double getSalary(){
         return salary;
    }







}
