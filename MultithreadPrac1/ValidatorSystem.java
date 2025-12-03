package MultithreadPrac1;

public class ValidatorSystem {
    public static void validateAvailableBook(boolean available) throws BookUnavailableException {
        if (available == false) {
            throw new BookUnavailableException("Book Not Available");
        }
    }

    public static void validateFindBook(String isbn) throws BookNotFoundException {
        throw new BookNotFoundException(isbn + " Not Found in library");
    }

}
