
# Design Notes

## Why ArrayList?
ArrayList provides dynamic sizing. Unlike arrays,
we don't need to define the size in advance.

## Static Members
Static ID counters are used in IdGenerator because
the counters should be shared across all objects.

## Inheritance
Student extends Person to reuse common fields
such as ID, name and email.

## Encapsulation
All entity fields are private and accessed through
getters and setters.

## Separation of Concerns
Entity classes represent data.
Service classes contain business logic.
Main handles user interaction.
