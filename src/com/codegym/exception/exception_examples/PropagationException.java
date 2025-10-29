package com.codegym.exception.exception_examples;

class DatabaseException extends Exception {
    public DatabaseException(String message) {
        super(message);
    }
}

class UserRepository {
    public String findUserById(int id) throws DatabaseException {
        if (id <= 0) {
            throw new DatabaseException("Invalid user ID!");
        }
        return "User-" + id;
    }
}

class UserService {
    private final UserRepository repo = new UserRepository();

    public void printUser(int id) throws DatabaseException {
        String user = repo.findUserById(id);
        System.out.println("Found: " + user);
    }
}

public class PropagationException {
    public static void main(String[] args) {
        UserService service = new UserService();
        try {
            service.printUser(-2);
        } catch (DatabaseException e) {
            System.out.println("System error: " + e.getMessage());
        }
    }
}
