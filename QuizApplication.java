import java.util.ArrayList;
import java.util.Scanner;

public class QuizApplication {

    // Question Class
    static class Question {
        private String question;
        private String[] options;
        private int correctAnswer;

        public Question(String question, String[] options, int correctAnswer) {
            this.question = question;
            this.options = options;
            this.correctAnswer = correctAnswer;
        }

        public String getQuestion() {
            return question;
        }

        public String[] getOptions() {
            return options;
        }

        public int getCorrectAnswer() {
            return correctAnswer;
        }
    }

    // Player Class
    static class Player {
        private String name;
        private int score;

        public Player(String name) {
            this.name = name;
            this.score = 0;
        }

        public void increaseScore() {
            score++;
        }

        public int getScore() {
            return score;
        }

        public String getName() {
            return name;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Question> questions = new ArrayList<>();

        // Adding Questions
        questions.add(new Question(
                "What is the size of int in Java?",
                new String[]{"2 Bytes", "4 Bytes", "8 Bytes", "16 Bytes"},
                2));

        questions.add(new Question(
                "Which OOP concept allows code reuse?",
                new String[]{"Encapsulation", "Polymorphism", "Inheritance", "Abstraction"},
                3));

        questions.add(new Question(
                "Which keyword is used to inherit a class?",
                new String[]{"implements", "extends", "inherit", "super"},
                2));

        questions.add(new Question(
                "Which collection stores dynamic data in Java?",
                new String[]{"Array", "ArrayList", "String", "Scanner"},
                2));

        questions.add(new Question(
                "Which method is the entry point of a Java program?",
                new String[]{"start()", "run()", "main()", "init()"},
                3));

        System.out.println("==================================");
        System.out.println("     WELCOME TO JAVA QUIZ APP");
        System.out.println("==================================");

        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();

        Player player = new Player(name);

        // Quiz Starts
        for (int i = 0; i < questions.size(); i++) {

            Question q = questions.get(i);

            System.out.println("\n----------------------------------");
            System.out.println("Question " + (i + 1) + " of " + questions.size());
            System.out.println(q.getQuestion());

            String[] options = q.getOptions();

            for (int j = 0; j < options.length; j++) {
                System.out.println((j + 1) + ". " + options[j]);
            }

            int answer;

            while (true) {
                try {
                    System.out.print("Enter your answer (1-4): ");
                    answer = Integer.parseInt(sc.nextLine());

                    if (answer < 1 || answer > 4) {
                        System.out.println("Please enter a number between 1 and 4.");
                        continue;
                    }
                    break;

                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Enter numbers only.");
                }
            }

            if (answer == q.getCorrectAnswer()) {
                System.out.println("Wow.... Correct Answer!");
                player.increaseScore();
            } else {
                System.out.println("Ooops... Wrong Answer!");
                System.out.println("Correct Answer: Option "
                        + q.getCorrectAnswer()
                        + " - "
                        + q.getOptions()[q.getCorrectAnswer() - 1]);
            }
        }

        // Result Section
        int score = player.getScore();
        int totalQuestions = questions.size();
        double percentage = (double) score / totalQuestions * 100;

        String grade;

        if (percentage >= 90) {
            grade = "A+";
        } else if (percentage >= 75) {
            grade = "A";
        } else if (percentage >= 60) {
            grade = "B";
        } else if (percentage >= 40) {
            grade = "C";
        } else {
            grade = "Fail";
        }

        System.out.println("\n==================================");
        System.out.println("            QUIZ RESULT");
        System.out.println("==================================");
        System.out.println("Player Name : " + player.getName());
        System.out.println("Score       : " + score + "/" + totalQuestions);
        System.out.printf("Percentage  : %.2f%%\n", percentage);
        System.out.println("Grade       : " + grade);

        if (percentage >= 75) {
            System.out.println("Excellent Performance!");
        } else if (percentage >= 50) {
            System.out.println("Good Job! Keep Practicing.");
        } else {
            System.out.println("Keep Learning and Try Again!");
        }

        System.out.println("==================================");
        System.out.println("Thank you for playing the quiz!");
        System.out.println("==================================");

        sc.close();
    }
}