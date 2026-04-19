package ru.naumen.moviesapp.exception;

public record ApiError(String message) {

    public static ApiError of(Exception e) {
        return new ApiError(e.getMessage());
    }
}
