public class JobMatchLogic {
    public static boolean isThisJobForMe(String jobDescription) {
        // These are your "Keywords"
        String[] mySkills = {"Java", "Selenium", "SQL"};

        for (String skill : mySkills) {
            if (jobDescription.contains(skill)) {
                return true; // Match found!
            }
        }
        return false; // No match
    }
}