package com.ty.lms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.ty.lms.model.Book;
import com.ty.lms.util.DBConnection;

public class BookDAO {

	public void addBook(Book b) {
		String sql = "insert into books(title,author,available,status) values(?,?,?,?)";

		try (Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, b.getTitle());
			ps.setString(2, b.getAuthor());
			ps.setBoolean(3, true);
			ps.setString(4, null);

			ps.executeUpdate();

			System.out.println("Book added successfully");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void viewAllBooks() {
		String sql = "select * from books";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				System.out.println("ID:" + rs.getInt("id") + " | Title:" + rs.getString("title") + " | Author:"
						+ rs.getString("author") + " | Available:" + rs.getBoolean("available") + " | Status:"
						+ rs.getString("status"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void searchBook(String title) {
		String sql = "select * from books where title = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, title);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				System.out.println("ID:" + rs.getInt("id") + " | Title:" + rs.getString("title") + " | Author:"
						+ rs.getString("author") + " | Available:" + rs.getBoolean("available") + " | Status:"
						+ rs.getString("status"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void requestBook(int bookId, int studentId) {

		String sql = "update books set student_id=?,status='PENDING' where id=? and available=true";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, studentId);
			ps.setInt(2, bookId);

			int rows = ps.executeUpdate();
			if (rows > 0) {
				System.out.println("Request sent");
			} else {
				System.out.println("Book not available");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void viewRequests() {

		String sql = "select * from books where status='PENDING'";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				System.out.println("BookID:" + rs.getInt("id") + " | Title:" + rs.getString("title") + " | StudentID:"
						+ rs.getInt("student_id") + " | Status:" + rs.getString("status"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void approveRequest(int bookId) {

		String sql = "update books set status='APPROVED',available=false where id=? and status='PENDING'";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, bookId);

			int rows = ps.executeUpdate();
			if (rows > 0) {
				System.out.println("Book issued");
			} else {
				System.out.println("No pending request");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void returnBook(int bookId) {

		String sql = "update books set status='RETURNED',available=true where id=? and status='APPROVED'";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, bookId);

			int rows = ps.executeUpdate();
			if (rows > 0) {
				System.out.println("Book returned");
			} else {
				System.out.println("Book not issued");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void updateBook(int id, String title, String author) {

		String sql = "update books set title=?,author=? where id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, title);
			ps.setString(2, author);
			ps.setInt(3, id);

			int rows = ps.executeUpdate();
			if (rows > 0) {
				System.out.println("Book updated");
			} else {
				System.out.println("Book id not found");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}