package com.letterboxd.movie_service.model;

public class ImageandId {

	private int movieId;
	
	private String movieName;
	
	private String imgadress;

	public final int getMovieId() {
		return movieId;
	}

	public final void setMovieId(int movieId) {
		this.movieId = movieId;
	}

	public final String getMovieName() {
		return movieName;
	}

	public final void setMovieName(String movieName) {
		this.movieName = movieName;
	}

	public final String getImgadress() {
		return imgadress;
	}

	public final void setImgadress(String imgadress) {
		this.imgadress = imgadress;
	}

	
}
