package com.letterboxd.movie_service;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Movie {

    @JsonProperty("Title")
    private String title;

    @JsonProperty("Year")
    private String year;

    @JsonProperty("Rated")
    private String rated;

    @JsonProperty("Released")
    private String released;

    @JsonProperty("Runtime")
    private String runtime;

    @JsonProperty("Genre")
    private String genre;

    @JsonProperty("Director")
    private String director;

    @JsonProperty("Writer")
    private String writer;

    @JsonProperty("Actors")
    private String actors;

    @JsonProperty("Plot")
    private String plot;

    @JsonProperty("Language")
    private String language;

    @JsonProperty("Country")
    private String country;

    @JsonProperty("Awards")
    private String awards;

    @JsonProperty("Poster")
    private String poster;

    @JsonProperty("Metascore")
    private String metascore;

    @JsonProperty("imdbRating")
    private String imdbRating;

    @JsonProperty("imdbVotes")
    private String imdbVotes;

    @JsonProperty("imdbID")
    private String imdbID;

    @JsonProperty("Type")
    private String type;

    @JsonProperty("DVD")
    private String dvd;

    @JsonProperty("BoxOffice")
    private String boxOffice;

    @JsonProperty("Production")
    private String production;

    @JsonProperty("Website")
    private String website;

    @JsonProperty("Response")
    private String response;

	public final String getTitle() {
		return title;
	}

	public final void setTitle(String title) {
		this.title = title;
	}

	public final String getYear() {
		return year;
	}

	public final void setYear(String year) {
		this.year = year;
	}

	public final String getRated() {
		return rated;
	}

	public final void setRated(String rated) {
		this.rated = rated;
	}

	public final String getReleased() {
		return released;
	}

	public final void setReleased(String released) {
		this.released = released;
	}

	public final String getRuntime() {
		return runtime;
	}

	public final void setRuntime(String runtime) {
		this.runtime = runtime;
	}

	public final String getGenre() {
		return genre;
	}

	public final void setGenre(String genre) {
		this.genre = genre;
	}

	public final String getDirector() {
		return director;
	}

	public final void setDirector(String director) {
		this.director = director;
	}

	public final String getWriter() {
		return writer;
	}

	public final void setWriter(String writer) {
		this.writer = writer;
	}

	public final String getActors() {
		return actors;
	}

	public final void setActors(String actors) {
		this.actors = actors;
	}

	public final String getPlot() {
		return plot;
	}

	public final void setPlot(String plot) {
		this.plot = plot;
	}

	public final String getLanguage() {
		return language;
	}

	public final void setLanguage(String language) {
		this.language = language;
	}

	public final String getCountry() {
		return country;
	}

	public final void setCountry(String country) {
		this.country = country;
	}

	public final String getAwards() {
		return awards;
	}

	public final void setAwards(String awards) {
		this.awards = awards;
	}

	public final String getPoster() {
		return poster;
	}

	public final void setPoster(String poster) {
		this.poster = poster;
	}

	public final String getMetascore() {
		return metascore;
	}

	public final void setMetascore(String metascore) {
		this.metascore = metascore;
	}

	public final String getImdbRating() {
		return imdbRating;
	}

	public final void setImdbRating(String imdbRating) {
		this.imdbRating = imdbRating;
	}

	public final String getImdbVotes() {
		return imdbVotes;
	}

	public final void setImdbVotes(String imdbVotes) {
		this.imdbVotes = imdbVotes;
	}

	public final String getImdbID() {
		return imdbID;
	}

	public final void setImdbID(String imdbID) {
		this.imdbID = imdbID;
	}

	public final String getType() {
		return type;
	}

	public final void setType(String type) {
		this.type = type;
	}

	public final String getDvd() {
		return dvd;
	}

	public final void setDvd(String dvd) {
		this.dvd = dvd;
	}

	public final String getBoxOffice() {
		return boxOffice;
	}

	public final void setBoxOffice(String boxOffice) {
		this.boxOffice = boxOffice;
	}

	public final String getProduction() {
		return production;
	}

	public final void setProduction(String production) {
		this.production = production;
	}

	public final String getWebsite() {
		return website;
	}

	public final void setWebsite(String website) {
		this.website = website;
	}

	public final String getResponse() {
		return response;
	}

	public final void setResponse(String response) {
		this.response = response;
	}

   
}
