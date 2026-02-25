package co.devskills.springbootboilerplate;

public class Trainee {
   private String name;
    private String status;

    public Trainee(String name, String status) {
        this.name = name;
        this.status = status;
    }

    // Spring Boot behöver dessa för att kunna skapa JSON-svaret
    public String getName() { 
        return name; 
    }
    public String getStatus() { 
        return status; 
    } 
}
