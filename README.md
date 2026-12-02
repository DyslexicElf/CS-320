# CS 320: Software Test, Automation QA Portfolio

This repository contains my portfolio artifacts from CS 320, including the **Contact Service** unit-tested Java classes from Project One (`Contact.java`, `ContactService.java`, `ContactTest.java`, and `ContactServiceTest.java`) and my **Summary and Reflections Report** from Project Two.

## Course Reflection

### How can I ensure that my code, program, or software is functional and secure?
I ensure my software is both functional and secure by building defensive validation directly into my classes and backing every requirement with automated unit tests. In Project One, I validated all inputs in both constructors and setter methods—checking for `null` values, enforcing strict character limits, and validating numeric formats with regular expressions—so invalid or malformed data could never enter or overwrite an object. Pairing white-box branch testing with black-box boundary value analysis in JUnit 5 and verifying over 80% code coverage confirmed that both normal execution paths and error-handling branches worked reliably before release.

### How do I interpret user needs and incorporate them into a program?
I start by breaking down customer specifications into concrete, testable rules for each data field and service operation. Rather than treating requirements as broad descriptions, I map each constraint—such as unique non-updatable IDs, exact 10-digit phone numbers, and maximum string lengths—directly to input guards and exception behavior in the code. Writing unit tests from those written requirements first ensures every user need is accounted for and prevents edge cases from being overlooked during implementation.

### How do I approach designing software?
I approach software design modularly by separating data models from business logic and keeping methods focused on single responsibilities. In the Contact Service application, isolating `Contact` entity validation from `ContactService` in-memory `HashMap` management made the codebase easier to read, test, and maintain without duplicating logic. Designing with testability in mind from the start—using clear interfaces, reusable helper methods, and consistent exception handling—helps prevent technical debt as projects grow.

---

*Note: Generative AI tools—Google Gemini (2026) and Helperbird (2026)—were used to assist with outlining and readability review for this reflection. All code artifacts and final revisions were reviewed and verified by the author.*
