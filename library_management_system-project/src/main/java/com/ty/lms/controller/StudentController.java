package com.ty.lms.controller;

import com.ty.lms.dao.BookDAO;

public class StudentController {

	BookDAO dao = new BookDAO();

	public void viewAllBooks() {
		dao.viewAllBooks();
	}

	public void searchBook(String title) {
		dao.searchBook(title);
	}

	public void requestBook(int bookId,int studentId) {
		dao.requestBook(bookId,studentId);
	}

	public void returnBook(int bookId) {
		dao.returnBook(bookId);
	}

}