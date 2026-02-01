package com.kodnest.HibernateOneToManyMapping;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Courses {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int cid;
	@Column
	String cname;
	
	@ManyToOne
	@JoinColumn(name= "sid")
	Student sid;
	
	
	public Courses() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Courses(int cid, String cname, Student sid) {
		super();
		this.cid = cid;
		this.cname = cname;
		this.sid = sid;
	}
	public Courses(String cname, Student sid) {
		super();
		this.cname = cname;
		this.sid = sid;
	}
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public Student getSid() {
		return sid;
	}
	public void setSid(Student sid) {
		this.sid = sid;
	}
	@Override
	public String toString() {
		return "Courses [cid=" + cid + ", cname=" + cname + ", sid=" + sid + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(cid, cname, sid);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Courses other = (Courses) obj;
		return cid == other.cid && Objects.equals(cname, other.cname) && Objects.equals(sid, other.sid);
	}
}
