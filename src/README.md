# Music Management System (Java MVP)

## Project Overview
This is a simple Java console-based Music Management System designed to demonstrate core Object-Oriented Programming (OOP) concepts.

It simulates a basic music playlist where you can store and manage:
- Songs
- Podcasts

All media items are stored in a library and displayed using polymorphism.

---

## Project Structure

```plaintext
MusicManagementSystem/
│
├── Media.java
├── Song.java
├── Podcast.java
├── MusicLibrary.java
├── Main.java
└── README.md
```

---

## How to Compile

Open terminal inside the project folder and run:

```bash
javac *.java
```

---

## How to Run

```bash
java Main
```

---

# OOP Concepts Used

---

## 1. Classes and Objects

### Classes:
- Media
- Song
- Podcast
- MusicLibrary
- Main

### Objects:
```
Song song1 = new Song("Shape of You", 4, "Ed Sheeran");
Podcast podcast1 = new Podcast("Tech Talk", 45, "John Smith");
```

---

## 2. Encapsulation

Encapsulation is used by making variables private and controlling access using getters and setters.

Example:

private String title;

public String getTitle() {
    return title;
}


---

## 3. Inheritance

Inheritance is used to create a relationship:


Song extends Media
Podcast extends Media


This means:
- Song IS-A Media
- Podcast IS-A Media

They reuse common properties like:
- title
- duration

---

## 4. Polymorphism

---

### Method Overriding (Runtime Polymorphism)

The `play()` method is overridden in subclasses:


@Override

public void play() {
    System.out.println("Playing song...");
}

@Override

public void play() {
    System.out.println("Playing podcast...");
}

Java decides at runtime which method to run.

---

### Method Overloading (Compile-Time Polymorphism)

In `Media.java`:


displayInfo()
displayInfo(boolean detailed)


Same method name, different parameters.

---

### Runtime Polymorphism Example

In `MusicLibrary.java`:


for (Media media : mediaList) {
    media.play();
    media.displayInfo();
}


Even though the type is `Media`, Java runs the correct subclass method.

---

## 5. ArrayList Usage


ArrayList<Media> mediaList = new ArrayList<>();


Used to store multiple songs and podcasts in one dynamic list.

---

# File Descriptions

---

## Media.java
Parent class containing:
- title
- duration
- displayInfo()
- play()

---

## Song.java
Child class of Media:
- adds artist
- overrides play() and displayInfo()

---

## Podcast.java
Child class of Media:
- adds host
- overrides play() and displayInfo()

---

## MusicLibrary.java
Manages all media using ArrayList:
- addMedia()
- showAllMedia()

---

## Main.java
Runs the program:
- creates objects
- adds them to library
- displays output

