import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.ArrayList;

public class UserInterface {
  private Club club;
  private ClubSaver saver;
  private LoginManager loginManager;

  public UserInterface(Club club, ClubSaver saver, LoginManager loginManager) {
    this.club = club;
    this.saver = saver;
    this.loginManager = loginManager;
  }

  public void run() {
    boolean running = true;
    while (running) {
      showMenu();
      int choice = Integer.parseInt(IO.readln("Vælg et nummer fra menuen: "));

      switch (choice) {
        case 1 -> chairmanLogin();
        case 2 -> trainerLogin();
        case 3 -> kassererLogin();
        case 0 -> running = false;
        default -> IO.println("Ugyldigt valg. Indtast rigtig mulighed");
      }
    }
  }

  public void showMenu() {
    IO.println("*******************");
    IO.println("Vælg en menu: ");
    IO.println("1. Formand menu");
    IO.println("2. Træner menu");
    IO.println("3. Kasserer menu");
    IO.println("0. Afslut");
    IO.println("*******************");
  }

  public void chairmanLogin() {
    IO.println("*******************");
    String username = IO.readln("Username: ");
    String password = IO.readln("Password: ");
    if (loginManager.loginChairman(username, password)) {
      IO.println("1. Almindeligt medlem");
      IO.println("2. Konkurrencesvømmer");
      IO.println("3. Fjern et medlem");
      int choice = Integer.parseInt(IO.readln("Vælg medlems form: "));
      switch (choice) {
        case 1 -> createRegularMember();
        case 2 -> createCompetitionMember();
        case 3 -> removeMember();
      }
    } else {
      IO.println("Forkert brugernavn eller kodeord");
    }
  }

  public void kassererLogin() {
    IO.println("*******************");
    String username = IO.readln("Username: ");
    String password = IO.readln("Password: ");
    if (loginManager.loginKasserer(username, password)) {
      IO.println("1. Betalte medlemmer");
      IO.println("2. Medlemmer i restance");
      IO.println("3. Forventet kontigent");
      IO.println("4. Registre betaling");
      int choice = Integer.parseInt(IO.readln("Vælg oversigt: "));
      switch (choice) {
        case 1 -> showPaidMembers();
        case 2 -> showUnPaidMembers();
        case 3 -> showExpectedFee();
        case 4 -> registerPayment();
        default -> IO.println("Ugyldigt valg");
      }
    } else {
      IO.println("Forkert brugernavn eller kodeord");
    }
  }

  public int getAvailableMemberID() {
    int memberID = Integer.parseInt(IO.readln("Indtast medlemsnummer: "));
    while (club.memberIdExists(memberID)) {
      IO.println("Medlemsnummeret eksistere allerede, prøv igen.");
      memberID = Integer.parseInt(IO.readln("Indtast medlemsnummer: "));
    }
    return memberID;
  }

