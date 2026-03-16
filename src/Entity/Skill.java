package Entity;
import java.util.Scanner;

public class Skill {
    private String skillName;
    private String proficiency;

    public static final String BEGINNER = "BEGINNER";
    public static final String INTERMEDIATE = "INTERMEDIATE";
    public static final String EXPERT = "EXPERT";


    public Skill(String skillName, String proficiency) {
        this.skillName = skillName;
        this.proficiency = proficiency;
    }

    public String getSkillName() {
        return skillName;
    }

    public String getProficiency() {
        return proficiency;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public void setProficiency(String proficiency) {
        this.proficiency = proficiency;
    }

    public static Skill createSkillFromInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter skill name: ");
        String skillName = scanner.nextLine();
        
        System.out.println("Select proficiency level:");
        System.out.println("1. BEGINNER");
        System.out.println("2. INTERMEDIATE");
        System.out.println("3. EXPERT");
        System.out.print("Enter your choice (1-3): ");
        
        int proficiencyInput;
        do {
            try {
                proficiencyInput = Integer.parseInt(scanner.nextLine());
                if (proficiencyInput >= 1 && proficiencyInput <= 3) {
                    break;
                }
                System.out.print("Please enter a number between 1-3: ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number between 1-3: ");
            }
        } while (true);
        
        String proficiencyLevel;
        switch(proficiencyInput) {
            case 1: proficiencyLevel = Skill.BEGINNER; break;
            case 2: proficiencyLevel = Skill.INTERMEDIATE; break;
            case 3: proficiencyLevel = Skill.EXPERT; break;
            default: proficiencyLevel = Skill.BEGINNER;
        }
        
        return new Skill(skillName, proficiencyLevel);
    }

    @Override
    public String toString() {
        return skillName + " (" + proficiency + ")";
    }
}