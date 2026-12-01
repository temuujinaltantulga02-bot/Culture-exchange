/
//The culture exchange tool is meant to find an action, environment, and issue within the users input. Then print out advice for the issue.
//My general approach with the code is to incorporate the coding I learned from CS180. As not only will it be more familiar with my current stage of coding, it allows
//for me to practice my coding for future projects. Obviously with text files, the class BufferedReader will be needed so that is where import java.io.* is brought in.
//I know that I am meant to use a loop so that the user can ask for multiple responses. Then if statements to test for cases.
//
import java.io.*;

import java.io.BufferedReader;

import java.io.IOException;

public class cultureExchange {

    //
    //The count method is meant to return the size or number of lines within each text file. Using this rather than a preset number means whenever I update the text files
    //for a broader range then the java code can take into account for that update without me touching the code within the future. This is done by BufferedReader reading 
    //the given file.
    //
    int count(String fileName) {
        int x = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line = br.readLine();
            while (line != null) {
                x++;
                line = br.readLine();
            }
        } catch (IOException e) {
        //These catches are empty because the program is meant to be ran within the folder so there should never be a situation where an error of file reading happens.
        }
        return x;
    }
    //
    //The readLines method reads and saves the values of each line in the different text files. This is setup similar to count to be scalable for future updates, as 
    //the current state of the program has shortcomings and a larger data set will allow for more answers to a larger array of issues.
    //
    String[] readLines(String fileName) {
        String[] lines = new String[count(fileName)];
        int x = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line = br.readLine();
            while (line != null) {
                lines[x] = line;
                x++;
                line = br.readLine();
            }
        } catch (IOException e) {

        }
        return lines;
    }
    //
    //Similar to the class's name, main is where the main meat and bones of the program is. That is why having this part of the program be the one to handle the saving
    //and reading of the text files is logical. As well keeping them outside of the loop helps with keeping the code organized and streamlined. Although for some a 
    //program talking to them and greeting them is weird, many more find comfort from the simple greetings. Adding a way to kill the code to what the code is outputting
    //gives the end user a sense of power and control so they are not afraid of using the code.
    //
    void main() {
        String[][] keyWordFiles = {
            readLines("actions.txt"),
            readLines("environments.txt"),
            readLines("issues.txt")
        };
        String[] responses = readLines("responses.txt");

        IO.println("Welcome to the Culture Translator tool.");
        while (true) {
            String input = IO.readln("What issue are you facing? (type help for a guide, quit to exit)\n");
            if (input == null || input.equals("quit")) {
                break;
            }
            if (input.equals("help")) {
                IO.println(helpText(keyWordFiles, responses) + "\n");
            } else {
                IO.println(magicTime(input, keyWordFiles, responses) + "\n");
            }
        }
        IO.println("Goodbye.");
    }
    //
    //keyWord method is meant to scan through the input sentence to check if any of the words match those within the text files. There are many different ways people 
    //type and possibly frame their issue; in past, present, or future tense. That is why I thought about using startsWith here rather than flooding the text files 
    //with the base word and all possible add-ons like "s", "ing", "er", and etc. The trade off for a compact data set different spellings of words, like "give and giving"
    //wont match.
    //
    String keyWord(String[] words, String[] keywords) {
        for (String keyword : keywords) {
            String lower = keyword.toLowerCase();
            for (String word : words) {
                if (word.startsWith(lower)) {
                    return lower;
                }
            }
        }
        return null;
    }
    //
    //The magicTime method is where the finer things of the program are executed. It first sets up the parameters or data it needs from the main method to run its method.
    //Then we put words into an array by splitting it with each space within the input. Following that we call the method keyWord and give it its parameters to work.
    //The code will now check whether or not all of the test cases are fulfilled, if any of them fail then the program should return an error message and which cases the
    //input sentence is failing. Finally the code will return an answer by searching through its responses, sadly there is not an answer for every issue. That is a 
    //shortcoming of the code. Other than that the code returns the appropriate response or errors. I also felt that when writing the responses that only
    //the issue matters, action and environment are context that exist to add a level of sophistication to the program so that the final answer is more openly accepted.
    //
    String magicTime(String input, String[][] keyWordFiles, String[] responses) {
        String[] words = input.toLowerCase().split(" ");

        String action = keyWord(words, keyWordFiles[0]);
        String environment = keyWord(words, keyWordFiles[1]);
        String issue = keyWord(words, keyWordFiles[2]);
        if (action == null || environment == null || issue == null) {
            String error = "ERROR: Rephrase your issue.";
            if (action == null) {
                error += "\n  Failed: Specific action";
            }
            if (environment == null) {
                error += "\n  Failed: Specific environment";
            }
            if (issue == null) {
                error += "\n  Failed: Specific issue";
            }
            return error;
        }
        String answer = search(issue, responses);
        if (answer == null) {
            return "No advice written yet for " + issue + ". Contact temuujin.altantulga02@gmail.com for an update or other questions.";
        }
        return answer;
    }
    //
    //The search method is meant to retrieve the answer to the given situation. Within the text file, I wrote it so that the issue keyword is followed by the solution,
    //that is why using substring is fine, as everything following "issue-" is the appropriate answer. Returns null if there is not a match.
    //
    String search(String key, String[] responses) {
        for (String line : responses) {
            if (line.toLowerCase().startsWith(key + "-")) {
                return line.substring(key.length() + 1);
            }
        }
        return null;
    }
    String helpText(String[][] keyWordFiles, String[] responses) {
        return "HOW TO ASK\n"
            + "Write one sentence with an action, a place or event, and an issue.\n"
            + "Example: I will attend a house warming, what gift should I bring?\n"
            + "ISSUES I HAVE ADVICE FOR gift";
    }
}