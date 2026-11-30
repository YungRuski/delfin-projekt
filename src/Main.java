void main() {
    Club club = new Club();
    ClubMapper mapper = new ClubMapper();
    ClubSaver saver = new ClubSaver(mapper);
    ClubLoader loader = new ClubLoader(mapper);
    LoginManager loginManager = new LoginManager();
    UserInterface userInterface = new UserInterface(club, saver, loginManager);

    Path path = Path.of("data/members.csv");
    try {
        List<Member> loadedMembers = loader.loadMembers(path);
        for (Member member : loadedMembers) {
            club.addMember(member);
        }
        loader.loadCompetitionResults(Path.of("data/competitionResults.csv"), club);
        loader.loadTrainingResults(Path.of("data/trainingResults.csv"), club);
    } catch (IOException e) {
        IO.println("Der skete en fejl: " + e.getLocalizedMessage());
    }

    try {
        loader.loadTrainingResults(Path.of("data/trainingResults.csv"), club);
    } catch (IOException e) {
        IO.println("Der skete en fejl: " + e.getLocalizedMessage());
    }
    userInterface.run();
}