  public void saveMembers() {
    try {
      saver.saveMembers(club.getMembers(), Path.of("data/members.csv"));
      IO.println("Du har gemt medlemmet");
    } catch (IOException e) {
      IO.println("Der skete en fejl: " + e.getLocalizedMessage());
    }

  public void saveCompetitionResults() {
    try {
      saver.saveCompetitionResults(club.getMembers(), Path.of("data/competitionResults.csv"));
      IO.println("Du har gemt konkurrence resultaterne");
    } catch (IOException e) {
      IO.println("Der skete en fejl: " + e.getLocalizedMessage());
    }
  }

  // "return;" Stopper metoden hvis ikke der er noget opfyldt
  public void showPaidMembers() {
    List<Member> paidMembers = club.getPaidMembers();

    public void saveMembers() {
        try {
            saver.saveMembers(club.getMembers(), Path.of("data/members.csv"));
            IO.println("Du har gemt medlemmet");
        } catch (IOException e) {
            IO.println("Der skete en fejl: " + e.getLocalizedMessage());
        }
    }

    public void saveCompetitionResults() {
        try {
            saver.saveCompetitionResults(club.getMembers(), Path.of("data/competitionResults.csv"));
            IO.println("Du har gemt konkurrence resultaterne");
        } catch (IOException e) {
            IO.println("Der skete en fejl: " + e.getLocalizedMessage());
        }
    }

    public void saveTrainingResults() {
        try {
            saver.saveTrainingResults(club.getMembers(), Path.of("data/trainingResults.csv"));
            IO.println("Du har gemt træningsresultaterne");
        } catch (IOException e) {
            IO.println("Der skete en fejl: " + e.getLocalizedMessage());
        }
    }

    // "return;" Stopper metoden hvis ikke der er noget opfyldt
    public void showPaidMembers() {
        List<Member> paidMembers = club.getPaidMembers();

        if (paidMembers.isEmpty()) {
            IO.println("Ingen medlemmer har betalt");
            return;
        }
        IO.println("Betalte medlemmer");
        for (var member : paidMembers) {
            IO.println(member.getName());
        }
    }

    public void showUnPaidMembers() {
        List<Member> unpaidMembers = club.getUnpaidMembers();

        if (unpaidMembers.isEmpty()) {
            IO.println("Alle medlemmer har betalt");
            return;
        }
        IO.println("Members i restance");
        for (var member : unpaidMembers) {
            IO.println(member.getName());
        }
    }

    public void showExpectedFee() {
        IO.println("Forventet kontigent: " + club.calculateExpectedFee() + "kr. ");
    }

    public void registerPayment() {
        int memberID = readInt("Indtast medlemsnummer: ");
        for (var member : club.getMembers()) {
            if (member.getMemberID() == memberID) {
                member.setPaid(true);
                saveMembers();
                IO.println(member.getName() + " har betalt");
                return;
            }
        }
        IO.println("Medlemmet findes ikke");
    }

    public void createRegularMember() {
        int memberID = getAvailableMemberID();
        String name = IO.readln("Indtast navn på medlem: ");
        LocalDate dateOfBirth = readDate("Indtast medlemmets fødselsdato (YYYY-MM-DD): ");

        int statusChoice = readInt("""
                Vælg medlemsstatus:
                1. Aktiv
                2. Passiv \n""");
        boolean isActive;
        while (statusChoice != 1 && statusChoice != 2) {
            statusChoice = readInt("Tast gyldigt indput");
        }
        if (statusChoice == 1) {
            isActive = true;
        } else {
            isActive = false;
        }
        club.addMember(new Member(memberID, name, dateOfBirth, isActive));
        saveMembers();
    }

  public void showExpectedFee() {
    IO.println("Forventet kontigent: " + club.calculateExpectedFee() + "kr. ");
  }

  public void registerPayment() {
    int memberID = Integer.parseInt(IO.readln("Indtast medlemsnummer: "));
    for (var member : club.getMembers()) {
      if (member.getMemberID() == memberID) {
        member.setPaid(true);
        saveMembers();
        IO.println(member.getName() + " har betalt");
        return;
      }
    }
    IO.println("Medlemmet findes ikke");
  }

  public void createRegularMember() {
    int memberID = getAvailableMemberID();
    String name = IO.readln("Indtast navn på medlem: ");
    LocalDate dateOfBirth = LocalDate.parse(IO.readln("Indtast medlemmets fødselsdato (YYYY-MM-DD): "));

    int statusChoice = Integer.parseInt(IO.readln("""
            Vælg medlemsstatus:
            1. Aktiv
            2. Passiv \n"""));
    boolean isActive;
    while (statusChoice != 1 && statusChoice != 2) {
      statusChoice = Integer.parseInt(IO.readln("Tast gyldigt indput"));
    }
    if (statusChoice == 1) {
      isActive = true;
    } else {
      isActive = false;
    }
    club.addMember(new Member(memberID, name, dateOfBirth, isActive));
    saveMembers();
  }

  public void createCompetitionMember() {
    int memberID = getAvailableMemberID();
    String name = IO.readln("Indtast navn på medlem: ");
    LocalDate dateOfBirth = LocalDate.parse(IO.readln("Indtast medlemmets fødselsdato (YYYY-MM-DD): "));
    club.addMember(new MemberCompetitive(memberID, name, dateOfBirth));
    saveMembers();
  }

  public void removeMember() {
    int memberID = Integer.parseInt(IO.readln("Tast ID'et på medlemmet der skal fjernes: "));
    club.removeMember(memberID);
    saveMembers();
  }

  public void trainerLogin() {
    IO.println("*******************");
    String username = IO.readln("Username: ");
    String password = IO.readln("Password: ");
    if (loginManager.loginTrainer(username, password)) {
      IO.println("1. Tilføj konkurrence resultat");
      IO.println("2. Tilføj træning resultat");
      IO.println("3. Få konkurrence top 5 pr disciplin");
      IO.println("4. Få trænings top 5 pr disciplin ");
      int choice = Integer.parseInt(IO.readln("Vælg 1, 2, 3 eller 4: "));
      switch (choice) {
        case 1 -> createCompetitionResult();
        case 2 -> createTrainingResult();
        case 3 -> showCompetitionTop5s();
        case 4 -> showTrainingResultTop5s();
      }
    } else {
      IO.println("Forkert brugernavn eller kodeord");
    }
  }

  public SwimDisciplin selectSwimDisciplin() {
    SwimDisciplin[] disciplinList = SwimDisciplin.values();
    for (int i = 0; i < disciplinList.length; i++) {
      IO.println((i + 1) + ": " + disciplinList[i]);
    }
    int disciplinChoice = Integer.parseInt(IO.readln("Vælg en disciplin: "));
    while (disciplinChoice < 1 || disciplinChoice > disciplinList.length) {
      disciplinChoice = Integer.parseInt(IO.readln("Indtast gyldigt tal fra menuen: "));
    }
    return disciplinList[disciplinChoice - 1];
  }

  public void createCompetitionResult() {
    int memberID = Integer.parseInt(IO.readln("Indtast medlemmets nummer: "));
    MemberCompetitive competitive = club.findCompetitiveMember(memberID);
    if (competitive != null) {
      SwimDisciplin selectedDisciplin = selectSwimDisciplin();
      String competition = IO.readln("Indtast stævne: ");
      int placement = Integer.parseInt(IO.readln("Indtast placering i konkurrencen: "));
      double time = Double.parseDouble(IO.readln("Indtast gennemført tid(sekunder): "));
      LocalDate date = LocalDate.parse(IO.readln("Indtast datoen for konkurrencen(YYYY-MM-DD): "));
      CompetitionResult result = new CompetitionResult(selectedDisciplin, competition, placement, time, date);
      competitive.addCompetitionResult(result);
      saveCompetitionResults();
    } else {
      IO.println("Ingen medlemmer med det medlemsnummer.");
    }
  }

  public void showCompetitionTop5s() {
    int memberID = Integer.parseInt(IO.readln("Indtast medlemmets nummer: "));
    MemberCompetitive competitionMedlem = club.findCompetitiveMember(memberID);

    if (competitionMedlem == null) {
      IO.println("Ingen konkurrencesvømmer med det medlemsnummer.");
      return;
    }

    CompetitionResultTop5 top5 = new CompetitionResultTop5();

    IO.println("");
    IO.println("Top 5 for " + competitionMedlem.getName());
    IO.println("");

    for (SwimDisciplin disciplin : SwimDisciplin.values()) {
      ArrayList<Double> times = top5.getTimes(competitionMedlem, disciplin);
      ArrayList<Double> best = top5.getTop5(times);
      printCompetitionTop5(disciplin, best);
    }
  }

  public void printCompetitionTop5(SwimDisciplin disciplin, ArrayList<Double> times) {
    IO.println("Top 5 i Competition " + disciplin);

    if (times.isEmpty()) {
      IO.println("Ingen resultater endnu");
    }

    for (int i = 0; i < times.size(); i++) {
      int place = i + 1;
      double time = times.get(i);
      IO.println(place + ". " + time + " sekunder");

      IO.println("");
    }
  }

  public void createTrainingResult() {
    int memberID = Integer.parseInt(IO.readln("Indtast medlemmets nummer: "));
    MemberCompetitive training = club.findCompetitiveMember(memberID);
    if (training != null) {
      SwimDisciplin selectedDisciplin = selectSwimDisciplin();
      double time = Double.parseDouble(IO.readln("Indtast gennemført tid(sekunder): "));
      LocalDate date = LocalDate.parse(IO.readln("Indtast datoen for konkurrencen(YYYY-MM-DD): "));
      TrainingResult result = new TrainingResult(selectedDisciplin, time, date);
      training.addTrainingResult(result);
      saveCompetitionResults();
    } else {
      IO.println("Ingen medlemmer med det medlemsnummer.");
    }
  }

  public void showTrainingResultTop5s() {
    int memberID = Integer.parseInt(IO.readln("Indtast medlemmets nummer: "));
    MemberCompetitive trainingMedlem = club.findCompetitiveMember(memberID);

    if (trainingMedlem == null) {
      IO.println("Ingen medlem med det medlemsnummer.");
      return;
    }
    TrainingResultTop5 top5 = new TrainingResultTop5();

    IO.println("");
    IO.println("Top 5 for " + trainingMedlem.getName());
    IO.println("");

    for (SwimDisciplin disciplin : SwimDisciplin.values()) {
      ArrayList<Double> times = top5.getTimes(trainingMedlem, disciplin);
      ArrayList<Double> best = top5.getTop5(times);
      printTrainingTop5(disciplin, best);
    }
  }

  public void printTrainingTop5(SwimDisciplin disciplin, ArrayList<Double> times) {
    IO.println("Top 5 i Træning " + disciplin);

    if (times.isEmpty()) {
      IO.println("Ingen resultater endnu");
    }

    for (int i = 0; i < times.size(); i++) {
      int place = i + 1;
      double time = times.get(i);
      IO.println(place + ". " + time + " sekunder");

      IO.println("");
    }
  }
  }


