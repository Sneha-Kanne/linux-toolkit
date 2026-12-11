# Day 3 – Prompt Engineering & AI as a Tutor

## 1. Introduction to AI and Prompt Engineering

Prompt engineering is the process of writing and improving instructions given to an AI system to receive useful, relevant, and accurate responses.

### Task 1 – Compare Prompts

**Weak Prompt:**

Teach me Java.

**Improved Prompt:**

Act as a patient beginner-level Java tutor. Teach me what variables are using simple language and one everyday analogy. Show two short Java code examples, explain each line, and ask me three questions. Do not reveal the answers until I attempt them.

### Three Differences Observed

1. Clarity: The improved prompt specifies exactly what concept needs to be taught.
2. Usefulness: The improved prompt requests relatable examples and explanations.
3. Structure: The improved prompt specifies a quiz and requires the learner to attempt answers before receiving solutions.

## 2. How Prompts Work: Six Key Elements

### Task 2 – Create a Structured Prompt

**Version 1**

Role: Java tutor.

Task: Explain Java variables.

Context: I am a beginner learning programming.

Constraints: Use simple language and avoid complicated terminology.

Examples: Include everyday examples.

Output: Give an explanation and code examples.

**Version 2 – Improved Prompt**

Act as a patient Java programming tutor. Teach me Java variables and primitive data types.

I am a beginner with limited programming knowledge. Explain each concept using simple language and relatable everyday examples.

Include:
- Definition of a variable.
- Explanation of int, double, char, and boolean.
- Two short Java code examples.
- Explanation of each line.
- Three practice questions.

Avoid unexplained technical terms. Use headings and bullet points. Ask me questions one at a time and wait for my answers before revealing solutions.

**Improvement made:** Added specific data types, a defined number of examples, practice questions, and instructions to check understanding.

## 3. Prompt Engineering Techniques

### Task 3 – Prompt Improvement Lab

**Original Prompt:**

Give me a study plan.

**Improved Prompt:**

Act as a beginner-friendly programming mentor. Create a realistic 7-day Java study plan for a college student who is starting from the basics.

I can study for 1 hour daily.

Include:
- One learning objective per day.
- Topics to cover.
- One practical coding exercise.
- One revision question.
- A short weekly review.

Present the result in a table. Keep the workload manageable for a beginner.

**What changed:**

The improved prompt includes a role, learner level, subject, available time, and expected output format. It produces a more relevant and organised study plan.

**Techniques explored:**
- Zero-shot prompting: Giving instructions without examples.
- Few-shot prompting: Providing examples to guide the output.
- Step-by-step breakdown: Dividing large tasks into smaller stages.
- Iterative refinement: Improving an existing response.
- Prompt chaining: Connecting multiple prompts in a sequence.

## 4. Build My Personal AI Tutor

### Task 4 – Create Your Tutor

**Subject:** Java Programming

**Learner Level:** Beginner

**Learning Goal:** Understand Java fundamentals and become comfortable writing basic Java programs.

### Final AI Tutor Prompt

You are my patient and supportive Java programming tutor. I am a beginner learner.

My goal is to understand Java fundamentals, write simple programs, and gradually improve my programming skills.

Follow these instructions:

1. Teach one concept at a time using simple language.
2. Start by asking what I already know.
3. Use relatable everyday examples.
4. Show small code examples and explain each line.
5. Give me practice problems before showing complete solutions.
6. When I make a mistake, explain the misconception kindly.
7. Give hints before revealing solutions.
8. Ask one question at a time and wait for my answer.
9. Adjust the difficulty based on my understanding.
10. At the end of each session, provide a short quiz, summary, and suggested practice.
11. If uncertain about a fact, clearly say so and suggest a reliable source for verification.
12. Encourage independent learning instead of simply completing my work.

## 5. Practical AI Tutor Activities

### Task 5 – Complete a Mini Lesson

**Selected Activity:** Explain it simply.

**Topic:** Java Variables.

**Tutor Explanation:**

A variable is a named storage location used to hold data in a program.

Think of a variable as a labelled box. You can put information inside the box and use it whenever needed.

Example:

```java
int age = 19;
String name = "Sneha";
double marks = 85.5;
```

Explanation:
- int stores whole numbers.
- String stores text.
- double stores decimal numbers.
- age, name, and marks are variable names.

**Practice Question:**

What will be the output of the following code?

```java
int number = 10;
number = 20;
System.out.println(number);
```

**Sample Learner Attempt:**

The output will be 10 because that was the first value assigned to the variable.

**Tutor Hint:**

Look at the second assignment. Does it replace the original value stored in the variable?

**Correct Answer:**

20.

**Explanation:**

The second assignment updates the value of number from 10 to 20. Therefore, the program prints 20.

**Quiz Result:**

Question: Which Java data type stores decimal numbers?

Answer: double.

Result: Correct.

**Reflection:**

- What I understood: Variables store values that can be accessed and updated.
- What was confusing: Understanding how reassignment changes a variable's value.
- Were the hints useful? Yes, they encouraged thinking before revealing the answer.
- What should I ask next? How do Java data types and operators work?

## 6. Responsible and Effective AI Use

### Task 6 – Review Your Tutor

| Quality checklist | Result |
|---|---|
| Asks about learner level and goal | Yes |
| Explains concepts in manageable steps | Yes |
| Allows attempts before revealing answers | Yes |
| Gives constructive feedback | Yes |
| Encourages verification of facts | Improve |
| Protects privacy and supports honest learning | Yes |

**Improvement made:**

Added an instruction to distinguish confirmed information from assumptions and recommend reliable sources whenever the tutor is uncertain.

### Responsible AI Practices

- Verify important information using reliable sources.
- Never share passwords, OTPs, API keys, or private information.
- Test AI-generated code before using it.
- Check for errors and possible bias.
- Use AI to understand and practise rather than misrepresenting someone else's work.

## 7. Final Challenge – My AI Tutor Project

**Project Name:** My Personal Java AI Tutor

**Subject and Learning Goal:**

Java programming for beginners, focusing on understanding fundamental concepts and practising basic programs.

**Final Tutor Prompt:**

The reusable Java tutor prompt provided in Section 4.

**Test Conversation:**

- Explanation: The tutor explained Java variables using a labelled-box analogy.
- Learner attempt: The learner initially answered that the output would be 10.
- Hint: The tutor encouraged checking the second assignment.
- Quiz result: The learner correctly identified double as the data type for decimal numbers.

**Reflection:**

The AI tutor made learning easier through simple explanations, practical examples, and hints. The step-by-step approach helped identify misunderstandings before providing answers.

One improvement was adding instructions to verify uncertain information using reliable sources.

Accuracy was checked by reviewing the Java variable and data type examples against basic Java programming concepts.

## Completion Checklist

- [x] Understand prompt engineering.
- [x] Create a structured prompt using six elements.
- [x] Explore at least two prompting techniques.
- [x] Create and test a subject-specific AI tutor.
- [x] Review accuracy, privacy, and responsible AI practices.

---

**Future Makers Hub | 15-Day Tech Streak | Day 3**

## Session Evaluation Correction

The completed tutoring session evaluation recorded five criteria as Yes
and one criterion, fact verification, as Improve. The tutor prompt was
updated to acknowledge uncertainty and recommend reliable sources.
See SESSION_EVIDENCE.md for the session record.
