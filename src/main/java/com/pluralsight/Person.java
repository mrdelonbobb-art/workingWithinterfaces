package com.pluralsight;

public class Person implements Comparable<Person>{

    private String firstName;
    private String lastName;
    private int age;

    //when we use this to create an object it sets the values of the properties of the
    //instance of the class
    public Person(String firstName, String lastName, int age){

        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;

    }

    //getters and setters
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public int compareTo(Person otherPerson){

        //sorty by last name as long as they are not the same
        if(!this.getLastName().equalsIgnoreCase(otherPerson.getLastName())){
            //sort by lastName
            return this.getLastName().compareToIgnoreCase(otherPerson.getLastName());
        }


        //if last name is the same sort by first name as long as they dont match
        if(!this.getFirstName().equalsIgnoreCase(otherPerson.getFirstName())){
            return this.getFirstName().compareToIgnoreCase(otherPerson.getFirstName());
        }

        //if firstName and lastName match then sort by age
        return Integer.compare(this.getAge(), otherPerson.getAge());

    }

}