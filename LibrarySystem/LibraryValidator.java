package LibrarySystem;

public class LibraryValidator {
    public static void validateNotEmpty(String value, String fieldName) {
        if (value == null || value.trim().equals("")) {
            throw new IllegalArgumentException(String.format("%s cannot be empty.", fieldName));
        }
    }

    public static void validateAvailable(Book book) throws BookNotAvailableException {
        if (book.getIsAvailable() == false) {
            throw new BookNotAvailableException("Book is not available");
        }
    }
}
