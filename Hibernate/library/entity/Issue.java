package com.library.entity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name="issue")

public class Issue {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)

private int id;

@ManyToOne
@JoinColumn(name="user_id")
private User user;

@ManyToOne
@JoinColumn(name="book_id")
private Book book;

private Date issueDate;

public Issue(){}

public Issue(User user, Book book, Date issueDate){
this.user=user;
this.book=book;
this.issueDate=issueDate;
}

public int getId(){
return id;
}

public User getUser(){
return user;
}

public void setUser(User user){
this.user=user;
}

public Book getBook(){
return book;
}

public void setBook(Book book){
this.book=book;
}

public Date getIssueDate(){
return issueDate;
}

public void setIssueDate(Date issueDate){
this.issueDate=issueDate;
}
}