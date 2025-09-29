import java.util.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;

public class FitBuddyGymApp {
    private static final Scanner sc = new Scanner(System.in);
    private static final Map<String, User> userDatabase = new HashMap<>();
    private static User currentUser = null;

    static void welcomemethod() {
        final String RESET = "\u001B[0m";
        final String BLUE = "\u001B[34m";
        int n = 5;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i == 1 || j == 1 || i == 3) {
                    System.out.print(BLUE + "* " + RESET);
                } else {
                    System.out.print("  ");
                }
            }
            System.out.print("   ");

            for (int j = 1; j <= 5; j++) {
                if (i == 1 || j == 3 || i == 5) {
                    System.out.print(BLUE + "* " + RESET);
                } else {
                    System.out.print("  ");
                }
            }
            System.out.print("   ");

            for (int j = 1; j <= 5; j++) {
                if (i == 1 || j == 3) {
                    System.out.print(BLUE + "* " + RESET);
                } else {
                    System.out.print("  ");
                }
            }
            System.out.print("   ");

            for (int j = 1; j <= 5; j++) {
                if (i == 1 || i == 3 || i == 5 || j == 5 || j == 1) {
                    System.out.print(BLUE + "* " + RESET);
                } else {
                    System.out.print("  ");
                }
            }
            System.out.print("   ");

            for (int j = 1; j <= 4; j++) {
                if (j == 1 || i == 5 || j == 4) {
                    System.out.print(BLUE + "* " + RESET);
                } else {
                    System.out.print("  ");
                }
            }
            System.out.print("   ");

            for (int j = 1; j <= 4; j++) {
                if (j == 1 || i == 5 || j == 4 || i == 1) {
                    System.out.print(BLUE + "* " + RESET);
                } else {
                    System.out.print("  ");
                }
            }
            System.out.print("  ");
            for (int j = 1; j <= 4; j++) {
                if (j == 1 || i == 5 || j == 4 || i == 1) {
                    System.out.print(BLUE + "* " + RESET);
                } else {
                    System.out.print("  ");
                }
            }
            System.out.print("   ");

            for (int j = 1; j <= 5; j++) {
                if ((i == j && i <= 3) || (i + j == n + 1 && i <= 3) || (j == 3 && i > 3)) {
                    System.out.print(BLUE + "* " + RESET);
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }
        System.out.println();
        System.out.println("                                                                        ⏳   CONSISTENCY AND DISCIPLINE BIRTHS SUCCESS  ");
    }

    public static void main(String[] args) {
        welcomemethod();

        while (true) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("💪 WELCOME TO FITBUDDY GYM APP 💪");
            System.out.println("=".repeat(50));
            System.out.println("1️⃣ Register");
            System.out.println("2️⃣ Login");
            System.out.println("3️⃣ Forgot Password");
            System.out.println("4️⃣ Exit");
            System.out.print("👉 Choose an option: ");

            int choice = getIntInput();
            switch (choice) {
                case 1 -> registerUser();
                case 2 -> loginUser();
                case 3 -> forgotPassword();
                case 4 -> {
                    System.out.println("👋 Thank you for using FitBuddy Gym App! Stay Fit!");
                    sc.close();
                    return;
                }
                default -> System.out.println("⚠️ Invalid choice. Please try again.");
            }
        }
    }

    // ========================= REGISTER =========================
    private static void registerUser() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("📝 REGISTER NEW USER");
        System.out.println("=".repeat(50));

        System.out.print("👤 Enter Username (letters only, min 4 chars): ");
        String username = sc.nextLine().trim();
        if (!username.matches("^[A-Za-z]{4,}$")) {
            System.out.println("⚠️ Username must be at least 4 characters and contain only letters (A–Z, a–z).");
            return;
        }

        if (userDatabase.containsKey(username)) {
            System.out.println("⚠️ Username already exists. Try a different one.");
            return;
        }

        System.out.print("🔑 Enter Password (min 6 chars, must include special symbol): ");
        String password = sc.nextLine();
        if (password.length() < 6 || !password.matches(".*[^A-Za-z0-9].*")) {
            System.out.println("⚠️ Password must be at least 6 characters and contain at least one special symbol (!,@,#,$, etc).");
            return;
        }

        System.out.print("🎂 Enter Age (must be >= 15): ");
        int age = getIntInput();
        if (age < 15) {
            System.out.println("⚠️ Age must be 15 or older.");
            return;
        }

        System.out.print("📱 Enter Phone Number (10 digits, start with 6/7/8/9): ");
        String phone = sc.nextLine().trim();
        if (!phone.matches("^[6-9]\\d{9}$")) {
            System.out.println("⚠️ Invalid phone number. Must be 10 digits and start with 6/7/8/9.");
            return;
        }

        System.out.print("⚖️ Enter Weight (kg): ");
        double weight = getDoubleInput();

        System.out.print("📏 Enter Height (m): ");
        double height = getDoubleInput();

        User newUser = new User(username, password, age, weight, height, phone);
        userDatabase.put(username, newUser);

        System.out.println("✅ Registration successful! You can now login.");
    }

    // ========================= LOGIN =========================
    private static void loginUser() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🔑 LOGIN");
        System.out.println("=".repeat(50));

        System.out.print("👤 Enter Username: ");
        String username = sc.nextLine();

        System.out.print("🔑 Enter Password: ");
        String password = sc.nextLine();

        User user = userDatabase.get(username);
        if (user != null && user.verifyPassword(password)) {
            currentUser = user;
            System.out.println("✅ Login successful! Welcome " + username + "!");
            userMenu();
        } else {
            System.out.println("❌ Invalid username or password.");
        }
    }

    // ========================= FORGOT PASSWORD =========================
    private static void forgotPassword() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🔁 FORGOT PASSWORD");
        System.out.println("=".repeat(50));
        System.out.print("📱 Enter your registered phone number: ");
        String phone = sc.nextLine().trim();

        User found = null;
        for (User u : userDatabase.values()) {
            if (u.getPhone().equals(phone)) {
                found = u;
                break;
            }
        }

        if (found == null) {
            System.out.println("⚠️ No user found with this phone number.");
            return;
        }

        String otp = generateOtp();
        System.out.println("📩 OTP sent to " + phone + " (simulated): " + otp);

        System.out.print("🔑 Enter OTP: ");
        String enteredOtp = sc.nextLine().trim();

        if (!otp.equals(enteredOtp)) {
            System.out.println("❌ Invalid OTP. Password reset failed.");
            return;
        }

        System.out.print("🔑 Enter New Password (min 6 chars, must include special symbol): ");
        String newPassword = sc.nextLine();
        if (newPassword.length() < 6 || !newPassword.matches(".*[^A-Za-z0-9].*")) {
            System.out.println("⚠️ Password must be at least 6 characters and contain at least one special symbol.");
            return;
        }

        found.setPassword(newPassword);
        System.out.println("✅ Password reset successful! You can now login.");
    }

    private static String generateOtp() {
        int val = 1000 + new Random().nextInt(9000);
        return String.valueOf(val);
    }

    // ========================= USER MENU =========================
    private static void userMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("👤 USER DASHBOARD - " + currentUser.getUsername());
            System.out.println("=".repeat(50));
            System.out.println("1️⃣ View Profile");
            System.out.println("2️⃣ BMI Calculator");
            System.out.println("3️⃣ Log Workout");
            System.out.println("4️⃣ Goal Management");
            System.out.println("5️⃣ Progress Reports");
            System.out.println("6️⃣ Logout");
            System.out.print("👉 Choose an option: ");

            int choice = getIntInput();
            switch (choice) {
                case 1 -> currentUser.viewProfile();
                case 2 -> bmiCalculator();
                case 3 -> logWorkout();
                case 4 -> goalMenu();
                case 5 -> progressReports();
                case 6 -> {
                    System.out.println("👋 Logged out successfully.");
                    currentUser = null;
                    return;
                }
                default -> System.out.println("⚠️ Invalid choice. Try again.");
            }
        }
    }

    // ========================= BMI CALCULATOR =========================
    private static void bmiCalculator() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("⚖️ BMI CALCULATOR");
        System.out.println("=".repeat(50));

        System.out.print("⚖️ Enter Weight (kg): ");
        double weight = getDoubleInput();

        System.out.print("📏 Enter Height (m): ");
        double height = getDoubleInput();

        double bmi = weight / (height * height);
        System.out.printf("📊 Your BMI is: %.2f\n", bmi);

        String category;
        if (bmi < 18.5) category = "Underweight";
        else if (bmi < 25) category = "Normal weight";
        else if (bmi < 30) category = "Overweight";
        else category = "Obese";

        System.out.println("📌 Category: " + category);

        currentUser.addBMIRecord(new BMIRecord(weight, height, bmi));

        // Membership plan selection
        System.out.println("\n💳 Choose Membership Plan:");
        System.out.println("1. 1 Month");
        System.out.println("2. 3 Months");
        System.out.println("3. 6 Months");
        System.out.println("4. 12 Months");
        System.out.print("👉 Enter your choice: ");
        int planChoice = getIntInput();

        String plan = switch (planChoice) {
            case 1 -> "1 Month";
            case 2 -> "3 Months";
            case 3 -> "6 Months";
            case 4 -> "12 Months";
            default -> "No plan selected";
        };
        currentUser.setMembershipPlan(plan);
        System.out.println("✅ You have chosen: " + plan + " Membership.");
    }

    // ========================= LOG WORKOUT =========================
    private static void logWorkout() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🏋️ WORKOUT LOG");
        System.out.println("=".repeat(50));

        String[] exerciseTypes = {"Cardio", "Strength", "Yoga", "HIIT", "Cycling", "Swimming"};
        System.out.println("Available Exercise Types:");
        for (int i = 0; i < exerciseTypes.length; i++) {
            System.out.println((i + 1) + ". " + exerciseTypes[i]);
        }
        System.out.print("👉 Choose Exercise Type (1-" + exerciseTypes.length + "): ");
        int choice = getIntInput();
        if (choice < 1 || choice > exerciseTypes.length) {
            System.out.println("⚠️ Invalid choice.");
            return;
        }
        String workoutType = exerciseTypes[choice - 1];

        System.out.print("⏱️ Enter Duration (minutes): ");
        int duration = getIntInput();

        currentUser.addWorkout(new Workout(workoutType, duration));
        System.out.println("✅ Workout logged successfully!");
    }

    // ========================= GOAL MENU =========================
    private static void goalMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("🎯 GOAL MANAGEMENT");
            System.out.println("=".repeat(50));
            System.out.println("1️⃣ View Goals");
            System.out.println("2️⃣ Add Goal");
            System.out.println("3️⃣ Mark Goal as Completed");
            System.out.println("4️⃣ Delete Goal");
            System.out.println("5️⃣ Back to Dashboard");
            System.out.print("👉 Choose an option: ");

            int choice = getIntInput();
            switch (choice) {
                case 1 -> currentUser.viewGoals();
                case 2 -> {
                    System.out.print("🎯 Enter Goal Description: ");
                    String description = sc.nextLine();
                    currentUser.addGoal(new Goal(description));
                    System.out.println("✅ Goal added successfully!");
                }
                case 3 -> {
                    currentUser.viewGoals();
                    System.out.print("Enter Goal Number to mark as Completed: ");
                    int goalIndex = getIntInput() - 1;
                    currentUser.completeGoal(goalIndex);
                }
                case 4 -> {
                    currentUser.viewGoals();
                    System.out.print("Enter Goal Number to Delete: ");
                    int delIndex = getIntInput() - 1;
                    currentUser.deleteGoal(delIndex);
                }
                case 5 -> {
                    return;
                }
                default -> System.out.println("⚠️ Invalid choice.");
            }
        }
    }

    // ========================= PROGRESS REPORTS =========================
    private static void progressReports() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("📊 PROGRESS REPORTS");
        System.out.println("=".repeat(50));
        currentUser.showBMIProgress();
    }

    // ========================= INPUT VALIDATION =========================
    private static int getIntInput() {
        while (true) {
            try {
                String line = sc.nextLine();
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.print("⚠️ Invalid input. Enter a number: ");
            }
        }
    }

    private static double getDoubleInput() {
        while (true) {
            try {
                String line = sc.nextLine();
                return Double.parseDouble(line.trim());
            } catch (NumberFormatException e) {
                System.out.print("⚠️ Invalid input. Enter a valid number: ");
            }
        }
    }
}

