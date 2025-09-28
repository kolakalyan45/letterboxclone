package com.letterboxd.review.rating_service.reponses;

import java.util.List;

import org.springframework.data.domain.Page;

public class watchedReponse<T> {
	
	private List<T> content;
	
	private long totalelements;
	
	private int totalpages;
	
	private int number;
	
	
	private int size;
	
	private boolean isfirst;
	
	private boolean isLast;
	
	 private int numberOfElements;

	public watchedReponse(Page<T> page) {
		super();
		this.content = page.getContent();
		this.totalelements = page.getTotalElements();
        this.totalpages = page.getTotalPages();
        this.number = page.getNumber();
        this.size = page.getSize();
        this.isfirst = page.isFirst();
        this.isLast = page.isLast();
        this.numberOfElements = page.getNumberOfElements();
		
	}

	public List<T> getContent() {
		return content;
	}

	public void setContent(List<T> content) {
		this.content = content;
	}

	public long getTotalelements() {
		return totalelements;
	}

	public void setTotalelements(long totalelements) {
		this.totalelements = totalelements;
	}

	public int getTotalpages() {
		return totalpages;
	}

	public void setTotalpages(int totalpages) {
		this.totalpages = totalpages;
	}

	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}

	public boolean isIsfirst() {
		return isfirst;
	}

	public void setIsfirst(boolean isfirst) {
		this.isfirst = isfirst;
	}

	public boolean isLast() {
		return isLast;
	}

	public void setLast(boolean isLast) {
		this.isLast = isLast;
	}

	public int getNumberOfElements() {
		return numberOfElements;
	}

	public void setNumberOfElements(int numberOfElements) {
		this.numberOfElements = numberOfElements;
	}
	 
	
	 
	
	

	
}
