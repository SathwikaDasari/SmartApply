import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RobotHands {
    public static void main(String[] args) {
        // 1. Wake up the robot
        WebDriver driver = new ChromeDriver();

        try {
            // 2. Go to the "Job Site" (The Practice Page)
            driver.get("https://the-internet.herokuapp.com/upload");

            // 3. The "Smart" part - check if we are on the right page
            String title = driver.getTitle();
            if (title.contains("The Internet")) {
                System.out.println("Robot says: I am in the right place!");

                // 4. THE ACTION: Upload the Resume
                // NOTE: Change the path below to a real file on your computer!
                WebElement uploadBox = driver.findElement(By.id("file-upload"));
                uploadBox.sendKeys("E:\\Downloads\\Sathwika_Resume.pdf");

                // 5. THE SUBMIT: Click the button
                driver.findElement(By.id("file-submit")).click();

                System.out.println("Robot says: I finished the job!");
            }

        } catch (Exception e) {
            System.out.println("Robot got a boo-boo: " + e.getMessage());
        }
    }
}