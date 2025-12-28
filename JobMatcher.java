public class JobMatcher {
    public boolean shouldIApply(String jobText, String[] skills) {
        for (String skill : skills) {
            // If the job description has any of my skills, return TRUE
            if (jobText.toLowerCase().contains(skill.toLowerCase())) {
                return true;
            }
        }
        return false;
    }
}
