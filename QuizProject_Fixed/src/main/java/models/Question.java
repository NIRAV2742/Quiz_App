package models;

public class Question {
    private String quizTitle;      // which quiz this question belongs to
    private String questionText;
    private String optionA, optionB, optionC, optionD;
    private String correctAnswer;

    // NEW constructor with quizTitle
    public Question(String quizTitle, String questionText,
                    String optionA, String optionB, String optionC, String optionD,
                    String correctAnswer) {
        this.quizTitle    = quizTitle;
        this.questionText = questionText;
        this.optionA      = optionA;
        this.optionB      = optionB;
        this.optionC      = optionC;
        this.optionD      = optionD;
        this.correctAnswer = correctAnswer;
    }

    // Old constructor kept for compatibility (quizTitle = "")
    public Question(String questionText,
                    String optionA, String optionB, String optionC, String optionD,
                    String correctAnswer) {
        this("", questionText, optionA, optionB, optionC, optionD, correctAnswer);
    }

    public String getQuizTitle()     { return quizTitle;    }
    public String getQuestionText()  { return questionText; }
    public String getOptionA()       { return optionA;      }
    public String getOptionB()       { return optionB;      }
    public String getOptionC()       { return optionC;      }
    public String getOptionD()       { return optionD;      }
    public String getCorrectAnswer() { return correctAnswer;}

    public void setQuizTitle(String quizTitle)         { this.quizTitle = quizTitle;       }
    public void setQuestionText(String questionText)   { this.questionText = questionText; }
    public void setOptionA(String optionA)             { this.optionA = optionA;           }
    public void setOptionB(String optionB)             { this.optionB = optionB;           }
    public void setOptionC(String optionC)             { this.optionC = optionC;           }
    public void setOptionD(String optionD)             { this.optionD = optionD;           }
    public void setCorrectAnswer(String correctAnswer) { this.correctAnswer = correctAnswer;}
}
