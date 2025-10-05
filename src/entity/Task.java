package entity;

public class Task {
    int id;
    String title;
    boolean isDone;

    public Task( String title) {

        this.title = title;
        this.isDone = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isDone() {
        return isDone;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void markAsDone(){
        this.isDone = true;
    }

    @Override
    public String toString() {
        return (isDone ? "[✓] " : "[ ] ") + id + ". "+ title ;
    }
}
