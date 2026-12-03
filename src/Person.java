package src;

/**
 * Represents a person in the theme park.
 * Stores common information shared by staff and visitors.
 */
public abstract class Person{

    private final int id;
    private final String name;
    private final int age;

    /**
     * Constructs a person withvalidated information.
     * 
     * @param id unique numeric identifier
     * @param name person's name
     * @param age person's age
     */
    public Person(int id, String name, int age) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID must be a positive number.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name acnnot be empty.");
        }
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative.");
        }
        this.id = id;
        this.name = name.trim();
        this.age = age;
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age;
    }
}
 
 