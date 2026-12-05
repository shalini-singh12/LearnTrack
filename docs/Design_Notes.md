# Design Notes

## Why I used ArrayList instead of an array

An array has a fixed size, and you have to decide that size when you create it. In LearnTrack students, courses and enrollments keep getting added while the program runs, so I can't know how many there will be.

With an array, once it's full I would have to make a bigger one and copy everything over myself. Removing something would mean shifting all the other elements to fill the gap. ArrayList does all of this on its own. It grows automatically and gives me methods like add, remove, get, size and isEmpty, so the service classes stay short and easy to read.

An array would only be better if the size was fixed and never changed, and that is not the case here.

## Where I used static and why

The main place is the IdGenerator class in the util package. It has private static counters for student, course and enrollment IDs, and static methods like getNextStudentId(). The counter has to be shared by the whole program. If it was a normal instance variable, every object would start counting from 1 and I would get duplicate IDs. The methods are static so I can call them directly without creating an object, and the counters are private so they can only change through those methods. I also made the constructor private because nobody should ever create an IdGenerator object.

The other place is the main method, which is static so the JVM can start the program before any object exists.

## Where I used inheritance and what I got from it

Student and Trainer both extend Person. Person has the things every person has: id, first name, last name, email, their getters and setters, and getDisplayName(). Student only adds batch and active, and Trainer only adds what is specific to a trainer.

Because of this I did not have to write the same fields and methods twice. The child constructors call super() so the common fields are set in one place. getDisplayName() is written in Person and overridden in Student and Trainer, so when I call it on a Person variable, Java runs the version for the real object. If I need another type of person later, I can just extend Person again.

## Other decisions I made

All the entity fields are private and I use public getters and setters, so I can add checks later without breaking other classes.

Student has two constructors, one with email and one without. The one without email calls the other using this(...), so the assignments are written only once. When there is no email I store an empty string instead of null, so reading the email will not cause a NullPointerException.

Person has no default constructor, because every person must have an id and a name. This forces Student and Trainer to pass these values using super(...).

The enrollment status is an enum (ACTIVE, COMPLETED, CANCELLED) and not a String. With a String, a typo like "Activ" would compile and cause problems later. With an enum the compiler catches it.

Enrollment stores studentId and courseId and not the full Student and Course objects. This keeps the classes loosely connected, and the service classes can look up the full object by ID when needed.

I kept entity, service and ui separate. Entities only hold data, services have the logic, and Main only shows the menu, reads input and calls the services.

Students and courses are deactivated with an active flag instead of being deleted, so old enrollments still make sense.