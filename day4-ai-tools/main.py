def display_menu():
    print("\nTo-Do List")
    print("1. Add a task")
    print("2. List tasks")
    print("3. Mark a task as complete")
    print("4. Quit")


def add_task(tasks):
    title = input("Enter a task title: ").strip()
    if not title:
        print("Task titles cannot be empty.")
        return

    tasks.append({"title": title, "completed": False})
    print("Task added.")


def list_tasks(tasks):
    if not tasks:
        print("There are no tasks yet.")
        return

    print("\nYour tasks:")
    for task_number, task in enumerate(tasks, start=1):
        if task["completed"]:
            status = "complete"
        else:
            status = "incomplete"
        print(f"{task_number}. [{status}] {task['title']}")


def complete_task(tasks):
    if not tasks:
        print("There are no tasks to complete.")
        return

    list_tasks(tasks)
    task_choice = input("Enter the number of the task to complete: ").strip()
    if not task_choice.isdigit():
        print("Please enter a valid task number.")
        return

    task_number = int(task_choice)
    if task_number < 1 or task_number > len(tasks):
        print("That task number does not exist.")
        return

    task = tasks[task_number - 1]
    if task["completed"]:
        print("That task is already complete.")
    else:
        task["completed"] = True
        print("Task marked as complete.")


def main():
    tasks = []

    while True:
        display_menu()
        choice = input("Choose an option (1-4): ").strip()

        if choice == "1":
            add_task(tasks)
        elif choice == "2":
            list_tasks(tasks)
        elif choice == "3":
            complete_task(tasks)
        elif choice == "4":
            print("Goodbye!")
            break
        else:
            print("Invalid choice. Please choose a number from 1 to 4.")


if __name__ == "__main__":
    main()
