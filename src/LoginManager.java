public class LoginManager {
    private final String chairmanUsername = "formand";
    private final String chairmanPassword = "formand123";
    private final String trainerUsername = "toast";
    private final String trainerPassword = "toast123";
    private final String tellerUsername = "banan";
    private final String tellerPassword = "banan123";
    private final String managementUsername = "spa";
    private final String managementPassword = "spa123";

    public boolean loginChairman(String username, String password) {
        return username.equals(chairmanUsername) && password.equals(chairmanPassword);
    }

    public boolean loginTrainer(String username, String password) {
        return username.equals(trainerUsername) && password.equals(trainerPassword);
    }

    public  boolean loginTeller(String username, String password){
        return username.equals(tellerUsername) && password.equals(tellerPassword);
    }

    public boolean loginManagement(String username, String password){
        return username.equals(managementUsername) && password.equals(managementPassword);
    }
}
