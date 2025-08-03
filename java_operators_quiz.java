// JavaOperatorsQuiz.java

import java.util.Scanner;

public class JavaOperatorsQuiz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] questions = {
            "1. What is the result of 3 + 2 * 2?",
            "2. Which operator is used for comparison in Java?",
            "3. What is the result of 10 % 3?",
            "4. What is the result of 4 / 2?",
            "5. What is the result of 5 == 5?",
            "6. Which operator is used to increment a value by 1?",
            "7. What does the && operator represent?",
            "8. What does the || operator represent?",
            "9. What is the result of !true?",
            "10. What is the result of 5 != 4?",
            "11. Which operator is used for division in Java?",
            "12. What is the result of: true && false?",
            "13. What does the '%' operator do?",
            "14. What is the result of: 5 > 2 || 3 < 1?",
            "15. What will this output: int a = 4; System.out.println(--a);",
            "16. Which operator is used for assignment?",
            "17. What is the output: System.out.println(true || false);",
            "18. What does '++' do to a variable?",
            "19. Which is a ternary operator in Java?",
            "20. What will this output: System.out.println(5 >= 5);",
            "21. What is the result of 7 % 4?",
            "22. What is the result of 5 + 2 * 3?",
            "23. What does the '!=' operator check?",
            "24. Which operator represents logical AND?",
            "25. What does 'a += 3' mean?",
            "26. Which operator decreases a value by 1?",
            "27. What does '||' evaluate to when both sides are false?",
            "28. What does the expression 4 <= 4 return?",
            "29. What is the precedence of '*' compared to '+'?",
            "30. What is the result of 9 / 2?",
            "31. What does '==' check for in Java?",
            "32. What is the result of 6 % 2?",
            "33. What does 'a *= 2' mean?",
            "34. What is the output of !(5 < 10)?",
            "35. What is the output of 3 + 4 * 2?",
            "36. What does 'a--' do?",
            "37. What does '!=' mean?",
            "38. What is the output of true && true?",
            "39. What is the result of 8 / 4 + 2?",
            "40. What is the result of 3 < 2 || 4 > 1?",
            "41. What is the result of 2 * 3 + 4?",
            "42. What is the result of 10 % 4?",
            "43. What is the output of false || true?",
            "44. What is the output of true && false || true?",
            "45. What does 'a /= 2' mean?",
            "46. What does '++a' do?",
            "47. What is the result of 4 >= 5?",
            "48. What does 'a -= 2' do?",
            "49. What is the output of !(false)?",
            "50. What is the result of 10 / 3?"
        };

        String[][] choices = {
            {"a) 10", "b) 7", "c) 8", "d) 6"},
            {"a) =", "b) ==", "c) :=", "d) equals"},
            {"a) 0", "b) 1", "c) 2", "d) 3"},
            {"a) 1", "b) 2", "c) 3", "d) 4"},
            {"a) true", "b) false", "c) 0", "d) 1"},
            {"a) ++", "b) +=", "c) +", "d) ^"},
            {"a) OR", "b) AND", "c) NOT", "d) XOR"},
            {"a) OR", "b) AND", "c) NOT", "d) NOR"},
            {"a) false", "b) true", "c) 0", "d) Error"},
            {"a) false", "b) true", "c) 1", "d) 0"},
            {"a) /", "b) //", "c) divide", "d) /"},
            {"a) false", "b) true", "c) Error", "d) null"},
            {"a) Power", "b) Addition", "c) Modulus (remainder)", "d) Assignment"},
            {"a) true", "b) false", "c) Error", "d) null"},
            {"a) 5", "b) 4", "c) 3", "d) Error"},
            {"a) =", "b) ==", "c) :=", "d) =>"},
            {"a) false", "b) true", "c) Error", "d) null"},
            {"a) Decreases it by 1", "b) Sets it to 0", "c) Increases it by 1", "d) Multiplies by 2"},
            {"a) ? :", "b) &&", "c) <>", "d) !="},
            {"a) false", "b) true", "c) 5", "d) Error"},
            {"a) 2", "b) 1", "c) 3", "d) 0"},
            {"a) 11", "b) 10", "c) 5", "d) 7"},
            {"a) It checks equality", "b) It checks inequality", "c) It checks type", "d) It assigns value"},
            {"a) &&", "b) ||", "c) !", "d) =="},
            {"a) Adds 3 to a", "b) Sets a to 3", "c) Multiplies a by 3", "d) Subtracts 3 from a"},
            {"a) ++", "b) --", "c) -=", "d) **"},
            {"a) true", "b) false", "c) null", "d) 0"},
            {"a) true", "b) false", "c) Error", "d) null"},
            {"a) * has higher precedence", "b) + has higher precedence", "c) Both equal", "d) Depends"},
            {"a) 4.5", "b) 4", "c) 5", "d) 3"},
            {"a) Checks memory location", "b) Checks equality", "c) Checks inequality", "d) Assigns value"},
            {"a) 0", "b) 2", "c) 3", "d) 1"},
            {"a) Multiplies a by 2", "b) Sets a to 2", "c) Divides a by 2", "d) Adds 2 to a"},
            {"a) true", "b) false", "c) Error", "d) null"},
            {"a) 11", "b) 14", "c) 10", "d) 15"},
            {"a) Increases a after use", "b) Decreases a after use", "c) Sets a to 0", "d) Multiplies a by 2"},
            {"a) Equals", "b) Not equals", "c) Greater than", "d) Less than"},
            {"a) true", "b) false", "c) null", "d) Error"},
            {"a) 4", "b) 6", "c) 3", "d) 5"},
            {"a) true", "b) false", "c) Error", "d) null"},
            {"a) 10", "b) 8", "c) 7", "d) 6"},
            {"a) 2", "b) 4", "c) 1", "d) 3"},
            {"a) true", "b) false", "c) null", "d) Error"},
            {"a) true", "b) false", "c) Error", "d) null"},
            {"a) Divide a by 2", "b) Multiply a by 2", "c) Set a to 2", "d) Add 2 to a"},
            {"a) Increments before use", "b) Increments after use", "c) Sets to zero", "d) Subtracts one"},
            {"a) true", "b) false", "c) null", "d) Error"},
            {"a) Subtracts 2 from a", "b) Sets a to 2", "c) Adds 2 to a", "d) Multiplies a by 2"},
            {"a) true", "b) false", "c) null", "d) Error"},
            {"a) 3.33", "b) 3", "c) 4", "d) 2"}
        };

        char[] answers = {
            'b', 'b', 'c', 'b', 'a', 'a', 'b', 'a', 'a', 'b',
            'a', 'b', 'c', 'a', 'c', 'a', 'b', 'c', 'a', 'b',
            'b', 'a', 'b', 'a', 'a', 'b', 'b', 'a', 'a', 'b',
            'b', 'b', 'a', 'a', 'b', 'b', 'b', 'a', 'b', 'a',
            'c', 'b', 'a', 'a', 'a', 'a', 'b', 'a', 'a', 'b'
        };

        int score = 0;

        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);
            for (String choice : choices[i]) {
                System.out.println("   " + choice);
            }
            System.out.print("Your answer: ");
            char userAnswer = scanner.next().toLowerCase().charAt(0);
            if (userAnswer == answers[i]) {
                score++;
            }
            System.out.println();
        }

        System.out.println("\nFinal Score: " + score + "/" + questions.length);
    }
}
