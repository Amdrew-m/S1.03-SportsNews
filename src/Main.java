import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Reporter> reportersList = new ArrayList<>();

        //=====================BLOQUES DE PRUEBAS=====================================================================
        /*System.out.println("\n==============Football News================\n");

        FootballNews myFootballNews = new FootballNews("Titular de Futbol", "Champions League", "Madrid", "Benzema");
        System.out.println("Titular: " + myFootballNews.getHeadline());
        myFootballNews.setText("El madrid viaja a paris");
        System.out.println(myFootballNews.getText());
        System.out.println("Torneo: " + myFootballNews.getCompetition());
        System.out.println("Club: " + myFootballNews.getClub());
        System.out.println("Jugador: " + myFootballNews.getPlayer());
        System.out.println("Precio final: " + myFootballNews.calculatePrice());
        System.out.println("Puntuacion final: " + myFootballNews.calculateScore());

        System.out.println("\n============Basket News==================\n");
        BasketballNews myBasketNews = new BasketballNews("Titular de Baloncesto", "ACB", "Madrid");
        System.out.println("Titular: " + myBasketNews.getHeadline());
        myBasketNews.setText("Barcelona en la cima ");
        System.out.println(myBasketNews.getText());
        System.out.println("Torneo: " + myBasketNews.getCompetition());
        System.out.println("Club: " + myBasketNews.getClub());
        System.out.println("Precio final: " + myBasketNews.calculatePrice());
        System.out.println("Puntuacion final: " + myBasketNews.calculateScore());

        System.out.println("\n============Tennis News==================\n");
        ArrayList<String> players = new ArrayList<>();
        players.add("Nadal");
        players.add("Federer");
        players.add("Djokovic");
        TennisNews myTennisNews = new TennisNews("Nadal y Djokovic disputan la final", "Roland Garros", players);
        System.out.println("Titular: " + myTennisNews.getHeadline());
        myTennisNews.setText("Barcelona va ganando por mucho ");
        System.out.println(myTennisNews.getText());
        System.out.println("Torneo: " + myTennisNews.getCompetition());
        System.out.println("Contra jugador: " + myTennisNews.getTennisPlayer());
        System.out.println("Precio final: " + myTennisNews.calculatePrice());
        System.out.println("Puntuacion final: " + myTennisNews.calculateScore());

        System.out.println("\n============Formula 1 News==================\n");
        Formula1News myFormula1News = new Formula1News("Titular formula 1 ", "Mercedes");
        System.out.println("Titular: " + myFormula1News.getHeadline());
        myFormula1News.setText("Barcelona va ganando  por mucho ");
        System.out.println(myFormula1News.getText());
        System.out.println("Equipo de escuderia: " + myFormula1News.getTeam());
        System.out.println("Precio final: " + myFormula1News.calculatePrice());
        System.out.println("Puntuacion final: " + myFormula1News.calculateScore());

        System.out.println("\n============Motorcycling News==================\n");
        MotorcyclingNews myMotorcyclingNews = new MotorcyclingNews("Titula de motocicleta", "Honda");
        System.out.println("Titular: " + myMotorcyclingNews.getHeadline());
        myMotorcyclingNews.setText("Barcelona va ganando por mucho ");
        System.out.println(myMotorcyclingNews.getText());
        System.out.println("Equipo de motocicleta: " + myMotorcyclingNews.getTeam());
        System.out.println(("Precio final: " + myMotorcyclingNews.calculatePrice()));
        System.out.println("Puntuacion final: " + myMotorcyclingNews.calculateScore());

        //=======================================================================================
        System.out.println("\n============REPORTEROS==================\n");

        // CREAR OBJETOS REPORTER
        Reporter Ruben = new Reporter("Ruben", "12345678A");
        Reporter karla = new Reporter("Karla", "87654321B");
        Reporter juan = new Reporter("Juan", "45678912C");

        //Asignar los reporteros a las noticias
        reportersList.add(Ruben);
        reportersList.add(karla);
        reportersList.add(juan);

        //ASIGNAR LAS NOTICIAS A LOS REPORTEROS
        Ruben.addNews(myBasketNews);  // Ruben esta recibiendo la noticia
        System.out.println("Reportero Ruben: " + Ruben.getNewsList().size() + " " + "Noticia");

        karla.addNews(myTennisNews);
        karla.addNews(myFootballNews);
        System.out.println("Reportera Karla: " + karla.getNewsList().size() + " " + "Noticias");

        juan.addNews(myFormula1News);
        System.out.println("Reportero Juan: " + juan.getNewsList().size() + " " + "Noticia");

        //RECORRER LA LISTA DE NOTICIAS

        System.out.println("\n=========Noticias de Ruben =======");
        for (int i = 0; i < Ruben.getNewsList().size(); i++) {
            News currentJournal = Ruben.getNewsList().get(i);
            System.out.println("Lista de Ruben " + currentJournal.getHeadline());
        }

        System.out.println("\n=========Noticias de Ana=======");
        for (int i = 0; i < karla.getNewsList().size(); i++) {
            News currentJournal = karla.getNewsList().get(i);
            System.out.println("Lista de Ana: " + currentJournal.getHeadline());
        }

        System.out.println("\n=========Noticias de Juan=======");
        for (int i = 0; i < juan.getNewsList().size(); i++) {
            News currentJournal = juan.getNewsList().get(i);
            System.out.println("Lista de Juan: " + currentJournal.getHeadline());
        }

         */


        int option = 0;
        while (option != 8) {

            System.out.println("\n==================MENU========================\n");
            System.out.println("\n========== SPORTS NEWS ==========");
            System.out.println("Introduce una opción:");
            System.out.println("1. Introducir redactor");
            System.out.println("2. Eliminar redactor");
            System.out.println("3. Introducir noticia en un redactor");
            System.out.println("4. Eliminar noticia");
            System.out.println("5. Mostrar todas las noticias de un redactor");
            System.out.println("6. Calcular puntuación de una noticia");
            System.out.println("7. Calcular precio de una noticia");
            System.out.println("8. Salir");
            option = scanner.nextInt();
            System.out.println("==================================================");

            Reporter selectedReporter = null;
            switch (option) {
                case 1:
                    System.out.println("introduce el nombre del redactor: ");
                    scanner.nextLine();
                    String redactorName = scanner.nextLine();
                    System.out.println("introduce el dni de " + redactorName + ":");
                    String redactorDni = scanner.nextLine();

                    while(redactorName.isBlank() || redactorDni.isBlank()){
                        System.out.println("Datos obligatorios: ");
                        System.out.println("introduce el nombre: ");
                        redactorName = scanner.nextLine();
                        System.out.println("Introduce el dni: ");
                        redactorDni = scanner.nextLine();
                    }

                    Reporter newReporter = new Reporter(redactorName, redactorDni);

                    boolean redactorExiste = false;
                    for (int i = 0; i < reportersList.size(); i++) {
                        Reporter currentReporter = reportersList.get(i);
                        if (currentReporter.getName().equalsIgnoreCase(newReporter.getName()) && currentReporter.getDni().equalsIgnoreCase(newReporter.getDni())) {
                            redactorExiste = true;
                            break;
                        }
                    }
                    if (redactorExiste) {

                        System.out.println("El redactor ya existe!!");
                    } else {
                        reportersList.add(newReporter);
                        System.out.println("Redactor añadido con exito!!");
                        System.out.println("redactores almacenados:" + newReporter.getName() + " " + newReporter.getDni());
                    }

                    System.out.println("Total de redactores: " + reportersList.size());
                    break;

                case 2:
                    System.out.println("Nombre de redactor/a a eliminar: ");
                    scanner.nextLine();
                    redactorName = scanner.nextLine();
                    System.out.println("Introduce el Dni del redactor/a a eliminar: ");
                    redactorDni = scanner.nextLine();

                    boolean redactorEncontrado = false;
                    for (int i = 0; i < reportersList.size(); i++) {
                        Reporter currentReporter = reportersList.get(i);
                        if (currentReporter.getName().equalsIgnoreCase(redactorName) && currentReporter.getDni().equalsIgnoreCase(redactorDni)) {
                            reportersList.remove(i);
                            redactorEncontrado = true;
                            break;
                        }
                    }
                    if (redactorEncontrado) {
                        System.out.println("Reportero eliminado con exito!!");
                    } else {
                        System.out.println("usuario no encontrado");
                    }
                    System.out.println(reportersList.size());
                    break;

                case 3:
                    System.out.println("introduce el nombre del redactor: ");
                    scanner.nextLine();
                    redactorName = scanner.nextLine();
                    System.out.println("introduce el dni de " + redactorName + ":");
                    redactorDni = scanner.nextLine();

                    redactorEncontrado = false;


                    for (int i = 0; i < reportersList.size(); i++) {
                        Reporter currentReporter = reportersList.get(i);
                        if (currentReporter.getName().equalsIgnoreCase(redactorName) && currentReporter.getDni().equalsIgnoreCase(redactorDni)) {
                            redactorEncontrado = true;
                            selectedReporter = currentReporter;
                            break;
                        }
                    }
                    if (redactorEncontrado) {
                        System.out.println("Redactor encontrado");

                        System.out.println("Selecciona el tipo de noticia:");
                        System.out.println("1. Fútbol");
                        System.out.println("2. Baloncesto");
                        System.out.println("3. Tenis");
                        System.out.println("4. Fórmula 1");
                        System.out.println("5. Motociclismo");


                        System.out.println("================================");
                        int newsType = scanner.nextInt();
                        scanner.nextLine();
                        String headlineSelected;
                        String competitionSelected;
                        String clubSelected;
                        String playerSelected;
                        String teamSelected;
                        switch (newsType) {
                            case 1:
                                //FUTBOL
                                System.out.println("Introduce el titular de la noticia: ");
                                headlineSelected = scanner.nextLine();

                                System.out.println("Introduce la competencia: ");
                                competitionSelected = scanner.nextLine();

                                System.out.println("Introduce el nombre del club: ");
                                clubSelected = scanner.nextLine();

                                System.out.println("Introduce el nombre del jugador: ");
                                playerSelected = scanner.nextLine();

                                //CREAR OBJETO DE TIPO FOOTBALL
                                FootballNews newsFootballSelected = new FootballNews(headlineSelected, competitionSelected, clubSelected, playerSelected);
                                selectedReporter.addNews(newsFootballSelected);
                                System.out.println("Noticia almacenada correctamente para " + selectedReporter.getName() + "!");
                                System.out.println(newsFootballSelected.getHeadline());


                                break;
                            case 2:
                                //BALONCESTO

                                System.out.println("Introduce el titular de la noticia: ");
                                headlineSelected = scanner.nextLine();

                                System.out.println("Introduce la competencia: ");
                                competitionSelected = scanner.nextLine();

                                System.out.println("Introduce el nombre del club: ");
                                clubSelected = scanner.nextLine();

                                //CREAR OBJETOS DE TIPO BASKET
                                BasketballNews newsBasketballSelected = new BasketballNews(headlineSelected, competitionSelected, clubSelected);
                                selectedReporter.addNews(newsBasketballSelected);
                                System.out.println("Noticia alamacenada correctamente para " + selectedReporter.getName() + "!");
                                System.out.println(newsBasketballSelected.getHeadline());

                                break;
                            case 3:
                                //TENIS
                                ArrayList<String> tennisPlayersSelected = new ArrayList<>();

                                System.out.println("Introduce el titular de la noticia: ");
                                headlineSelected = scanner.nextLine();

                                System.out.println("Introduce la competencia: ");
                                competitionSelected = scanner.nextLine();

                                System.out.println("Cuantos jugadores quieres añadir?: ");
                                int numberOfPlayers = scanner.nextInt();
                                scanner.nextLine(); // para consuma el salto de linea

                                for (int i = 0; i < numberOfPlayers; i++) {
                                    System.out.println("Introduce el nombre del jugador: " + (i + 1));
                                    tennisPlayersSelected.add(scanner.nextLine());
                                }

                                //CREAR OBJETO DE TIPO TENNIS

                                TennisNews newsTennisSelected = new TennisNews(headlineSelected, competitionSelected, tennisPlayersSelected);
                                selectedReporter.addNews(newsTennisSelected);
                                System.out.println("Noticia alamacenada correctamente para " + selectedReporter.getName() + "!");

                                break;
                            case 4:
                                //FORMULA 1

                                System.out.println("Introduce el titular de la noticia: ");
                                headlineSelected = scanner.nextLine();

                                System.out.println("Introduce el nombre del equipo: ");
                                teamSelected = scanner.nextLine();

                                //CREAR OBJETO DE TIPO FORMULA1

                                Formula1News newsFormula1Selected = new Formula1News(headlineSelected, teamSelected);
                                selectedReporter.addNews(newsFormula1Selected);
                                System.out.println("Noticia alamacenada correctamente para " + selectedReporter.getName() + "!");


                                break;
                            case 5:
                                //MOTOCICLETA


                                System.out.println("Introduce el titular de la noticia: ");
                                headlineSelected = scanner.nextLine();

                                System.out.println("Introduce el nombre del equipo: ");
                                teamSelected = scanner.nextLine();

                                //CREAR OBJETO DE TIPO MOTORCYCLING

                                MotorcyclingNews newsMotorcyclingSelected = new MotorcyclingNews(headlineSelected, teamSelected);
                                selectedReporter.addNews(newsMotorcyclingSelected);
                                System.out.println("Noticia alamacenada correctamente para " + selectedReporter.getName() + "!");


                                break;
                            default:
                                System.out.println("Tipo de noticia no válido");
                        }
                    } else {
                        System.out.println("Redactor no encontado");
                    }

                    break;
                case 4:

                    System.out.println("ingrese el nombre del redactor");
                    scanner.nextLine();
                    redactorName = scanner.nextLine();
                    System.out.println("ingrese el dni");
                    redactorDni = scanner.nextLine();
                    redactorEncontrado = false;


                    String headLineToDelete;

                    boolean deleteNews = false;
                    for (Reporter currentReporter : reportersList) {
                        if ((currentReporter.getName().equalsIgnoreCase(redactorName)) && (currentReporter.getDni().equalsIgnoreCase(redactorDni))) {
                            redactorEncontrado = true;
                            selectedReporter = currentReporter;
                            break;
                        }
                    }

                    if (redactorEncontrado) {

                        System.out.println("El nombre " + redactorName + " con DNI " + redactorDni + " esta en la redaccion.");
                        System.out.println("Que noticia de " + redactorName + " quieres eliminar? ");
                        headLineToDelete = scanner.nextLine();
                        System.out.println("===|" + headLineToDelete + "|===");
                        deleteNews = selectedReporter.deleteNews(headLineToDelete); // Lo cree para saber mientras creaba el menu, que noticia era la que guardaba

                        if (deleteNews) {
                            System.out.println("La noticia se ha eliminado correctamente!!");
                        } else {
                            System.out.println("La noticia no se encontro");
                        }
                    } else {
                        System.out.println("El redactor no se encontro!!");
                    }
                    break;

                case 5:

                    System.out.println("ingrese el nombre del redactor");
                    scanner.nextLine();
                    redactorName = scanner.nextLine();
                    System.out.println("ingrese el dni");
                    redactorDni = scanner.nextLine();
                    redactorEncontrado = false;


                    //ESTE FOR CONTIENE OBJETOS REPORTER

                    for (Reporter currentReporter : reportersList) {
                        if ((currentReporter.getName().equalsIgnoreCase(redactorName)) && (currentReporter.getDni().equalsIgnoreCase(redactorDni))) {
                            redactorEncontrado = true;
                            selectedReporter = currentReporter;
                            break;
                        }
                    }


                    if (redactorEncontrado) {

                        if (selectedReporter.getNewsList().isEmpty()) {

                            System.out.println("El redactor no tiene noticias!");

                        } else {
                            System.out.println("========Noticias del redactor=======");
                            for (News currentNews : selectedReporter.getNewsList()) {

                                System.out.println("|" + redactorName + "| " + currentNews.getHeadline());
                            }
                        }


                    } else {
                        System.out.println(" El redactor no se a encontrado!");
                    }

                    break;
                case 6:

                    System.out.println("ingrese el nombre del redactor");
                    scanner.nextLine();
                    redactorName = scanner.nextLine();
                    System.out.println("ingrese el dni");
                    redactorDni = scanner.nextLine();
                    redactorEncontrado = false;

                    for (Reporter currentReporter : reportersList) {
                        if ((currentReporter.getName().equalsIgnoreCase(redactorName)) && (currentReporter.getDni().equalsIgnoreCase(redactorDni))) {
                            redactorEncontrado = true;
                            selectedReporter = currentReporter;
                            break;
                        }
                    }

                    if (redactorEncontrado) {

                        if (selectedReporter.getNewsList().isEmpty()) {
                            System.out.println("El redactor no tiene noticias");
                        } else {

                            System.out.println("========Noticias del redactor=======\n");
                            for (News currentNews : selectedReporter.getNewsList()) {
                                System.out.println("|" + redactorName + "| " + currentNews.getHeadline());

                                System.out.println(" La puntuacion final es: " + currentNews.calculateScore() + "\n");
                            }
                        }


                    } else {
                        System.out.println(" El redactor no se a encontrado!");
                    }


                    break;
                case 7:
                    System.out.println("ingrese el nombre del redactor");
                    scanner.nextLine();
                    redactorName = scanner.nextLine();
                    System.out.println("ingrese el dni");
                    redactorDni = scanner.nextLine();
                    redactorEncontrado = false;

                    for (Reporter currentReporter : reportersList) {
                        if ((currentReporter.getName().equalsIgnoreCase(redactorName)) && (currentReporter.getDni().equalsIgnoreCase(redactorDni))) {
                            redactorEncontrado = true;
                            selectedReporter = currentReporter;
                            break;
                        }
                    }

                    if (redactorEncontrado) {
                        if (selectedReporter.getNewsList().isEmpty()) {
                            System.out.println("el reportero no tiene noticias ");
                        } else {
                            System.out.println("========Noticias del redactor=======\n");
                            for (News currentNews : selectedReporter.getNewsList()) {
                                System.out.println("|" + redactorName + "| " + currentNews.getHeadline());

                                System.out.println(" El precio final es: " + currentNews.calculatePrice() + "\n");
                            }
                        }


                    } else {
                        System.out.println(" El redactor no se a encontrado!");
                    }
                    break;
                case 8:
                    break;
                default:
                    System.out.println("Opcion erronea");
            }

        }


    }

}