/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: A grade calculator that reads student scores and config files to compute final grades.
 * Due: 2/5/2026
 * Platform/compiler: Eclipse IDE
 * I pledge that I have completed the programming assignment 
 * independently. I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Derek Castro
 */
package application;
import java.io.*;
import java.util.Scanner;

public class GradeCalculator {

	public static void main(String[] args) throws java.io.IOException{
		
		System.out.println("========================================");
        System.out.println("   CMSC203 Project 1 - Grade Calculator");
        System.out.println("========================================");
        System.out.println();
		
		String courseName = "CMSC203 Computer Science I";
		int gradeCategory = 3;
		int gradeProj = 40;
		int gradeQuiz = 30;
		int gradeExam = 30;
		double finalScore = 0.0;
		double totalCheck = 0.0;
		
		
		boolean defaultCheck = false;
		Scanner configScan = null;
	
		
		File f = new File("grades_input.txt");
		
		if(!f.exists()) {
			System.out.println("Error:'grades_input.txt' not found.");
			System.exit(0);
		}
		
		Scanner inputScan = new Scanner(f);
		
		if(!inputScan.hasNext()) {
			System.out.println("Error: File empty");
			inputScan.close();
			System.exit(0);
		}
		
		File configFile = new File("gradeconfig.txt");
		
		if(configFile.exists()) {
			System.out.println("Loading configuration from gradeconfig.txt ...");
			configScan = new Scanner(configFile);
			
			if(configScan.hasNext()) {
				String line = configScan.nextLine();
				if (!line.trim().isEmpty()) {
					courseName = line;
				}
			}
			if(configScan.hasNextInt()) {
				gradeCategory = configScan.nextInt();
			}
			
			System.out.println("Configuration loaded successfully.\n");
		} else {
			System.out.println("Configuration file not found. Using defaults.");
			defaultCheck = true;
		}
		
		PrintWriter reportFile = new PrintWriter("grades_report.txt");
		System.out.println("Using input file: grades_input.txt");
		System.out.println("Using output file: grades_report.txt\n");
		System.out.println("Reading student scores...\n");
		
		String firstName = "";
		String lastName = "";
		if (inputScan.hasNext()) {
			firstName = inputScan.next();
		}
		if(inputScan.hasNext()) {
			lastName = inputScan.next();
		}
		
		reportFile.println("Grade Summary");
		reportFile.println("Student:" + firstName + " " + lastName);
		reportFile.println("Course:" + courseName);
		reportFile.println("\nCategory Results;");
		
		System.out.println("Student: " + firstName + " " + lastName);
        System.out.println("Course: " + courseName);
        System.out.println("\nCategory Results:");
		
		for(int i = 1; i <= gradeCategory; i++) {
			String configName = "";
			int categoryWeight = 0;
			
			if(defaultCheck) {
				if(i == 1) {
					configName = "Projects";
					categoryWeight = gradeProj;
					
				} else if(i == 2) {
					configName = "Quizzes";
					categoryWeight = gradeQuiz;
				} else {
					configName = "Exams";
					categoryWeight = gradeExam;
				}

			} else {
				if( configScan != null && configScan.hasNext()) {
					configName = configScan.next();
				}
				if(configScan != null && configScan.hasNextInt()) {
					categoryWeight = configScan.nextInt();
				}
				
			}
			
			//scores
			String inputCatName = "";
			int scores = 0;
			if (inputScan.hasNext()) {
				inputCatName = inputScan.next();
			}
            if (inputScan.hasNextInt()) {
            	scores = inputScan.nextInt();
            }
            
            if(!inputCatName.equals(configName)) {
            	System.out.println("Error: Category mismatch!");
            	for(int k = 0; k < scores; k++) {
            		if(inputScan.hasNext()) {
            			inputScan.next();
            		}
            	}
            	continue;
            }
			
            double sum = 0.0;
            for(int j = 0; j < scores; j ++) {
            	double scoreInput = inputScan.nextDouble();
            	sum += scoreInput;
            }
            
            double avg = 0.0;
            if(scores > 0) {
            	avg = sum / scores;
            }
            
            //totals
            double weighted = avg * (categoryWeight / 100.00);
            finalScore += weighted;
            totalCheck += categoryWeight;
            
            System.out.printf("%s (%d%%): average = %.2f%n", inputCatName, categoryWeight, avg);
            reportFile.printf("%s (%d%%): average = %.2f%n", inputCatName, categoryWeight, avg);

	}
		Scanner keyboard = new Scanner(System.in);
		String response = "";
		boolean responseCheck = true;
		
		while(responseCheck) {
			System.out.print("\nApply +/- grading? (Y/N): ");
            response = keyboard.next();
            
            if(response.equalsIgnoreCase("Y") || response.equalsIgnoreCase("N") ) {
            	responseCheck = false;
            } else {
            	System.out.println("Invalid Input.");
            }
		}
		
		System.out.printf("\nOverall numeric average: %.2f%n", finalScore);
        reportFile.printf("\nOverall numeric average: %.2f%n", finalScore);
        
        String letterGrade = "F"; // Default
        
        //Letter logic grading
        
        if(finalScore >= 90) {
        	letterGrade = "A";
        } else if(finalScore >= 80) {
        	letterGrade = "B";
        } else if(finalScore >= 70) {
        	letterGrade = "C";
        } else if(finalScore >= 60) {
        	letterGrade = "D";	
        }
        
        System.out.println("Base letter grade: " + letterGrade);
        reportFile.println("Base letter grade: " + letterGrade);
		
        
        if(response.equalsIgnoreCase("Y")) {
        	double remainder = finalScore % 10;
            
            if (finalScore >= 60 && finalScore < 100) {
                if (remainder >= 7.0) {
                    letterGrade += "+";
                } else if (remainder < 3.0) {
                    letterGrade += "-";
                }
            }
        }
        
        //summary
        System.out.println("Final letter grade: " + letterGrade);
        reportFile.println("Final letter Grade: " + letterGrade);
        
        System.out.println("\nSummary written to grades_report.txt");
        reportFile.println("\nSummary written to grades_report.txt");
        
        System.out.println("Program complete. Goodbye!");
        reportFile.println("Program complete. Goodbye!");
        reportFile.close();
        inputScan.close();
        if(configScan != null) {
        	configScan.close();
        }
        keyboard.close();
        
        System.exit(0);
	
	}
}


