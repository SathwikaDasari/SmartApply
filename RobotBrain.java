public class RobotBrain {
    public static boolean doILikeThisJob(String jobDescription) {
        // These are the words the robot looks for
        String[] mySkills = {"Java", "Python", "Coding"};

        for (String skill : mySkills) {
            if (jobDescription.contains(skill)) {
                return true; // "Yes! I know this skill!"
            }
        }
        return false; // "No, I don't see my skills here."
    }
}
