package com.wipro.candidate.service;

import java.util.ArrayList;
import java.util.Scanner;

import com.wipro.candidate.bean.CandidateBean;
import com.wipro.candidate.dao.CandidateDAO;
import com.wipro.candidate.util.WrongDataException;

public class CandidateMain {

    // Method to add candidate
    public String addCandidate(CandidateBean candBean) {
        try {
            if (candBean == null ||
                candBean.getName() == null ||
                candBean.getName().trim().equals("") ||
                candBean.getName().length() < 2 ||
                candBean.getM1() < 0 || candBean.getM1() > 100 ||
                candBean.getM2() < 0 || candBean.getM2() > 100 ||
                candBean.getM3() < 0 || candBean.getM3() > 100)
                throw new WrongDataException();
        } catch (WrongDataException e) {
            return "Data incorrect";
        }

        CandidateDAO dao = new CandidateDAO();
        String id = dao.generateCandidateId(candBean.getName());
        candBean.setId(id);

        int total = candBean.getM1() + candBean.getM2() + candBean.getM3();

        if (total >= 240) {
            candBean.setResult("PASS");
            candBean.setGrade("Distinction");
        } else if (total >= 180) {
            candBean.setResult("PASS");
            candBean.setGrade("First Class");
        } else if (total >= 150) {
            candBean.setResult("PASS");
            candBean.setGrade("Second Class");
        } else if (total >= 105) {
            candBean.setResult("PASS");
            candBean.setGrade("Third Class");
        } else {
            candBean.setResult("FAIL");
            candBean.setGrade("No Grade");
        }

        String status = dao.addCandidate(candBean);

        if (status.equals("SUCCESS"))
            return candBean.getId() + ":" + candBean.getResult();
        else
            return "Error";
    }

    // Method to display candidates by criteria
    public ArrayList<CandidateBean> displayAll(String criteria) {
        try {
            if (!(criteria.equalsIgnoreCase("PASS") || 
                  criteria.equalsIgnoreCase("FAIL") || 
                  criteria.equalsIgnoreCase("ALL")))
                throw new WrongDataException();
        } catch (WrongDataException e) {
            return null;
        }

        CandidateDAO dao = new CandidateDAO();
        return dao.getByResult(criteria.toUpperCase());
    }

    // Helper method to safely read integer input for marks
    private static int readInt(Scanner sc, String prompt) {
        int num;
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                num = sc.nextInt();
                sc.nextLine(); // consume newline
                if (num >= 0 && num <= 100) {
                    return num;
                } else {
                    System.out.println("Marks must be between 0 and 100!");
                }
            } else {
                System.out.println("Invalid input! Enter a number between 0-100.");
                sc.nextLine(); // consume invalid input
            }
        }
    }

    // 🔹 MENU-DRIVEN MAIN METHOD
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CandidateMain cm = new CandidateMain();
        boolean exit = false;

        while (!exit) {
            System.out.println("\n=== Candidate Management System ===");
            System.out.println("1. Add Candidate");
            System.out.println("2. Display Candidates (PASS/FAIL/ALL)");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice;
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine(); // consume newline
            } else {
                System.out.println("Invalid choice! Enter a number.");
                sc.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    CandidateBean c = new CandidateBean();
                    System.out.print("Enter Candidate Name: ");
                    c.setName(sc.nextLine());

                    c.setM1(readInt(sc, "Enter Mark for Subject 1 (0-100): "));
                    c.setM2(readInt(sc, "Enter Mark for Subject 2 (0-100): "));
                    c.setM3(readInt(sc, "Enter Mark for Subject 3 (0-100): "));

                    String result = cm.addCandidate(c);
                    System.out.println("Result: " + result);
                    break;

                case 2:
                    System.out.print("Enter criteria (PASS/FAIL/ALL): ");
                    String criteria = sc.nextLine();
                    ArrayList<CandidateBean> list = cm.displayAll(criteria);
                    if (list == null || list.size() == 0) {
                        System.out.println("No records found");
                    } else {
                        System.out.println("\nID\tName\tM1\tM2\tM3\tResult\tGrade");
                        for (CandidateBean cand : list) {
                            System.out.println(cand.getId() + "\t" + cand.getName() + "\t" +
                                    cand.getM1() + "\t" + cand.getM2() + "\t" + cand.getM3() +
                                    "\t" + cand.getResult() + "\t" + cand.getGrade());
                        }
                    }
                    break;

                case 3:
                    exit = true;
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }
}
