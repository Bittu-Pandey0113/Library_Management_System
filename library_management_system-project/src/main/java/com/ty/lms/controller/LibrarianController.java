package com.ty.lms.controller;

import com.ty.lms.dao.BookDAO;
import com.ty.lms.model.Book;

public class LibrarianController {

	BookDAO dao = new BookDAO();

	public void addBook(Book b) {
		dao.addBook(b);
	}

	public void viewAllBooks() {
		dao.viewAllBooks();
	}

	public void updateBook(int id,String title,String author) {
		dao.updateBook(id,title,author);
	}

	public void viewRequests() {
		dao.viewRequests();
	}

	public void approveRequest(int bookId) {
		dao.approveRequest(bookId);
	}

}