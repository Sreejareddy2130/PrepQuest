package com.prepquest.config;

import com.prepquest.entity.AptitudeQuestion;
import com.prepquest.entity.CodingQuestion;
import com.prepquest.entity.Task;
import com.prepquest.entity.User;
import com.prepquest.repository.AptitudeQuestionRepository;
import com.prepquest.repository.CodingQuestionRepository;
import com.prepquest.repository.TaskRepository;
import com.prepquest.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Random;

// @Component
// @RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final UserRepository userRepository;
    private final AptitudeQuestionRepository aptitudeQuestionRepository;
    private final CodingQuestionRepository codingQuestionRepository;
    private final TaskRepository taskRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) {
        try {
            if (userRepository.count() == 0) {
                initializeUsers();
                initializeAptitudeQuestions();
                initializeCodingQuestions();
                initializeTasks();
                System.out.println("✓ Sample data initialized successfully");
            }
        } catch (Exception e) {
            System.out.println("⚠ Data initialization skipped: " + e.getMessage());
        }
    }
    
    private void initializeUsers() {
        User admin = new User();
        admin.setUsername("admin");
        admin.setEmail("admin@prepquest.com");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setRole(User.Role.ADMIN);
        admin.setTotalScore(100);
        userRepository.save(admin);
        
        User sreejareddy = new User();
        sreejareddy.setUsername("sreejareddy");
        sreejareddy.setEmail("sreejareddy8639@gmail.com");
        sreejareddy.setPassword(passwordEncoder.encode("123456"));
        sreejareddy.setRole(User.Role.USER);
        sreejareddy.setTotalScore(0);
        userRepository.save(sreejareddy);
        
        User user1 = new User();
        user1.setUsername("john");
        user1.setEmail("john@example.com");
        user1.setPassword(passwordEncoder.encode("password123"));
        user1.setRole(User.Role.USER);
        user1.setTotalScore(50);
        userRepository.save(user1);
        
        User user2 = new User();
        user2.setUsername("jane");
        user2.setEmail("jane@example.com");
        user2.setPassword(passwordEncoder.encode("password123"));
        user2.setRole(User.Role.USER);
        user2.setTotalScore(75);
        userRepository.save(user2);
        
        System.out.println("Sample users initialized");
    }
    
    private void initializeQuestions() {
        User admin = userRepository.findByUsername("admin").orElse(null);
        if (admin == null) return;
        
        Question aptitude1 = new Question();
        aptitude1.setTitle("Number Series");
        aptitude1.setDescription("What comes next in the series: 2, 4, 8, 16, ?");
        aptitude1.setType(Question.QuestionType.APTITUDE);
        aptitude1.setCorrectAnswer("32");
        aptitude1.setExplanation("Each number is double the previous number. 16 * 2 = 32");
        aptitude1.setDifficulty(1);
        aptitude1.setCreatedBy(admin);
        questionRepository.save(aptitude1);
        
        Question aptitude2 = new Question();
        aptitude2.setTitle("Logical Reasoning");
        aptitude2.setDescription("If all cats are animals, and some animals are pets, which of the following must be true?");
        aptitude2.setType(Question.QuestionType.APTITUDE);
        aptitude2.setCorrectAnswer("Some cats may be pets");
        aptitude2.setExplanation("Since all cats are animals and some animals are pets, it's possible that some cats are pets, but not guaranteed.");
        aptitude2.setDifficulty(2);
        aptitude2.setCreatedBy(admin);
        questionRepository.save(aptitude2);
        
        Question coding1 = new Question();
        coding1.setTitle("Array Sum");
        coding1.setDescription("Write a function to find the sum of all elements in an array.");
        coding1.setType(Question.QuestionType.CODING);
        coding1.setCorrectAnswer("function sumArray(arr) {\n  return arr.reduce((sum, num) => sum + num, 0);\n}");
        coding1.setExplanation("Use the reduce method to iterate through the array and accumulate the sum.");
        coding1.setDifficulty(1);
        coding1.setCreatedBy(admin);
        questionRepository.save(coding1);
        
        Question coding2 = new Question();
        coding2.setTitle("Palindrome Check");
        coding2.setDescription("Write a function to check if a string is a palindrome.");
        coding2.setType(Question.QuestionType.CODING);
        coding2.setCorrectAnswer("function isPalindrome(str) {\n  const reversed = str.split('').reverse().join('');\n  return str === reversed;\n}");
        coding2.setExplanation("Reverse the string and compare it with the original string.");
        coding2.setDifficulty(2);
        coding2.setCreatedBy(admin);
        questionRepository.save(coding2);
        
        Question aptitude3 = new Question();
        aptitude3.setTitle("Percentage Problem");
        aptitude3.setDescription("A student scored 75% marks out of 800. How many marks did the student score?");
        aptitude3.setType(Question.QuestionType.APTITUDE);
        aptitude3.setCorrectAnswer("600");
        aptitude3.setExplanation("75% of 800 = (75/100) * 800 = 600");
        aptitude3.setDifficulty(2);
        aptitude3.setCreatedBy(admin);
        questionRepository.save(aptitude3);
        
        Question coding3 = new Question();
        coding3.setTitle("Factorial");
        coding3.setDescription("Write a function to calculate the factorial of a number.");
        coding3.setType(Question.QuestionType.CODING);
        coding3.setCorrectAnswer("function factorial(n) {\n  if (n <= 1) return 1;\n  return n * factorial(n - 1);\n}");
        coding3.setExplanation("Use recursion to multiply the number by the factorial of the number minus one.");
        coding3.setDifficulty(3);
        coding3.setCreatedBy(admin);
        questionRepository.save(coding3);
        
        Question aptitude4 = new Question();
        aptitude4.setTitle("Time & Distance");
        aptitude4.setDescription("A car travels 60 km in 1 hour. How much time will it take to travel 180 km?");
        aptitude4.setType(Question.QuestionType.APTITUDE);
        aptitude4.setCorrectAnswer("3 hours");
        aptitude4.setExplanation("Speed = 60 km/hr. Time = Distance/Speed = 180/60 = 3 hours");
        aptitude4.setDifficulty(1);
        aptitude4.setCreatedBy(admin);
        questionRepository.save(aptitude4);
        
        Question aptitude5 = new Question();
        aptitude5.setTitle("Average Problem");
        aptitude5.setDescription("The average of 5 numbers is 20. If one number is 30, what is the sum of remaining 4 numbers?");
        aptitude5.setType(Question.QuestionType.APTITUDE);
        aptitude5.setCorrectAnswer("70");
        aptitude5.setExplanation("Sum of 5 numbers = 20 * 5 = 100. Sum of 4 remaining = 100 - 30 = 70");
        aptitude5.setDifficulty(2);
        aptitude5.setCreatedBy(admin);
        questionRepository.save(aptitude5);
        
        Question coding4 = new Question();
        coding4.setTitle("Prime Number Check");
        coding4.setDescription("Write a function to check if a number is prime.");
        coding4.setType(Question.QuestionType.CODING);
        coding4.setCorrectAnswer("function isPrime(n) {\n  if (n <= 1) return false;\n  for (let i = 2; i <= Math.sqrt(n); i++) {\n    if (n % i === 0) return false;\n  }\n  return true;\n}");
        coding4.setExplanation("Check if number is divisible by any number up to its square root.");
        coding4.setDifficulty(2);
        coding4.setCreatedBy(admin);
        questionRepository.save(coding4);
        
        Question coding5 = new Question();
        coding5.setTitle("Reverse String");
        coding5.setDescription("Write a function to reverse a string.");
        coding5.setType(Question.QuestionType.CODING);
        coding5.setCorrectAnswer("function reverseString(str) {\n  return str.split('').reverse().join('');\n}");
        coding5.setExplanation("Split string into array, reverse it, and join back into string.");
        coding5.setDifficulty(1);
        coding5.setCreatedBy(admin);
        questionRepository.save(coding5);
        
        Question aptitude6 = new Question();
        aptitude6.setTitle("Simple Interest");
        aptitude6.setDescription("Calculate simple interest on $1000 at 5% per annum for 2 years.");
        aptitude6.setType(Question.QuestionType.APTITUDE);
        aptitude6.setCorrectAnswer("$100");
        aptitude6.setExplanation("SI = (P × R × T) / 100 = (1000 × 5 × 2) / 100 = 100");
        aptitude6.setDifficulty(1);
        aptitude6.setCreatedBy(admin);
        questionRepository.save(aptitude6);
        
        Question coding6 = new Question();
        coding6.setTitle("Array Sorting");
        coding6.setDescription("Write a function to sort an array in ascending order.");
        coding6.setType(Question.QuestionType.CODING);
        coding6.setCorrectAnswer("function sortArray(arr) {\n  return arr.sort((a, b) => a - b);\n}");
        coding6.setExplanation("Use the sort method with a comparison function for numeric sorting.");
        coding6.setDifficulty(1);
        coding6.setCreatedBy(admin);
        questionRepository.save(coding6);
        
        Question aptitude7 = new Question();
        aptitude7.setTitle("Ratio & Proportion");
        aptitude7.setDescription("If 3:5 = 12:x, find the value of x.");
        aptitude7.setType(Question.QuestionType.APTITUDE);
        aptitude7.setCorrectAnswer("20");
        aptitude7.setExplanation("3/5 = 12/x => x = (12 × 5) / 3 = 20");
        aptitude7.setDifficulty(2);
        aptitude7.setCreatedBy(admin);
        questionRepository.save(aptitude7);
        
        Question coding7 = new Question();
        coding7.setTitle("Count Vowels");
        coding7.setDescription("Write a function to count the number of vowels in a string.");
        coding7.setType(Question.QuestionType.CODING);
        coding7.setCorrectAnswer("function countVowels(str) {\n  return (str.match(/[aeiou]/gi) || []).length;\n}");
        coding7.setExplanation("Use regex to match all vowels (case-insensitive) and count them.");
        coding7.setDifficulty(1);
        coding7.setCreatedBy(admin);
        questionRepository.save(coding7);
        
        Question coding8 = new Question();
        coding8.setTitle("Binary Search");
        coding8.setDescription("Implement binary search algorithm.");
        coding8.setType(Question.QuestionType.CODING);
        coding8.setCorrectAnswer("function binarySearch(arr, target) {\n  let left = 0, right = arr.length - 1;\n  while (left <= right) {\n    const mid = Math.floor((left + right) / 2);\n    if (arr[mid] === target) return mid;\n    if (arr[mid] < target) left = mid + 1;\n    else right = mid - 1;\n  }\n  return -1;\n}");
        coding8.setExplanation("Search in sorted array by dividing search space in half each time.");
        coding8.setDifficulty(3);
        coding8.setCreatedBy(admin);
        questionRepository.save(coding8);
        
        
        System.out.println("Sample questions initialized");
    }
    
    private void initializeTasks() {
        // Try to find any user, or skip if no users exist
        if (userRepository.count() == 0) {
            return;
        }
        
        // Get the first user
        User user = userRepository.findAll().get(0);
        
        if (taskRepository.count() > 0) {
            return; // Tasks already exist
        }
        
        Task task1 = Task.builder()
                .title("Solve Aptitude Problems")
                .description("Complete 10 aptitude problems related to number series and logic")
                .completed(false)
                .status(Task.Status.PENDING)
                .priority(Task.Priority.HIGH)
                .rewardPoints(50)
                .user(user)
                .build();
        taskRepository.save(task1);
        
        Task task2 = Task.builder()
                .title("Review Java Concepts")
                .description("Study and revise OOPS concepts, Collections, and Streams in Java")
                .completed(true)
                .status(Task.Status.COMPLETED)
                .priority(Task.Priority.MEDIUM)
                .rewardPoints(40)
                .user(user)
                .build();
        taskRepository.save(task2);
        
        Task task3 = Task.builder()
                .title("Practice Coding Questions")
                .description("Solve LeetCode medium level array and string problems")
                .completed(false)
                .status(Task.Status.IN_PROGRESS)
                .priority(Task.Priority.HIGH)
                .rewardPoints(75)
                .user(user)
                .build();
        taskRepository.save(task3);
        
        Task task4 = Task.builder()
                .title("Take Full Length Test")
                .description("Complete a 3-hour full length mock test to evaluate performance")
                .completed(false)
                .status(Task.Status.PENDING)
                .priority(Task.Priority.HIGH)
                .rewardPoints(100)
                .user(user)
                .build();
        taskRepository.save(task4);
        
        Task task5 = Task.builder()
                .title("Debug JavaScript Issues")
                .description("Fix async/await issues and implement proper error handling")
                .completed(true)
                .status(Task.Status.COMPLETED)
                .priority(Task.Priority.LOW)
                .rewardPoints(30)
                .user(user)
                .build();
        taskRepository.save(task5);
        
        // More sample tasks
        Task task6 = Task.builder()
                .title("SQL Query Optimization")
                .description("Optimize database queries and implement indexing strategies")
                .completed(false)
                .status(Task.Status.PENDING)
                .priority(Task.Priority.MEDIUM)
                .rewardPoints(60)
                .user(user)
                .build();
        taskRepository.save(task6);
        
        Task task7 = Task.builder()
                .title("System Design Review")
                .description("Learn and practice system design patterns for scalable applications")
                .completed(false)
                .status(Task.Status.PENDING)
                .priority(Task.Priority.MEDIUM)
                .rewardPoints(80)
                .user(user)
                .build();
        taskRepository.save(task7);
        
        System.out.println("Sample tasks initialized");
    }
}
