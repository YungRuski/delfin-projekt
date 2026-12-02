public class LoginManager {
    private final String chairmanUsername = "formand";
    private final String chairmanPassword = "formand123";
    private final String trainerUsername = "toast";
    private final String trainerPassword = "toast123";
    private final String kassererUsername = "Banan";
    private final String kassererPassword = "Banan123";
    private final String ledelseUsername = "IownU";
    private final String ledelsePassword = "Muhaha";

    public boolean loginChairman(String username, String password) {
        return username.equals(chairmanUsername) && password.equals(chairmanPassword);
    }

    public boolean loginTrainer(String username, String password) {
        return username.equals(trainerUsername) && password.equals(trainerPassword);
    }

    public  boolean loginKasserer(String username, String password){
        return username.equals(kassererUsername) && password.equals(kassererPassword);
    }
    public boolean loginLedelse(String username, String password){
        return username.equals(ledelseUsername) && password.equals(ledelsePassword);
    }
}
