package com.cjproject.game;

import java.util.Scanner;

// TIC - TAC - TOE Game

public class TIC_TAC_TOE_GAME {

	// for creating a structure for board or layout
	static char [][] board=new char[3][3];
	//creating a player to make play the game
	static char player='X';
	
	// To make the player to choose position we scanner class
	static Scanner s=new Scanner(System.in);
	
	
	public static void main(String[] args) {
		 for(int i =0;i<board.length;i++) // for rows 
		 {
			 for(int j=0;j<board.length;j++) // for columns
			 {
				 board[i][j]=' ';
			 }
		 }
		 
		 // starting the game
		 System.out.println("Start the game !!");
		 
		 // while loop iterates until condition becomes false
		 while(true)
		 {
			 printBoard();
			 System.out.println();
			 System.out.println(player+"'s turn !!" );
			 System.out.println("Please choose the row number between (0-2) :");
			 int row = s.nextInt();
			 System.out.println("Please choose the column number between (0-2) :");
			 int column =s.nextInt();
			 System.out.println("Index position ("+row+","+column+")");
			 
			 // checking the condition if row number or column number or same position in board is not empty.
			 if(row < 0 || column < 0 || row > 2 || column > 2 || board[row][column]!= ' ')
			 {
				 System.out.println("Invalid Move, please choose again !!");
				 continue;
			 }
			 board[row][column]=player;
			 
			 // checking the condition is Winner in the board completed with same position i.e row or column or diagnol. 
			 if(checkWinner())
			 {
				 System.out.println(player +" is the winner !!");
				 printBoard();
				 break;
			 }
			 
			 // checking the condition is board is full, if board is full, break iterating.
			 if(isboardfull())
			 {
				 System.out.println("Board is full, its Drawn Match ..!");
				 printBoard();
				 break;
			 }
			 
			 // swapping the player if player is X --> O orElse X.
			 player=(player=='X')?'O':'X';
				 
		 }
	}

	// created method for checking the board is full
	private static boolean isboardfull() {
		for(int i=0;i<board.length;i++)
		{
			for(int j=0;j<board.length;j++)
			{
				if(board[i][j]== ' ')
				{
					return false ;
				}
			}
		}
		return true;
	}

	// created method for checking the winner
	private static boolean checkWinner() {
		
		// used for loop to check the winner if player is completed row with same character.
		for(int i=0;i<board.length;i++)
		{
			if(board[i][0]==player && board[i][1]==player && board[i][2]==player)
			{
				return true;
			}
		}
		
		// used for loop to check the winner if player is completed column with same character.
		for(int i=0;i<board.length;i++)
		{
			if(board[0][i]==player && board[1][i]==player && board[2][i]==player)
			{
				return true;
			}
		}
		
		// // used for loop to check the winner if player is completed in diagnol with same character.
		if(board[0][0]==player && board[1][1]==player && board[2][2]==player)
		{
			return true;
		}
		if(board[0][2]==player && board[1][1]==player && board[2][2]==player)
		{
			return true;
		}
		return false;
		
	}

	// printing the board.
	private static void printBoard() {
		System.out.println("_____________");
		
		for(int i=0;i<board.length;i++)
		{
			System.out.print("| ");
			for(int j=0;j<board.length;j++)	
			{
				System.out.print(board[i][j] + " | ");
			}
			System.out.println();
			System.out.println("_____________");
		}
		
	}

}