// ========================= USER CLASS =========================
class User {
    private final String username;
    private String passwordHash;
    private final int age;
    private final double height;
    private final String phone;
    private String membershipPlan = "No plan selected";
    private final List<BMIRecord> bmiHistory = new ArrayList<>();
    private final List<Workout> workouts = new ArrayList<>();
    private final List<Goal> goals = new ArrayList<>();

    public User(String username, String password, int age, double weight, double height, String phone) {
        this.username = username;
        this.passwordHash = hashPassword(password);
        this.age = age;
        this.height = height;
        this.phone = phone;
        addBMIRecord(new BMIRecord(weight, height, weight / (height * height)));
    }

    public String getUsername() { return username; }
    public String getPhone() { return phone; }

    public void setPassword(String newPassword) {
        this.passwordHash = hashPassword(newPassword);
    }

    public void setMembershipPlan(String plan) {
        this.membershipPlan = plan;
    }

    public void viewProfile() {
        System.out.println("\n👤 USER PROFILE");
        System.out.println("=".repeat(50));
        System.out.println("Username: " + username);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height + " m");
        System.out.println("Phone: " + phone);
        System.out.println("Membership Plan: " + membershipPlan);
        System.out.println("BMI Records: " + bmiHistory.size());
        System.out.println("Workouts Logged: " + workouts.size());
        if (!workouts.isEmpty()) {
            System.out.println("\n🏋️ Recent Workouts:");
            int start = Math.max(0, workouts.size() - 5);
            for (int i = workouts.size() - 1; i >= start; i--) {
                System.out.println(" - " + workouts.get(i));
            }
        }
        System.out.println("Goals Set: " + goals.size());
    }

    public boolean verifyPassword(String password) {
        return passwordHash.equals(hashPassword(password));
    }

    public void addBMIRecord(BMIRecord record) { bmiHistory.add(record); }
    public List<BMIRecord> getBmiHistory() { return Collections.unmodifiableList(bmiHistory); }

    public void addWorkout(Workout workout) { workouts.add(workout); }
    public void addGoal(Goal goal) { goals.add(goal); }

    public void viewGoals() {
        if (goals.isEmpty()) {
            System.out.println("⚠️ No goals set yet.");
            return;
        }
        System.out.println("\n🎯 Goals:");
        for (int i = 0; i < goals.size(); i++) {
            System.out.println((i + 1) + ". " + goals.get(i));
        }
    }

    public void completeGoal(int index) {
        if (index >= 0 && index < goals.size()) {
            goals.get(index).markCompleted();
            System.out.println("✅ Goal marked as completed!");
        } else {
            System.out.println("⚠️ Invalid goal index.");
        }
    }

    public void deleteGoal(int index) {
        if (index >= 0 && index < goals.size()) {
            goals.remove(index);
            System.out.println("🗑️ Goal deleted successfully.");
        } else {
            System.out.println("⚠️ Invalid goal index.");
        }
    }

    public void showBMIProgress() {
        if (bmiHistory.size() < 2) {
            System.out.println("📝 Need at least 2 BMI records to show progress.");
            return;
        }
        BMIRecord first = bmiHistory.get(0);
        BMIRecord latest = bmiHistory.get(bmiHistory.size() - 1);

        double bmiChange = latest.getBmi() - first.getBmi();
        double weightChange = latest.getWeight() - first.getWeight();

        System.out.println("📊 Progress Summary:");
        System.out.println("First Record: " + first.getDate() + " - BMI: " + String.format("%.1f", first.getBmi()));
        System.out.println("Latest Record: " + latest.getDate() + " - BMI: " + String.format("%.1f", latest.getBmi()));
        System.out.println("BMI Change: " + (bmiChange >= 0 ? "+" : "") + String.format("%.1f", bmiChange));
        System.out.println("Weight Change: " + (weightChange >= 0 ? "+" : "") + String.format("%.1f", weightChange) + " kg");

        if (bmiChange < 0) System.out.println("✅ Great progress! You have reduced your BMI.");
        else if (bmiChange > 0) System.out.println("⚠️ Your BMI has increased. Keep an eye on your diet and workouts.");
        else System.out.println("ℹ️ Your BMI has remained stable.");
    }

    // Password hashing with SHA-256
    private static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) hexString.append(String.format("%02x", b));
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("⚠️ Error hashing password.", e);
        }
    }
}

// ========================= SUPPORTING CLASSES =========================
class BMIRecord {
    private final double weight;
    private final double height;
    private final double bmi;
    private final LocalDate date;

    public BMIRecord(double weight, double height, double bmi) {
        this.weight = weight;
        this.height = height;
        this.bmi = bmi;
        this.date = LocalDate.now();
    }

    public double getWeight() { return weight; }
    public double getHeight() { return height; }
    public double getBmi() { return bmi; }
    public LocalDate getDate() { return date; }
}

class Workout {
    private final String type;
    private final int duration;
    private final LocalDate date;

    public Workout(String type, int duration) {
        this.type = type;
        this.duration = duration;
        this.date = LocalDate.now();
    }

    @Override
    public String toString() {
        return type + " - " + duration + " mins (" + date + ")";
    }
}

class Goal {
    private final String description;
    private boolean completed;

    public Goal(String description) {
        this.description = description;
        this.completed = false;
    }

    public void markCompleted() { this.completed = true; }

    @Override
    public String toString() {
        return description + (completed ? " ✅ (Completed)" : " ⏳ (In Progress)");
    }
}
