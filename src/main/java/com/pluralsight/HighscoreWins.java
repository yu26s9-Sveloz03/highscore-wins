package com.pluralsight;

import java.util.Scanner;

public class HighscoreWins {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        //user input
        String fullScore;

        //info to gather
        String homeTeam;
        String awayTeam;
        int homeScore;
        int awayScore;
        String winner;

        System.out.print("Please enter a game score: " );
        fullScore = scanner.nextLine().trim();

        //format:       Home:Visitor|21:9

        String[] breakdown = fullScore.split(":");
        homeTeam = breakdown[0];
        String[] middleBreakdown = breakdown[1].split("\\|");
        awayTeam = middleBreakdown[0];
        homeScore = Integer.parseInt(middleBreakdown[1]);
        awayScore = Integer.parseInt(breakdown[2]);

        if (homeScore > awayScore){
            winner = homeTeam;
        } else if (awayScore > homeScore){
            winner = awayTeam;
        } else {
            winner = "Tie!";
        }
        System.out.printf("Winner: %s", winner);
    }
}
