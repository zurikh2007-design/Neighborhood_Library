package com.pluralsite;

public class Books {
    int id;
    String isbn;
    String title;
    boolean isCheckedOut;
    String checkedOutTo;

    public Books( int id, String isbn, String title, boolean isCheckedOut) {
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.isCheckedOut = isCheckedOut;

    }

    public String getCheckedOutTo() {
        return checkedOutTo;
    }

    public boolean isCheckedOut() {
        return isCheckedOut;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public int getId() {
        return id;
    }

    void checkOut(String name){
        System.out.println("Method was used!");
        checkedOutTo = name;
        isCheckedOut = true;
    }


    public void checkin(){
        checkedOutTo = "";
        isCheckedOut = false;
    }


}
