import java.io.IOException;
import java.nio.file.Path;
import java.text.Collator;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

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
            int choice = readInt("Vælg et nummer fra menuen: ");

            switch (choice) {
                case 1 -> chairmanLogin();
                case 2 -> trainerLogin();
                case 3 -> tellerLogin();
                case 4 -> managementLogin();
                case 0 -> running = false;
                default -> IO.println("Ugyldigt valg. Indtast rigtig mulighed");
            }
        }
    }

    public void showMenu() {
        IO.println("---------------------------");
        IO.println("Vælg en menu: ");
        IO.println("1. Formand menu");
        IO.println("2. Træner menu");
        IO.println("3. Kasserer menu");
        IO.println("4. Ledelse menu");
        IO.println("0. Afslut");
        IO.println("---------------------------");
    }

    public void chairmanLogin() {
        IO.println("---------------------------");
        String username = IO.readln("Username: ");
        String password = IO.readln("Password: ");
        if (loginManager.loginChairman(username, password)) {
            boolean loggedIn = true;
            while (loggedIn) {
                IO.println("1. Almindeligt medlem");
                IO.println("2. Konkurrencesvømmer");
                IO.println("3. Fjern et medlem");
                IO.println("0. Log ud");
                int choice = readInt("Vælg en handling fra menuen: ");
                switch (choice) {
                    case 1 -> createRegularMember();
                    case 2 -> createCompetitionMember();
                    case 3 -> removeMember();
                    case 0 -> loggedIn = false;
                    default -> IO.println("Vælg et gyldigt tal fra menuen");
                }
            }
        } else {
            IO.println("Forkert brugernavn eller kodeord");
        }
    }

    public void tellerLogin() {
        IO.println("---------------------------");
        String username = IO.readln("Username: ");
        String password = IO.readln("Password: ");
        if (loginManager.loginTeller(username, password)) {
            boolean loggedIn = true;
            while (loggedIn) {
                IO.println("1. Betalte medlemmer");
                IO.println("2. Medlemmer i restance");
                IO.println("3. Forventet kontigent");
                IO.println("4. Registrer betaling");
                IO.println("0. Log ud");
                int choice = readInt("Vælg oversigt: ");
                switch (choice) {
                    case 1 -> showPaidMembers();
                    case 2 -> showUnPaidMembers();
                    case 3 -> showExpectedFee();
                    case 4 -> registerPayment();
                    case 0 -> loggedIn = false;
                    default -> IO.println("Ugyldigt valg");
                }
            }
        } else {
            IO.println("Forkert brugernavn eller kodeord");
        }
    }

    public int getAvailableMemberID() {
        while (true) {
            int memberID = readInt("Indtast medlemsnummer: ");
            if (memberID < 1) {
                IO.println("Medlemsnummeret skal være større end 0");
                continue;
            }
            if (club.memberIdExists(memberID)) {
                IO.println("Medlemsnummeret eksisterer allerede, prøv igen.");
                continue;
            }
            return memberID;
        }
    }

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
        IO.println("Betalte medlemmer: ");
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
            statusChoice = readInt("Tast gyldigt input");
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
        LocalDate dateOfBirth = readDate("Indtast medlemmets fødselsdato (YYYY-MM-DD): ");
        club.addMember(new MemberCompetitive(memberID, name, dateOfBirth));
        saveMembers();
    }

    public void removeMember() {
        int memberID = readInt("Tast ID'et på medlemmet der skal fjernes: ");
        club.removeMember(memberID);
        saveMembers();
    }

    public void trainerLogin() {
        IO.println("---------------------------");
        String username = IO.readln("Username: ");
        String password = IO.readln("Password: ");
        if (loginManager.loginTrainer(username, password)) {
            boolean loggedIn = true;
            while (loggedIn) {
                IO.println("---------------------------");
                IO.println("1. Tilføj konkurrence resultat ");
                IO.println("2. Tilføj træning resultat ");
                IO.println("3. Få konkurrence top 5 pr. disciplin ");
                IO.println("4. Få trænings top 5 pr. disciplin ");
                IO.println("5. Søg efter et medlems resultater ");
                IO.println("6. Find alle Junior eller alle Seniors ");
                IO.println("7. Top 5 træningstider - Junior og Senior konkurrencehold");
                IO.println("0. Log ud ");
                int choice = readInt("Vælg 1, 2, 3, 4, 5, 6, 7 eller 0: ");
                switch (choice) {
                    case 1 -> createCompetitionResult();
                    case 2 -> createTrainingResult();
                    case 3 -> showCompetitionTop5s();
                    case 4 -> showTrainingResultTop5s();
                    case 5 -> searchMemberResults();
                    case 6 -> showTeams();
                    case 7 -> showTop5Teams();
                    case 0 -> loggedIn = false;
                }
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
        int disciplinChoice = readInt("Vælg en disciplin: ");
        while (disciplinChoice < 1 || disciplinChoice > disciplinList.length) {
            disciplinChoice = readInt("Indtast gyldigt tal fra menuen: ");
        }
        return disciplinList[disciplinChoice - 1];
    }

    public void showCompetitionTop5s() {
        int memberID = readInt("Indtast medlemmets nummer: ");
        MemberCompetitive competitionMember = club.findCompetitiveMember(memberID);

        if (competitionMember == null) {
            IO.println("Ingen konkurrencesvømmer med det medlemsnummer.");
            return;
        }

        CompetitionResultTop5 top5 = new CompetitionResultTop5();

        IO.println("");
        IO.println("Top 5 for " + competitionMember.getName());
        IO.println("---------------------------");
        IO.println("");

        for (SwimDisciplin disciplin : SwimDisciplin.values()) {
            ArrayList<Double> times = top5.getTimes(competitionMember, disciplin);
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
        }
        IO.println("");
        IO.println("---------------------------");
    }

    public void showTrainingResultTop5s() {
        int memberID = readInt("Indtast medlemmets nummer: ");
        Member trainingMember = club.findMember(memberID);

        if (trainingMember == null) {
            IO.println("Ingen medlem med det medlemsnummer.");
            return;
        }
        TrainingResultTop5 top5 = new TrainingResultTop5();

        IO.println("");
        IO.println("Top 5 for " + trainingMember.getName());
        IO.println("---------------------------");
        IO.println("");

        for (SwimDisciplin disciplin : SwimDisciplin.values()) {
            ArrayList<Double> times = top5.getTimes(trainingMember, disciplin);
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
        }
        IO.println("");
        IO.println("---------------------------");
    }

    public void searchMemberResults() {
        int memberID = readInt("Indtast medlemmets nummer: ");
        Member member = club.findMember(memberID);

        if (member == null) {
            IO.println("Ingen konkurrencesvømmer med dette medlemsnummer.");
            return;
        }

        IO.println("");
        IO.println("Resultater for: " + member.getName());
        IO.println("Medlemsnummer: " + member.getMemberID());
        IO.println("");

        if (member instanceof MemberCompetitive competitive) {
            IO.println("--- Konkurrence resultater ---");
            if (competitive.getCompetitionResults().isEmpty()) {
                IO.println("Ingen konkurrenceresultater registreret.");
            } else {
                for (CompetitionResult result : competitive.getCompetitionResults()) {
                    IO.println("Disciplin: " + result.getDisciplin());
                    IO.println("Stævne: " + result.getCompetition());
                    IO.println("Placering: " + result.getPlacement());
                    IO.println("Tid: " + result.getTime() + " sekunder");
                    IO.println("Dato: " + result.getDate());
                    IO.println("---------------------------");
                }
            }
            IO.println("");
        }
        IO.println("===== TRÆNINGSRESULTATER =====");

        if (member.getTrainingResults().isEmpty()) {
            IO.println("Ingen træningsresultater registreret.");
        } else {
            for (TrainingResult result : member.getTrainingResults()) {
                IO.println("Disciplin: " + result.getDisciplin());
                IO.println("Tid: " + result.getTime());
                IO.println("Dato: " + result.getDate());
                IO.println("--------------------------");
            }
        }
        IO.println("");
    }

    public void createCompetitionResult() {
        int memberID = readInt("Indtast medlemmets nummer: ");
        MemberCompetitive competitive = club.findCompetitiveMember(memberID);
        if (competitive != null) {
            SwimDisciplin selectedDisciplin = selectSwimDisciplin();
            String competition = IO.readln("Indtast stævne: ");
            int placement = readInt("Indtast placering i konkurrencen: ");
            double time = readDouble("Indtast gennemført tid(sekunder): ");
            LocalDate date = readDate("Indtast datoen for konkurrencen(YYYY-MM-DD): ");
            CompetitionResult result = new CompetitionResult(selectedDisciplin, competition, placement, time, date);
            competitive.addCompetitionResult(result);
            saveCompetitionResults();
        } else {
            IO.println("Ingen medlemmer med det medlemsnummer.");
        }
    }

    public void createTrainingResult() {
        int memberID = readInt("Indtast medlemmets nummer: ");
        Member competitive = club.findMember(memberID);
        if (competitive != null) {
            SwimDisciplin selectedDisciplin = selectSwimDisciplin();
            double time = readDouble("Indtast gennemført tid(sekunder): ");
            LocalDate date = readDate("Indtast datoen for træningen(YYYY-MM-DD): ");
            TrainingResult result = new TrainingResult(selectedDisciplin, time, date);
            competitive.addTrainingResult(result);
            saveTrainingResults();
        } else {
            IO.println("Ingen medlemmer med det medlemsnummer.");
        }
    }

    private int readInt(String message) {
        while (true) {
            try {
                return Integer.parseInt(IO.readln(message));
            } catch (NumberFormatException e) {
                IO.println("Tast et gyldigt heltal");
            }
        }
    }

    private double readDouble(String message) {
        while (true) {
            try {
                return Double.parseDouble(IO.readln(message));
            } catch (NumberFormatException e) {
                IO.println("Tast et gyldigt resultat");
            }
        }
    }

    private LocalDate readDate(String message) {
        while (true) {
            try {
                return LocalDate.parse(IO.readln(message));
            } catch (DateTimeParseException e) {
                IO.println("Tast en gyldig dato");
            }
        }
    }

    public void showTeams() {
        IO.println("1. Alle junior (under 18år)");
        IO.println("2. Alle senior (over 18år)");
        int inputAge = readInt("Vælg enten Junior eller Senior: ");
        while (inputAge != 1 && inputAge != 2) {
            inputAge = readInt("Tast 1 eller 2");
        }
        IO.println("");
        if (inputAge == 1) {
            IO.println("Alle Juniorer i svømmeklubben");
            printTeam(club.getAllJuniors());
        } else {
            IO.println(" Alle Seniorer i svømmeklubben");
            printTeam(club.getAllSeniors());
        }
    }

    public void printTeam(List<Member> team) {
        if (team.isEmpty()) {
            IO.println("Ingen på dette hold - du har slettet alle medlemmerne");
            return;
        }
            List<Member> sorted = new ArrayList<>(team);
            Collator danish = Collator.getInstance(Locale.of("da", "DK"));
        sorted.sort(Comparator.comparing(Member::getName, danish));
        for (Member member : sorted) {
            String type = (member instanceof MemberCompetitive) ? "Konkurrence" : "Motionist";
            IO.println(member.getMemberID() + " - " + member.getName() + " (" + member.calculateAge(member.getDateOfBirth()) + " år, " + type + ")");
        }
        IO.println("");
    }

    public void managementLogin() {
        IO.println("---------------------------");
        String username = IO.readln("Username: ");
        String password = IO.readln("Password: ");
        if (loginManager.loginManagement(username, password)) {
            boolean loggedIn = true;
            while (loggedIn) {
                IO.println("1. Medlemsoplysninger");
                IO.println("2. Vis alle medlemmer");
                IO.println("3. Kontigenter");
                IO.println("4. Svømmeresultater");
                IO.println("0. Log ud");
                int choice = readInt("Vælg en handling fra menuen: ");
                switch (choice) {
                    case 1 -> searchMember();
                    case 2 -> showAllMembers();
                    case 3 -> showPaidMembers();
                    case 4 -> showCompetitionTop5s();
                    case 0 -> loggedIn = false;
                    default -> IO.println("Vælg et gyldigt tal fra menuen");
                }
            }
        } else {
            IO.println("Forkert brugernavn eller kodeord");
        }
    }

    public void searchMember() {
        int id = readInt("Indtast medlems ID: ");
        Member member = club.findMember(id);

        if (member == null) {
            IO.println("Intet medlem med det ID");
            return;
        }
        IO.println(member);
    }

    public void showAllMembers() {
        if (club.getMemberSortedByName().isEmpty()) {
            IO.println("Der er ingen medlemmer");
            return;
        }
        for (Member member : club.getMembers()) {
            IO.println(member);
        }
    }

    public void showTop5Teams() {
        IO.println("");
        IO.println("Toppen af Juniorer ");
        printTop5Teams(club.getJuniorTeam());

        IO.println("");
        IO.println("Toppen af Seniorer ");
        printTop5Teams(club.getSeniorTeam());
    }

    public void printTop5Teams(List<MemberCompetitive> team) {
        ArrayList<BestTime> bestTime = null;
        for (SwimDisciplin disciplin : SwimDisciplin.values()) {
            IO.println("");
            IO.println("De bedste i " + disciplin);
            IO.println("");

            bestTime = getBestTime(team, disciplin);
            bestTime.sort((a, b) -> Double.compare(a.getTime(), b.getTime()));

            if (bestTime.isEmpty()) {
                IO.println("Ingen resultater endnu");
            }

            for (int i = 0; i < bestTime.size() && i < 5; i++) {
                BestTime entry = bestTime.get(i);
                IO.println((i + 1) + ", " + entry.getPerson().getName() + " - " + entry.getTime() + " sekunder");
            }
            IO.println("---------------------------");
        }
    }

    public ArrayList<BestTime> getBestTime(List<MemberCompetitive> team, SwimDisciplin disciplin) {
        ArrayList<BestTime> bestTime = new ArrayList<>();

        for (MemberCompetitive person : team) {
            boolean foundTime = false;
            double best = 0;

            for (CompetitionResult result : person.getCompetitionResults()) {
                if (result.getDisciplin() == disciplin) {
                    if (!foundTime || result.getTime() < best) {
                        best = result.getTime();
                        foundTime = true;
                    }
                }
            }
            if (foundTime) {
                bestTime.add(new BestTime(person, best));
            }
        }
        return bestTime;
    }
}



