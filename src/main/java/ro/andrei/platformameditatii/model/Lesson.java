package ro.andrei.platformameditatii.model;

import jakarta.persistence.*;

// represents the database structure for a study material
@Entity
@Table(name = "lessons")
public class Lesson {

    // unique primary key that increments automatically
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // stores the name of the lesson
    @Column(nullable = false)
    private String title;

    // holds large text data to support full html formatting from the editor
    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    // empty constructor required for framework operations
    public Lesson() {
    }

    // initializes a lesson with title and content values
    public Lesson(String title, String content) {
        this.title = title;
        this.content = content;
    }

    // returns the database id
    public Long getId() {
        return id;
    }

    // updates the database id
    public void setId(Long id) {
        this.id = id;
    }

    // returns the lesson title
    public String getTitle() {
        return title;
    }

    // updates the lesson title
    public void setTitle(String title) {
        this.title = title;
    }

    // returns the formatted html content
    public String getContent() {
        return content;
    }

    // updates the html content
    public void setContent(String content) {
        this.content = content;
    }
}