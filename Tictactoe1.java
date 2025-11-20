package com.game;

import java.util.Scanner;


class Tictactoe {

	static char[][] boardr;

	public Tictactoe() {
		boardr = new char[3][3];
		initialization();

	}

	boolean checkwinRow() {
		for (int i = 0; i < boardr.length; i++) {
			if (boardr[i][0] != ' ' && boardr[i][0] == boardr[i][1] && boardr[i][1] == boardr[i][2]) {
				return true;
			}
		}
		return false;

	}

	boolean checkwinCOl() {
		for (int j = 0; j < boardr.length; j++) {
			if (boardr[0][j] != ' ' && boardr[0][j] == boardr[1][j] && boardr[1][j] == boardr[2][j]) {
				return true;
			}
		}
		return false;

	}

	boolean checkdia() {
		if (boardr[0][0] != ' ' && boardr[0][0] == boardr[1][1] && boardr[1][1] == boardr[2][2]
				|| boardr[0][2] != ' ' && boardr[0][2] == boardr[1][1] && boardr[1][1] == boardr[2][0]) {
			return true;
		} else {
			return false;
		}

	}

	static void Placemark(int row, int col, char mark) {
		if (row >= 0 && row <= 2 && col <= 2 && col >= 0) {
			boardr[row][col] = mark;
		} else {
			System.out.println("invalid position");
		}
	}

	static void DisplayBoard() {
		System.out.println("-------------");
		for (int i = 0; i < boardr.length; i++) {
			System.out.print("| ");
			for (int j = 0; j < boardr[i].length; j++) {
				System.out.print(boardr[i][j] + " | ");
			}
			System.out.println();
			System.out.println(" ------------ ");
		}

	}

	void initialization() {
		for (int i = 0; i < boardr.length; i++) {
			for (int j = 0; j < boardr[i].length; j++) {
				boardr[i][j] = ' ';
			}
		}
	}

}

class Player {
	String name;
	char mark;

	Player(String name, char mark) {
		this.name = name;
		this.mark = mark;
	}

	void makemove() {
		Scanner sc = new Scanner(System.in);
		int row;
		int col;
		do {
			System.out.println("Enter row and col");
			row = sc.nextInt();
			col = sc.nextInt();
		} while (!isvalid(row, col));
		Tictactoe.Placemark(row, col, mark);

	}

	boolean isvalid(int row, int col) {
		if (row >= 0 && row <= 2 && col >= 0 && col <= 2) {
			if (Tictactoe.boardr[row][col] == ' ') {
				return true;
			}
		}
		return false;

	}

}

public class Tictactoe1 {

// arrays are objects in java
	public static void main(String[] args) {
		Tictactoe t1 = new Tictactoe();
		Tictactoe.DisplayBoard();
		Player p1 = new Player("nani", 'X');
		Player p2 = new Player("veera", 'O');
		Player p3;
		p3 = p1;
		while (true) {
			System.out.println(p3.name + "your turn");
			p3.makemove();
			Tictactoe.DisplayBoard();
			if (t1.checkdia() || t1.checkwinCOl() || t1.checkwinRow()) {
				System.out.println(p3.name + " has won");
				break;
			} else {
				if (p3 == p1) {
					p3 = p2;
				} else {
					p3 = p1;
				}
			}
		}

	}

}

