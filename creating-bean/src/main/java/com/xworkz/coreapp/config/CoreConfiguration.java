package com.xworkz.coreapp.config;

import com.xworkz.coreapp.dto.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
@ComponentScan(basePackages = "com.xworkz.coreapp")
public class CoreConfiguration {

    public CoreConfiguration() {
        System.out.println("CoreConfiguration cons is invoked");
    }

    @Bean("person")
    List<PersonDetailsDTO> getPersonDetails() {

        List<PersonDetailsDTO> list = new ArrayList<PersonDetailsDTO>();

        list.add(new PersonDetailsDTO(1, "veeresh", "kg", 23, 7852458796l, 'm', "15/01/2002", "tumkur"));
        list.add(new PersonDetailsDTO(2, "shashank", "sv", 22, 9620221944l, 'm', "16/06/2003", "bangalore"));
        list.add(new PersonDetailsDTO(3, "chethan", "r", 22, 9648897586l, 'm', "15/08/2003", "mandya"));
        list.add(new PersonDetailsDTO(4, "suraj", "km", 20, 7871392116l, 'm', "15/04/2004", "tumkur"));
        list.add(new PersonDetailsDTO(5, "ramesh", "s", 25, 9845123456l, 'm', "10/02/2000", "mysore"));
        list.add(new PersonDetailsDTO(6, "suresh", "p", 24, 9916123456l, 'm', "12/06/2001", "hassan"));
        list.add(new PersonDetailsDTO(7, "mahesh", "k", 26, 8971547896l, 'm', "18/03/1999", "davanagere"));
        list.add(new PersonDetailsDTO(8, "arun", "m", 23, 9448123456l, 'm', "05/07/2002", "shivamogga"));
        list.add(new PersonDetailsDTO(9, "kiran", "h", 22, 9535123456l, 'm', "22/09/2003", "chitradurga"));
        list.add(new PersonDetailsDTO(10, "manjunath", "g", 24, 9123456789l, 'm', "11/11/2001", "bangalore"));
        list.add(new PersonDetailsDTO(11, "santosh", "b", 25, 9980147852l, 'm', "09/04/2000", "tumkur"));
        list.add(new PersonDetailsDTO(12, "naveen", "t", 23, 7896541230l, 'm', "03/06/2002", "mysore"));
        list.add(new PersonDetailsDTO(13, "abhi", "v", 21, 8095123678l, 'm', "19/01/2004", "bidadi"));
        list.add(new PersonDetailsDTO(14, "varun", "d", 22, 7412589630l, 'm', "25/05/2003", "mandya"));
        list.add(new PersonDetailsDTO(15, "yogesh", "n", 24, 6362458796l, 'm', "30/09/2001", "bangalore"));

        return list;
    }

    @Bean("employees")
    List<EmployeeDTO> getEmployeeDetails() {

        List<EmployeeDTO> list = new ArrayList<>();

        list.add(new EmployeeDTO(1, "arun", "it", "developer", 35000, 9876543210l, "arun@gmail.com", "bangalore"));
        list.add(new EmployeeDTO(2, "mahesh", "hr", "hr assistant", 28000, 9876543211l, "mahesh@gmail.com", "mysore"));
        list.add(new EmployeeDTO(3, "ramesh", "finance", "accountant", 30000, 9876543212l, "ramesh@gmail.com", "hubli"));
        list.add(new EmployeeDTO(4, "kiran", "it", "tester", 32000, 9876543213l, "kiran@gmail.com", "tumkur"));
        list.add(new EmployeeDTO(5, "santosh", "admin", "admin staff", 25000, 9876543214l, "santosh@gmail.com", "davanagere"));
        list.add(new EmployeeDTO(6, "vikas", "marketing", "executive", 27000, 9876543215l, "vikas@gmail.com", "shivamogga"));
        list.add(new EmployeeDTO(7, "praveen", "sales", "sales rep", 26000, 9876543216l, "praveen@gmail.com", "mangalore"));
        list.add(new EmployeeDTO(8, "sunil", "support", "tech support", 24000, 9876543217l, "sunil@gmail.com", "belgaum"));
        list.add(new EmployeeDTO(9, "naveen", "it", "developer", 36000, 9876543218l, "naveen@gmail.com", "bangalore"));
        list.add(new EmployeeDTO(10, "manoj", "finance", "auditor", 31000, 9876543219l, "manoj@gmail.com", "mysore"));
        list.add(new EmployeeDTO(11, "suresh", "hr", "recruiter", 29500, 9876543220l, "suresh@gmail.com", "tumkur"));
        list.add(new EmployeeDTO(12, "ganesh", "admin", "office staff", 23000, 9876543221l, "ganesh@gmail.com", "bellary"));
        list.add(new EmployeeDTO(13, "jagadeesh", "it", "developer", 38000, 9876543222l, "jagadeesh@gmail.com", "bangalore"));
        list.add(new EmployeeDTO(14, "ravi", "sales", "sales rep", 26500, 9876543223l, "ravi@gmail.com", "mandya"));
        list.add(new EmployeeDTO(15, "shiva", "marketing", "executive", 27500, 9876543224l, "shiva@gmail.com", "hassan"));

        return list;
    }

    @Bean("students")
    List<StudentDTO> getStudentDetails() {

        List<StudentDTO> list = new ArrayList<>();

        list.add(new StudentDTO(1, "arun", "bca", 3, 20, 9876543210l, "arun@gmail.com", "bangalore"));
        list.add(new StudentDTO(2, "rahul", "bcom", 2, 19, 9876543211l, "rahul@gmail.com", "mysore"));
        list.add(new StudentDTO(3, "suresh", "ba", 1, 18, 9876543212l, "suresh@gmail.com", "hubli"));
        list.add(new StudentDTO(4, "madhu", "bsc", 3, 20, 9876543213l, "madhu@gmail.com", "tumkur"));
        list.add(new StudentDTO(5, "priya", "bba", 2, 19, 9876543214l, "priya@gmail.com", "davanagere"));
        list.add(new StudentDTO(6, "sahana", "bca", 1, 18, 9876543215l, "sahana@gmail.com", "mandya"));
        list.add(new StudentDTO(7, "manu", "bcom", 3, 20, 9876543216l, "manu@gmail.com", "hassan"));
        list.add(new StudentDTO(8, "rohit", "ba", 2, 19, 9876543217l, "rohit@gmail.com", "mangalore"));
        list.add(new StudentDTO(9, "kavya", "bsc", 1, 18, 9876543218l, "kavya@gmail.com", "bangalore"));
        list.add(new StudentDTO(10, "deepak", "bba", 3, 21, 9876543219l, "deepak@gmail.com", "mysore"));
        list.add(new StudentDTO(11, "rajesh", "bcom", 2, 19, 9876543220l, "rajesh@gmail.com", "shimoga"));
        list.add(new StudentDTO(12, "hemanth", "ba", 3, 20, 9876543221l, "hemanth@gmail.com", "haveri"));
        list.add(new StudentDTO(13, "nikhil", "bca", 2, 19, 9876543222l, "nikhil@gmail.com", "udupi"));
        list.add(new StudentDTO(14, "anusha", "bsc", 1, 18, 9876543223l, "anusha@gmail.com", "bellary"));
        list.add(new StudentDTO(15, "varun", "ba", 2, 19, 9876543224l, "varun@gmail.com", "bidar"));

        return list;
    }

    @Bean("products")
    List<ProductDTO> getProductDetails() {

        List<ProductDTO> list = new ArrayList<>();

        list.add(new ProductDTO(1, "rice", "india gate", 120, 50, "grocery", "2024-02-01", "2025-02-01"));
        list.add(new ProductDTO(2, "sugar", "nsl", 45, 40, "grocery", "2024-01-18", "2025-01-18"));
        list.add(new ProductDTO(3, "milk", "nandini", 26, 100, "dairy", "2024-02-10", "2024-02-12"));
        list.add(new ProductDTO(4, "bread", "britania", 35, 30, "bakery", "2024-02-06", "2024-02-10"));
        list.add(new ProductDTO(5, "oil", "fortune", 150, 20, "grocery", "2024-01-20", "2025-01-20"));
        list.add(new ProductDTO(6, "atta", "aashirvaad", 220, 25, "grocery", "2024-01-15", "2025-01-15"));
        list.add(new ProductDTO(7, "biscuits", "parle", 10, 200, "snacks", "2024-01-30", "2025-01-30"));
        list.add(new ProductDTO(8, "tea", "red label", 140, 35, "beverage", "2024-02-05", "2025-02-05"));
        list.add(new ProductDTO(9, "coffee", "bru", 160, 20, "beverage", "2024-02-10", "2025-02-10"));
        list.add(new ProductDTO(10, "noodles", "maggi", 14, 150, "snacks", "2024-01-25", "2025-01-25"));
        list.add(new ProductDTO(11, "soap", "dettol", 40, 60, "personal care", "2024-02-01", "2026-02-01"));
        list.add(new ProductDTO(12, "shampoo", "clinic plus", 3.5, 80, "personal care", "2024-02-12", "2026-02-12"));
        list.add(new ProductDTO(13, "salt", "tata", 22, 50, "grocery", "2024-01-28", "2025-01-28"));
        list.add(new ProductDTO(14, "chocolate", "dairy milk", 40, 100, "snacks", "2024-01-27", "2025-01-27"));
        list.add(new ProductDTO(15, "curd", "nandini", 28, 70, "dairy", "2024-02-10", "2024-02-15"));

        return list;
    }

    @Bean("vehicle")
    List<VehicleDTO> getVehicleDetails() {

        List<VehicleDTO> list = new ArrayList<>();

        list.add(new VehicleDTO(1, "alto", "maruti", "car", "petrol", "white", 350000, "ka02ab1234"));
        list.add(new VehicleDTO(2, "i20", "hyundai", "car", "diesel", "grey", 650000, "ka03cd5678"));
        list.add(new VehicleDTO(3, "nexon", "tata", "car", "petrol", "blue", 900000, "ka04ef9876"));
        list.add(new VehicleDTO(4, "bolero", "mahindra", "car", "diesel", "silver", 750000, "ka05gh3456"));
        list.add(new VehicleDTO(5, "splendor", "hero", "bike", "petrol", "black", 85000, "ka06jk2244"));
        list.add(new VehicleDTO(6, "activa", "honda", "scooter", "petrol", "white", 78000, "ka07lm5567"));
        list.add(new VehicleDTO(7, "scorpio", "mahindra", "car", "diesel", "black", 1500000, "ka08op9988"));
        list.add(new VehicleDTO(8, "creta", "hyundai", "car", "petrol", "red", 1600000, "ka09qr1122"));
        list.add(new VehicleDTO(9, "dzire", "maruti", "car", "petrol", "silver", 700000, "ka10st3344"));
        list.add(new VehicleDTO(10, "fortuner", "toyota", "car", "diesel", "white", 3500000, "ka01uv5566"));
        list.add(new VehicleDTO(11, "pulsar", "bajaj", "bike", "petrol", "blue", 120000, "ka02wx7788"));
        list.add(new VehicleDTO(12, "tiago", "tata", "car", "petrol", "orange", 600000, "ka03yz8899"));
        list.add(new VehicleDTO(13, "swift", "maruti", "car", "petrol", "red", 680000, "ka04ab6677"));
        list.add(new VehicleDTO(14, "wagonr", "maruti", "car", "cng", "white", 550000, "ka05cd7788"));
        list.add(new VehicleDTO(15, "jupiter", "tvs", "scooter", "petrol", "grey", 75000, "ka06ef9988"));

        return list;
    }

    @Bean("book")
    List<BookDTO> getBookDetails() {

        List<BookDTO> list = new ArrayList<>();

        list.add(new BookDTO(1, "java basics", "ramesh", "techpress", 320, 350.0, "programming", "english"));
        list.add(new BookDTO(2, "spring core", "mahesh", "coderhouse", 280, 400.0, "technology", "english"));
        list.add(new BookDTO(3, "html guide", "arun", "webpublications", 150, 200.0, "web", "english"));
        list.add(new BookDTO(4, "css concepts", "kiran", "webpublications", 180, 250.0, "web", "english"));
        list.add(new BookDTO(5, "python intro", "santosh", "learnpress", 350, 450.0, "programming", "english"));
        list.add(new BookDTO(6, "dbms fundamentals", "naveen", "universalbooks", 500, 550.0, "database", "english"));
        list.add(new BookDTO(7, "nodejs basics", "varun", "coderhouse", 270, 380.0, "web", "english"));
        list.add(new BookDTO(8, "reactjs handbook", "abhi", "moderntech", 320, 420.0, "frontend", "english"));
        list.add(new BookDTO(9, "operating system", "gowtham", "eduprint", 450, 600.0, "computer science", "english"));
        list.add(new BookDTO(10, "github guide", "yogesh", "toolpress", 200, 180.0, "tools", "english"));
        list.add(new BookDTO(11, "docker basics", "ravi", "devopsworld", 250, 300.0, "devops", "english"));
        list.add(new BookDTO(12, "kubernetes intro", "suresh", "devopsworld", 310, 500.0, "devops", "english"));
        list.add(new BookDTO(13, "linux admin", "manju", "systempress", 420, 520.0, "system", "english"));
        list.add(new BookDTO(14, "data structures", "chethan", "codepress", 380, 480.0, "programming", "english"));
        list.add(new BookDTO(15, "algorithms", "shashi", "codepress", 390, 500.0, "programming", "english"));

        return list;

    }

    @Bean("customer")
    List<CustomerDTO> getCustomerDetails() {

        List<CustomerDTO> list = new ArrayList<>();

        list.add(new CustomerDTO(1, "ramesh", 23, 9876543210l, "ramesh@gmail.com", "12 main road", "tumkur", "m"));
        list.add(new CustomerDTO(2, "suresh", 25, 9123456789l, "suresh@gmail.com", "5 cross street", "bangalore", "m"));
        list.add(new CustomerDTO(3, "kiran", 22, 9988776655l, "kiran@gmail.com", "8 temple road", "mysore", "m"));
        list.add(new CustomerDTO(4, "arun", 27, 8976543210l, "arun@gmail.com", "3 bus stand road", "mandya", "m"));
        list.add(new CustomerDTO(5, "mahesh", 24, 7896541230l, "mahesh@gmail.com", "6 old fort area", "shivamogga", "m"));
        list.add(new CustomerDTO(6, "naveen", 23, 7412589630l, "naveen@gmail.com", "2 market street", "hassan", "m"));
        list.add(new CustomerDTO(7, "abhi", 21, 6362458796l, "abhi@gmail.com", "10 park road", "chitradurga", "m"));
        list.add(new CustomerDTO(8, "varun", 28, 9123678450l, "varun@gmail.com", "1 temple circle", "tumkur", "m"));
        list.add(new CustomerDTO(9, "manju", 26, 7894561230l, "manju@gmail.com", "4 garden layout", "bangalore", "m"));
        list.add(new CustomerDTO(10, "yogesh", 25, 9547863210l, "yogesh@gmail.com", "15 ring road", "mysore", "m"));
        list.add(new CustomerDTO(11, "chethan", 22, 7895412360l, "chethan@gmail.com", "7 bus depot road", "mandya", "m"));
        list.add(new CustomerDTO(12, "shashi", 29, 9871203654l, "shashi@gmail.com", "3 college road", "bangalore", "m"));
        list.add(new CustomerDTO(13, "suraj", 20, 7871392116l, "suraj@gmail.com", "9 main circle", "tumkur", "m"));
        list.add(new CustomerDTO(14, "veeresh", 23, 7852458796l, "veeresh@gmail.com", "6 mg road", "tumkur", "m"));
        list.add(new CustomerDTO(15, "praveen", 24, 9823456710l, "praveen@gmail.com", "11 bus stop lane", "davangere", "m"));

        return list;
    }
    @Bean("order")
    public List<OrderDTO> getOrderDetails() {

        List<OrderDTO> list = new ArrayList<>();

        list.add(new OrderDTO(1, "arun", "mobile", 1, 15000, "12/01/2025", "online", "placed"));
        list.add(new OrderDTO(2, "kiran", "laptop", 1, 48000, "13/01/2025", "cash", "delivered"));
        list.add(new OrderDTO(3, "megha", "headphones", 2, 2500, "14/01/2025", "online", "shipped"));
        list.add(new OrderDTO(4, "riya", "charger", 1, 700, "14/01/2025", "cash", "placed"));
        list.add(new OrderDTO(5, "suresh", "keyboard", 1, 1200, "15/01/2025", "online", "delivered"));
        list.add(new OrderDTO(6, "pooja", "mouse", 1, 600, "15/01/2025", "online", "placed"));
        list.add(new OrderDTO(7, "nithin", "tv", 1, 32000, "16/01/2025", "cash", "delivered"));
        list.add(new OrderDTO(8, "geetha", "router", 1, 1800, "16/01/2025", "online", "shipped"));
        list.add(new OrderDTO(9, "harsha", "pen drive", 3, 900, "17/01/2025", "cash", "placed"));
        list.add(new OrderDTO(10, "rakesh", "tablet", 1, 11000, "17/01/2025", "online", "delivered"));
        list.add(new OrderDTO(11, "santosh", "speaker", 1, 2000, "18/01/2025", "online", "shipped"));
        list.add(new OrderDTO(12, "varun", "printer", 1, 7500, "18/01/2025", "cash", "placed"));
        list.add(new OrderDTO(13, "deepa", "washing machine", 1, 29000, "19/01/2025", "online", "delivered"));
        list.add(new OrderDTO(14, "kumara", "fan", 2, 4400, "19/01/2025", "cash", "placed"));
        list.add(new OrderDTO(15, "akshata", "oven", 1, 5000, "20/01/2025", "online", "shipped"));

        return list;
    }

    @Bean("hotel")
    public List<HotelDTO> getHotelDetails() {

        List<HotelDTO> list = new ArrayList<>();

        list.add(new HotelDTO(1, "green palace", "bangalore", 50, 2500, "4 star", true, "0801234567"));
        list.add(new HotelDTO(2, "sunrise inn", "mysore", 30, 1800, "3 star", true, "0821234567"));
        list.add(new HotelDTO(3, "blue lagoon", "mandya", 40, 2200, "4 star", false, "0826123456"));
        list.add(new HotelDTO(4, "lotus resort", "tumkur", 25, 2000, "3 star", true, "0816123456"));
        list.add(new HotelDTO(5, "royal stay", "hassan", 35, 2800, "4 star", true, "0819223344"));
        list.add(new HotelDTO(6, "city lodge", "shivamogga", 20, 1500, "3 star", false, "0818321122"));
        list.add(new HotelDTO(7, "mountain view", "coorg", 45, 3500, "5 star", true, "0828223344"));
        list.add(new HotelDTO(8, "ocean inn", "mangalore", 30, 2500, "4 star", true, "0824221122"));
        list.add(new HotelDTO(9, "royal palace", "bangalore", 60, 4000, "5 star", true, "0807654321"));
        list.add(new HotelDTO(10, "lotus palace", "mysore", 28, 2200, "3 star", true, "0821456789"));
        list.add(new HotelDTO(11, "sunset hotel", "mandya", 32, 2100, "4 star", true, "0826123344"));
        list.add(new HotelDTO(12, "green valley", "tumkur", 20, 1900, "3 star", true, "0816127788"));
        list.add(new HotelDTO(13, "silver sands", "hassan", 25, 2300, "4 star", true, "0819225566"));
        list.add(new HotelDTO(14, "golden inn", "shivamogga", 30, 2700, "4 star", false, "0818324455"));
        list.add(new HotelDTO(15, "grand view", "coorg", 40, 3200, "5 star", true, "0828225566"));

        return list;
    }
    @Bean("movie")
    public List<MovieDTO> getMovieDetails() {

        List<MovieDTO> list = new ArrayList<>();

        list.add(new MovieDTO(1, "kantara", "arun kumar", "kannada", "action", 150));
        list.add(new MovieDTO(2, "kgf chapter 1", "prashanth neel", "kannada", "action", 160));
        list.add(new MovieDTO(3, "kgf chapter 2", "prashanth neel", "kannada", "action", 170));
        list.add(new MovieDTO(4, "ugramm", "prashanth neel", "kannada", "action", 140));
        list.add(new MovieDTO(5, "lucia", "pawan kumar", "kannada", "thriller", 135));
        list.add(new MovieDTO(6, "rangitaranga", "anup bhandari", "kannada", "mystery", 145));
        list.add(new MovieDTO(7, "bell bottom", "jayatheertha", "kannada", "crime", 130));
        list.add(new MovieDTO(8, "roberrt", "tharun sudhir", "kannada", "action", 150));
        list.add(new MovieDTO(9, "pailwaan", "s krishna", "kannada", "sports", 145));
        list.add(new MovieDTO(10, "rathnan prapancha", "prakash", "kannada", "drama", 140));
        list.add(new MovieDTO(11, "avane srimannarayana", "raviraj", "kannada", "fantasy", 155));
        list.add(new MovieDTO(12, "mungaru male", "prem", "kannada", "romance", 145));
        list.add(new MovieDTO(13, "raajakumara", "pawan kumar", "kannada", "family", 150));
        list.add(new MovieDTO(14, "bhajarangi", "aiswarya", "kannada", "action", 140));
        list.add(new MovieDTO(15, "shivaji surathkal", "nischith koratala", "kannada", "mystery", 135));

        return list;
    }

    @Bean("restaurant")
    public List<RestaurantDTO> getRestaurantDetails() {

        List<RestaurantDTO> list = new ArrayList<>();

        list.add(new RestaurantDTO(1, "spice hut", "bangalore", "indian", 4.5, 9876543210L, "10:00", "22:00"));
        list.add(new RestaurantDTO(2, "tandoori nights", "mysore", "north indian", 4.2, 9123456789L, "11:00", "23:00"));
        list.add(new RestaurantDTO(3, "green leaf", "tumkur", "south indian", 4.0, 9988776655L, "09:00", "21:00"));
        list.add(new RestaurantDTO(4, "ocean breeze", "mangalore", "seafood", 4.6, 9632587410L, "10:30", "22:30"));
        list.add(new RestaurantDTO(5, "cafe coffee", "bangalore", "continental", 4.1, 9871234560L, "08:00", "20:00"));
        list.add(new RestaurantDTO(6, "royal feast", "shivamogga", "indian", 4.3, 9786543210L, "10:00", "22:00"));
        list.add(new RestaurantDTO(7, "spicy delight", "hassan", "chinese", 4.0, 9123678540L, "11:00", "23:00"));
        list.add(new RestaurantDTO(8, "fusion bites", "bangalore", "fusion", 4.4, 9876541230L, "09:30", "21:30"));
        list.add(new RestaurantDTO(9, "sweet tooth", "mandya", "desserts", 4.7, 9632145789L, "10:00", "22:00"));
        list.add(new RestaurantDTO(10, "golden plate", "davangere", "indian", 4.2, 9783214560L, "10:00", "22:00"));
        list.add(new RestaurantDTO(11, "city grill", "bangalore", "bbq", 4.5, 9876547890L, "11:00", "23:00"));
        list.add(new RestaurantDTO(12, "veggie corner", "mysore", "vegetarian", 4.1, 9123459876L, "09:00", "21:00"));
        list.add(new RestaurantDTO(13, "flavor town", "tumkur", "multi-cuisine", 4.3, 9988771122L, "10:00", "22:00"));
        list.add(new RestaurantDTO(14, "oasis cafe", "coorg", "cafe", 4.0, 9632589632L, "08:00", "20:00"));
        list.add(new RestaurantDTO(15, "spice lounge", "bangalore", "indian", 4.6, 9876543345L, "10:00", "22:00"));

        return list;
    }

    @Bean("bankAccount")
    public List<BankAccountDTO> getBankAccounts() {
        List<BankAccountDTO> list = new ArrayList<>();
        list.add(new BankAccountDTO(1, "arun", "1234567890", "sbi", 50000, "SBIN0001234", "bangalore", "savings"));
        list.add(new BankAccountDTO(2, "mahesh", "1234567891", "icici", 45000, "ICIC0005678", "mysore", "current"));
        list.add(new BankAccountDTO(3, "ramesh", "1234567892", "hdfc", 60000, "HDFC0003456", "tumkur", "savings"));
        list.add(new BankAccountDTO(4, "kiran", "1234567893", "axis", 30000, "AXIS0002345", "mandya", "current"));
        list.add(new BankAccountDTO(5, "santosh", "1234567894", "sbi", 75000, "SBIN0003456", "bangalore", "savings"));
        list.add(new BankAccountDTO(6, "naveen", "1234567895", "icici", 50000, "ICIC0006789", "hassan", "current"));
        list.add(new BankAccountDTO(7, "pooja", "1234567896", "hdfc", 40000, "HDFC0005678", "tumkur", "savings"));
        list.add(new BankAccountDTO(8, "varun", "1234567897", "axis", 65000, "AXIS0001234", "mysore", "current"));
        list.add(new BankAccountDTO(9, "manju", "1234567898", "sbi", 55000, "SBIN0006789", "bangalore", "savings"));
        list.add(new BankAccountDTO(10, "yogesh", "1234567899", "icici", 70000, "ICIC0002345", "shivamogga", "current"));
        list.add(new BankAccountDTO(11, "chethan", "1234567800", "hdfc", 30000, "HDFC0001234", "mandya", "savings"));
        list.add(new BankAccountDTO(12, "shashi", "1234567801", "axis", 45000, "AXIS0005678", "tumkur", "current"));
        list.add(new BankAccountDTO(13, "arjun", "1234567802", "sbi", 60000, "SBIN0002345", "bangalore", "savings"));
        list.add(new BankAccountDTO(14, "kumar", "1234567803", "icici", 35000, "ICIC0003456", "mysore", "current"));
        list.add(new BankAccountDTO(15, "deepa", "1234567804", "hdfc", 50000, "HDFC0006789", "hassan", "savings"));
        return list;
    }

    @Bean("flight")
    public List<FlightDTO> getFlights() {
        List<FlightDTO> list = new ArrayList<>();
        list.add(new FlightDTO(1, "ai101", "air india", "bangalore", "delhi", 5000, "06:00", "09:00"));
        list.add(new FlightDTO(2, "sg201", "spice jet", "mysore", "mumbai", 4500, "07:00", "09:30"));
        list.add(new FlightDTO(3, "go301", "go air", "tumkur", "bangalore", 1200, "08:00", "09:00"));
        list.add(new FlightDTO(4, "ind401", "indigo", "mandya", "chennai", 5500, "09:00", "11:30"));
        list.add(new FlightDTO(5, "ai102", "air india", "bangalore", "kolkata", 6000, "10:00", "13:00"));
        list.add(new FlightDTO(6, "sg202", "spice jet", "hassan", "bangalore", 1500, "11:00", "12:00"));
        list.add(new FlightDTO(7, "go302", "go air", "mandya", "mysore", 1300, "12:00", "12:45"));
        list.add(new FlightDTO(8, "ind402", "indigo", "bangalore", "mumbai", 5000, "13:00", "15:30"));
        list.add(new FlightDTO(9, "ai103", "air india", "tumkur", "delhi", 5200, "14:00", "17:00"));
        list.add(new FlightDTO(10, "sg203", "spice jet", "bangalore", "cochin", 4800, "15:00", "16:30"));
        list.add(new FlightDTO(11, "go303", "go air", "mysore", "bangalore", 1200, "16:00", "17:00"));
        list.add(new FlightDTO(12, "ind403", "indigo", "shivamogga", "bangalore", 2000, "17:00", "18:00"));
        list.add(new FlightDTO(13, "ai104", "air india", "coorg", "bangalore", 2500, "18:00", "19:00"));
        list.add(new FlightDTO(14, "sg204", "spice jet", "bangalore", "hassan", 1500, "19:00", "20:00"));
        list.add(new FlightDTO(15, "go304", "go air", "mandya", "bangalore", 1400, "20:00", "21:00"));
        return list;
    }


    @Bean("gadget")
    public List<GadgetDTO> getGadgets() {
        List<GadgetDTO> list = new ArrayList<>();
        list.add(new GadgetDTO(1, "laptop", "dell", "electronics", 50000, 24, "black", true));
        list.add(new GadgetDTO(2, "phone", "samsung", "electronics", 20000, 12, "blue", true));
        list.add(new GadgetDTO(3, "tablet", "lenovo", "electronics", 15000, 18, "grey", true));
        list.add(new GadgetDTO(4, "earphones", "boat", "accessory", 1200, 6, "black", true));
        list.add(new GadgetDTO(5, "smartwatch", "apple", "electronics", 30000, 12, "white", true));
        list.add(new GadgetDTO(6, "keyboard", "logitech", "accessory", 2000, 24, "black", true));
        list.add(new GadgetDTO(7, "mouse", "hp", "accessory", 800, 12, "black", true));
        list.add(new GadgetDTO(8, "monitor", "asus", "electronics", 12000, 36, "black", true));
        list.add(new GadgetDTO(9, "router", "tp-link", "electronics", 2500, 12, "white", true));
        list.add(new GadgetDTO(10, "printer", "canon", "electronics", 6000, 24, "grey", true));
        list.add(new GadgetDTO(11, "powerbank", "mi", "accessory", 1500, 12, "black", true));
        list.add(new GadgetDTO(12, "camera", "nikon", "electronics", 35000, 24, "black", true));
        list.add(new GadgetDTO(13, "speaker", "boat", "electronics", 3000, 12, "red", true));
        list.add(new GadgetDTO(14, "tv", "sony", "electronics", 45000, 36, "black", true));
        list.add(new GadgetDTO(15, "projector", "benq", "electronics", 55000, 24, "white", true));
        return list;
    }

    @Bean("clinic")
    public List<ClinicDTO> getClinics() {
        List<ClinicDTO> list = new ArrayList<>();
        list.add(new ClinicDTO(1, "sunrise clinic", "bangalore", 30, true, "dr ramesh", "09:00", "18:00"));
        list.add(new ClinicDTO(2, "green cross", "mysore", 20, false, "dr mahesh", "08:30", "17:30"));
        list.add(new ClinicDTO(3, "health point", "tumkur", 25, true, "dr kiran", "09:00", "19:00"));
        list.add(new ClinicDTO(4, "city care", "mandya", 15, false, "dr naveen", "10:00", "18:00"));
        list.add(new ClinicDTO(5, "family clinic", "hassan", 20, true, "dr pooja", "08:00", "16:00"));
        list.add(new ClinicDTO(6, "wellness center", "shivamogga", 25, true, "dr varun", "09:30", "17:30"));
        list.add(new ClinicDTO(7, "lotus clinic", "bangalore", 30, false, "dr manju", "09:00", "18:00"));
        list.add(new ClinicDTO(8, "care plus", "mysore", 20, true, "dr yogesh", "08:30", "17:30"));
        list.add(new ClinicDTO(9, "medicare", "tumkur", 25, false, "dr chethan", "09:00", "19:00"));
        list.add(new ClinicDTO(10, "apollo clinic", "mandya", 15, true, "dr shashi", "10:00", "18:00"));
        list.add(new ClinicDTO(11, "lotus health", "bangalore", 30, true, "dr deepa", "09:00", "18:00"));
        list.add(new ClinicDTO(12, "green leaf clinic", "hassan", 20, false, "dr arjun", "08:30", "17:30"));
        list.add(new ClinicDTO(13, "city health", "mysore", 25, true, "dr kumar", "09:00", "19:00"));
        list.add(new ClinicDTO(14, "prime clinic", "tumkur", 15, false, "dr varsha", "10:00", "18:00"));
        list.add(new ClinicDTO(15, "hope clinic", "bangalore", 30, true, "dr ravi", "09:00", "18:00"));
        return list;
    }

    @Bean("hotelRoom")
    public List<HotelRoomDTO> getHotelRooms() {
        List<HotelRoomDTO> list = new ArrayList<>();
        list.add(new HotelRoomDTO(1, "green palace", "deluxe", 2500, 1, true, 2, "city view"));
        list.add(new HotelRoomDTO(2, "sunrise inn", "standard", 1800, 2, true, 1, "garden view"));
        list.add(new HotelRoomDTO(3, "blue lagoon", "suite", 3500, 3, true, 3, "sea view"));
        list.add(new HotelRoomDTO(4, "lotus resort", "standard", 2000, 1, true, 1, "pool view"));
        list.add(new HotelRoomDTO(5, "royal stay", "deluxe", 2800, 2, true, 2, "mountain view"));
        list.add(new HotelRoomDTO(6, "city lodge", "suite", 1500, 1, true, 2, "street view"));
        list.add(new HotelRoomDTO(7, "mountain view", "deluxe", 3500, 3, true, 2, "mountain view"));
        list.add(new HotelRoomDTO(8, "ocean inn", "standard", 2500, 2, true, 1, "sea view"));
        list.add(new HotelRoomDTO(9, "royal palace", "suite", 4000, 4, true, 3, "city view"));
        list.add(new HotelRoomDTO(10, "lotus palace", "deluxe", 2200, 1, true, 2, "garden view"));
        list.add(new HotelRoomDTO(11, "sunset hotel", "standard", 2100, 2, true, 1, "pool view"));
        list.add(new HotelRoomDTO(12, "green valley", "suite", 1900, 1, true, 2, "mountain view"));
        list.add(new HotelRoomDTO(13, "silver sands", "deluxe", 2300, 2, true, 2, "sea view"));
        list.add(new HotelRoomDTO(14, "golden inn", "standard", 2700, 3, true, 1, "garden view"));
        list.add(new HotelRoomDTO(15, "grand view", "suite", 3200, 4, true, 3, "mountain view"));
        return list;
    }

    @Bean("course")
    public List<CourseDTO> getCourses() {
        List<CourseDTO> list = new ArrayList<>();
        list.add(new CourseDTO(1, "bca", "arun", "computer science", 36, 50000, "morning", "offline"));
        list.add(new CourseDTO(2, "bcom", "mahesh", "commerce", 24, 40000, "afternoon", "offline"));
        list.add(new CourseDTO(3, "ba", "ramesh", "arts", 36, 35000, "morning", "offline"));
        list.add(new CourseDTO(4, "bba", "kiran", "management", 36, 45000, "afternoon", "offline"));
        list.add(new CourseDTO(5, "bsc", "santosh", "science", 36, 50000, "morning", "offline"));
        list.add(new CourseDTO(6, "mca", "naveen", "computer science", 24, 60000, "evening", "offline"));
        list.add(new CourseDTO(7, "mba", "pooja", "management", 24, 70000, "afternoon", "offline"));
        list.add(new CourseDTO(8, "msc", "varun", "science", 24, 55000, "morning", "offline"));
        list.add(new CourseDTO(9, "ma", "manju", "arts", 24, 40000, "evening", "offline"));
        list.add(new CourseDTO(10, "phd", "yogesh", "science", 48, 100000, "morning", "offline"));
        list.add(new CourseDTO(11, "diploma", "chethan", "commerce", 12, 20000, "afternoon", "offline"));
        list.add(new CourseDTO(12, "certificate", "shashi", "management", 6, 15000, "morning", "offline"));
        list.add(new CourseDTO(13, "short term", "arjun", "computer science", 3, 10000, "evening", "offline"));
        list.add(new CourseDTO(14, "online course", "kumar", "commerce", 3, 12000, "morning", "online"));
        list.add(new CourseDTO(15, "summer school", "deepa", "arts", 2, 8000, "morning", "offline"));
        return list;
    }

    @Bean("insurance")
    public List<InsuranceDTO> getInsurancePolicies() {
        List<InsuranceDTO> list = new ArrayList<>();
        list.add(new InsuranceDTO(1, "arun", "health", 5000, 500000, "01/01/2025", "31/12/2025", true));
        list.add(new InsuranceDTO(2, "mahesh", "life", 7000, 1000000, "01/02/2025", "31/01/2026", true));
        list.add(new InsuranceDTO(3, "ramesh", "car", 3000, 500000, "01/03/2025", "28/02/2026", true));
        list.add(new InsuranceDTO(4, "kiran", "bike", 1000, 100000, "01/04/2025", "31/03/2026", true));
        list.add(new InsuranceDTO(5, "santosh", "health", 4500, 400000, "01/05/2025", "30/04/2026", true));
        list.add(new InsuranceDTO(6, "naveen", "life", 6500, 900000, "01/06/2025", "31/05/2026", true));
        list.add(new InsuranceDTO(7, "pooja", "car", 3500, 600000, "01/07/2025", "30/06/2026", true));
        list.add(new InsuranceDTO(8, "varun", "bike", 1200, 120000, "01/08/2025", "31/07/2026", true));
        list.add(new InsuranceDTO(9, "manju", "health", 5000, 500000, "01/09/2025", "31/08/2026", true));
        list.add(new InsuranceDTO(10, "yogesh", "life", 7000, 1000000, "01/10/2025", "30/09/2026", true));
        list.add(new InsuranceDTO(11, "chethan", "car", 3200, 450000, "01/11/2025", "31/10/2026", true));
        list.add(new InsuranceDTO(12, "shashi", "bike", 1100, 110000, "01/12/2025", "30/11/2026", true));
        list.add(new InsuranceDTO(13, "arjun", "health", 4800, 480000, "01/01/2025", "31/12/2025", true));
        list.add(new InsuranceDTO(14, "kumar", "life", 6800, 950000, "01/02/2025", "31/01/2026", true));
        list.add(new InsuranceDTO(15, "deepa", "car", 3100, 400000, "01/03/2025", "28/02/2026", true));
        return list;
    }

    @Bean("event")
    public List<EventDTO> getEvents() {
        List<EventDTO> list = new ArrayList<>();
        list.add(new EventDTO(1, "tech fest", "bangalore", "college", "01/02/2025", "03/02/2025", 500, "education"));
        list.add(new EventDTO(2, "music night", "mysore", "club", "05/02/2025", "05/02/2025", 200, "entertainment"));
        list.add(new EventDTO(3, "food carnival", "tumkur", "city council", "10/02/2025", "12/02/2025", 300, "food"));
        list.add(new EventDTO(4, "job fair", "mandya", "hr team", "15/02/2025", "15/02/2025", 1000, "career"));
        list.add(new EventDTO(5, "art expo", "hassan", "gallery", "20/02/2025", "22/02/2025", 150, "art"));
        list.add(new EventDTO(6, "sports meet", "bangalore", "sports club", "01/03/2025", "03/03/2025", 800, "sports"));
        list.add(new EventDTO(7, "book fair", "mysore", "library", "05/03/2025", "07/03/2025", 600, "education"));
        list.add(new EventDTO(8, "dance fest", "tumkur", "cultural team", "10/03/2025", "12/03/2025", 400, "entertainment"));
        list.add(new EventDTO(9, "startup meet", "mandya", "incubator", "15/03/2025", "15/03/2025", 250, "business"));
        list.add(new EventDTO(10, "health camp", "hassan", "hospital", "20/03/2025", "20/03/2025", 300, "health"));
        list.add(new EventDTO(11, "film fest", "bangalore", "film club", "01/04/2025", "05/04/2025", 1000, "entertainment"));
        list.add(new EventDTO(12, "marathon", "mysore", "sports club", "10/04/2025", "10/04/2025", 700, "sports"));
        list.add(new EventDTO(13, "tech meetup", "tumkur", "tech team", "15/04/2025", "15/04/2025", 300, "education"));
        list.add(new EventDTO(14, "cooking class", "mandya", "chef", "20/04/2025", "21/04/2025", 50, "food"));
        list.add(new EventDTO(15, "photography expo", "hassan", "gallery", "25/04/2025", "26/04/2025", 150, "art"));
        return list;
    }

    @Bean("gym")
    public List<GymDTO> getGyms() {
        List<GymDTO> list = new ArrayList<>();
        list.add(new GymDTO(1, "fit zone", "bangalore", 50, true, "06:00-22:00", "arun", 2000));
        list.add(new GymDTO(2, "power house", "mysore", 40, true, "05:30-21:30", "mahesh", 1800));
        list.add(new GymDTO(3, "muscle mania", "tumkur", 30, false, "06:00-20:00", "ramesh", 1500));
        list.add(new GymDTO(4, "iron gym", "mandya", 35, true, "07:00-21:00", "kiran", 1600));
        list.add(new GymDTO(5, "health hub", "hassan", 25, false, "06:30-20:30", "santosh", 1400));
        list.add(new GymDTO(6, "fit life", "shivamogga", 40, true, "06:00-22:00", "naveen", 1900));
        list.add(new GymDTO(7, "body temple", "bangalore", 50, true, "06:00-23:00", "pooja", 2000));
        list.add(new GymDTO(8, "gym express", "mysore", 30, false, "05:30-20:30", "varun", 1500));
        list.add(new GymDTO(9, "alpha gym", "tumkur", 35, true, "06:00-21:00", "manju", 1600));
        list.add(new GymDTO(10, "power fit", "mandya", 25, false, "07:00-20:00", "yogesh", 1400));
        list.add(new GymDTO(11, "fit n flex", "bangalore", 40, true, "06:30-22:30", "chethan", 1800));
        list.add(new GymDTO(12, "muscle x", "hassan", 30, false, "06:00-21:00", "shashi", 1500));
        list.add(new GymDTO(13, "energy gym", "shivamogga", 35, true, "06:00-22:00", "arjun", 1700));
        list.add(new GymDTO(14, "core fitness", "bangalore", 50, true, "06:00-23:00", "kumar", 2000));
        list.add(new GymDTO(15, "prime gym", "mysore", 25, false, "05:30-20:30", "deepa", 1400));
        return list;
    }

    @Bean("laptop")
    public List<LaptopDTO> getLaptops() {
        List<LaptopDTO> list = new ArrayList<>();
        list.add(new LaptopDTO(1, "dell", "inspiron", "i5", 8, 512, 55000, "black"));
        list.add(new LaptopDTO(2, "hp", "pavilion", "i7", 16, 1024, 75000, "silver"));
        list.add(new LaptopDTO(3, "lenovo", "thinkpad", "i5", 8, 256, 60000, "black"));
        list.add(new LaptopDTO(4, "asus", "vivobook", "i3", 4, 512, 45000, "grey"));
        list.add(new LaptopDTO(5, "acer", "swift", "i5", 8, 512, 50000, "blue"));
        list.add(new LaptopDTO(6, "apple", "macbook air", "m1", 8, 256, 85000, "silver"));
        list.add(new LaptopDTO(7, "msi", "gf63", "i7", 16, 1024, 90000, "black"));
        list.add(new LaptopDTO(8, "dell", "xps", "i7", 16, 512, 95000, "white"));
        list.add(new LaptopDTO(9, "hp", "omen", "i5", 8, 512, 65000, "black"));
        list.add(new LaptopDTO(10, "asus", "rog", "i7", 16, 1024, 105000, "black"));
        list.add(new LaptopDTO(11, "lenovo", "ideapad", "i3", 4, 256, 40000, "grey"));
        list.add(new LaptopDTO(12, "acer", "predator", "i7", 16, 1024, 98000, "black"));
        list.add(new LaptopDTO(13, "apple", "macbook pro", "m1", 16, 512, 120000, "space grey"));
        list.add(new LaptopDTO(14, "msi", "modern 14", "i5", 8, 512, 60000, "silver"));
        list.add(new LaptopDTO(15, "dell", "vostro", "i3", 4, 256, 45000, "black"));
        return list;
    }

    @Bean("train")
    public List<TrainDTO> getTrains() {
        List<TrainDTO> list = new ArrayList<>();
        list.add(new TrainDTO(1, "shatabdi express", "bangalore", "mysore", "06:00", "08:00", 120, 500));
        list.add(new TrainDTO(2, "rajdhani express", "bangalore", "delhi", "07:00", "23:00", 960, 2500));
        list.add(new TrainDTO(3, "garib rath", "mysore", "bangalore", "08:00", "10:00", 120, 400));
        list.add(new TrainDTO(4, "janshatabdi", "tumkur", "bangalore", "09:00", "11:00", 120, 450));
        list.add(new TrainDTO(5, "duronto", "bangalore", "mumbai", "10:00", "22:00", 720, 2000));
        list.add(new TrainDTO(6, "superfast", "mandya", "mysore", "06:30", "08:30", 120, 350));
        list.add(new TrainDTO(7, "passenger", "hassan", "bangalore", "07:30", "10:30", 180, 200));
        list.add(new TrainDTO(8, "intercity", "shivamogga", "bangalore", "08:30", "12:30", 240, 600));
        list.add(new TrainDTO(9, "express", "coorg", "mysore", "09:30", "13:30", 240, 650));
        list.add(new TrainDTO(10, "local", "bangalore", "tumkur", "06:00", "08:00", 120, 150));
        list.add(new TrainDTO(11, "mail", "mandya", "bangalore", "07:00", "09:00", 120, 350));
        list.add(new TrainDTO(12, "duronto", "mysore", "bangalore", "10:00", "12:00", 120, 400));
        list.add(new TrainDTO(13, "shatabdi", "hassan", "bangalore", "11:00", "13:00", 120, 500));
        list.add(new TrainDTO(14, "rajdhani", "coorg", "bangalore", "12:00", "20:00", 480, 2000));
        list.add(new TrainDTO(15, "passenger", "shivamogga", "mysore", "06:00", "10:00", 240, 300));
        return list;
    }

    @Bean("painting")
    public List<PaintingDTO> getPaintings() {
        List<PaintingDTO> list = new ArrayList<>();
        list.add(new PaintingDTO(1, "sunset glory", "arun", "impressionism", 5000, "oil", "2020", "bangalore"));
        list.add(new PaintingDTO(2, "mountain view", "mahesh", "realism", 7000, "acrylic", "2019", "mysore"));
        list.add(new PaintingDTO(3, "river calm", "ramesh", "modern", 6000, "watercolor", "2021", "tumkur"));
        list.add(new PaintingDTO(4, "city lights", "kiran", "abstract", 4500, "oil", "2022", "mandya"));
        list.add(new PaintingDTO(5, "forest walk", "santosh", "realism", 4000, "acrylic", "2020", "hassan"));
        list.add(new PaintingDTO(6, "ocean waves", "naveen", "impressionism", 5500, "oil", "2021", "shivamogga"));
        list.add(new PaintingDTO(7, "flower garden", "pooja", "modern", 3500, "watercolor", "2018", "bangalore"));
        list.add(new PaintingDTO(8, "desert dunes", "varun", "abstract", 6000, "oil", "2022", "mysore"));
        list.add(new PaintingDTO(9, "rainy day", "manju", "realism", 4000, "acrylic", "2019", "tumkur"));
        list.add(new PaintingDTO(10, "snow peaks", "yogesh", "impressionism", 5000, "oil", "2020", "mandya"));
        list.add(new PaintingDTO(11, "autumn leaves", "chethan", "modern", 4500, "watercolor", "2021", "hassan"));
        list.add(new PaintingDTO(12, "night sky", "shashi", "abstract", 7000, "oil", "2022", "shivamogga"));
        list.add(new PaintingDTO(13, "meadow", "arjun", "realism", 4000, "acrylic", "2019", "bangalore"));
        list.add(new PaintingDTO(14, "river bend", "kumar", "impressionism", 5500, "oil", "2020", "mysore"));
        list.add(new PaintingDTO(15, "sunrise hills", "deepa", "abstract", 6000, "oil", "2021", "tumkur"));
        return list;
    }

    @Bean("hospital")
    public List<HospitalDTO> getHospitals() {
        List<HospitalDTO> list = new ArrayList<>();
        list.add(new HospitalDTO(1, "city hospital", "bangalore", 150, true, "multi-specialty", "0801234567", 4.5));
        list.add(new HospitalDTO(2, "green cross", "mysore", 120, true, "cardiology", "0821234567", 4.2));
        list.add(new HospitalDTO(3, "healwell", "tumkur", 100, false, "orthopedic", "0816123456", 4.0));
        list.add(new HospitalDTO(4, "sunshine hospital", "mandya", 90, true, "pediatrics", "0826123344", 4.3));
        list.add(new HospitalDTO(5, "lotus hospital", "hassan", 80, false, "neurology", "0819223344", 4.1));
        list.add(new HospitalDTO(6, "prime care", "shivamogga", 110, true, "multi-specialty", "0818321122", 4.4));
        list.add(new HospitalDTO(7, "royal hospital", "coorg", 140, true, "cardiology", "0828223344", 4.6));
        list.add(new HospitalDTO(8, "ocean hospital", "mangalore", 130, false, "orthopedic", "0824221122", 4.0));
        list.add(new HospitalDTO(9, "golden hospital", "bangalore", 160, true, "pediatrics", "0807654321", 4.5));
        list.add(new HospitalDTO(10, "horizon care", "mysore", 100, true, "neurology", "0821456789", 4.2));
        list.add(new HospitalDTO(11, "mountain hospital", "mandya", 120, false, "multi-specialty", "0826123344", 4.3));
        list.add(new HospitalDTO(12, "evercare", "tumkur", 130, true, "cardiology", "0816127788", 4.4));
        list.add(new HospitalDTO(13, "health first", "hassan", 90, true, "orthopedic", "0819225566", 4.1));
        list.add(new HospitalDTO(14, "curewell", "shivamogga", 110, false, "pediatrics", "0818324455", 4.0));
        list.add(new HospitalDTO(15, "green valley hospital", "coorg", 150, true, "multi-specialty", "0828225566", 4.6));
        return list;
    }

    @Bean("airport")
    public List<AirportDTO> getAirports() {
        List<AirportDTO> list = new ArrayList<>();
        list.add(new AirportDTO(1, "bengaluru international", "bangalore", 2, true, 4.5, "0801234567", "05:00"));
        list.add(new AirportDTO(2, "mysore airport", "mysore", 1, false, 4.0, "0821234567", "06:00"));
        list.add(new AirportDTO(3, "tumkur airport", "tumkur", 1, false, 3.8, "0816123456", "06:30"));
        list.add(new AirportDTO(4, "mandya airport", "mandya", 1, false, 3.9, "0826123344", "07:00"));
        list.add(new AirportDTO(5, "hassan airport", "hassan", 1, false, 3.7, "0819223344", "06:00"));
        list.add(new AirportDTO(6, "shivamogga airport", "shivamogga", 1, false, 4.0, "0818321122", "05:30"));
        list.add(new AirportDTO(7, "coorg airport", "coorg", 1, false, 3.9, "0828223344", "06:00"));
        list.add(new AirportDTO(8, "mangalore airport", "mangalore", 2, true, 4.2, "0824221122", "05:00"));
        list.add(new AirportDTO(9, "udupi airport", "udupi", 1, false, 3.8, "0823451122", "06:00"));
        list.add(new AirportDTO(10, "bellary airport", "bellary", 1, false, 3.7, "0821456677", "05:30"));
        list.add(new AirportDTO(11, "davangere airport", "davangere", 1, false, 3.9, "0789123344", "06:00"));
        list.add(new AirportDTO(12, "shimoga airport", "shimoga", 1, false, 4.0, "0816127788", "05:30"));
        list.add(new AirportDTO(13, "haveri airport", "haveri", 1, false, 3.8, "0789225566", "06:00"));
        list.add(new AirportDTO(14, "bangalore domestic", "bangalore", 1, false, 4.1, "0801234455", "05:00"));
        list.add(new AirportDTO(15, "mysore domestic", "mysore", 1, false, 4.0, "0821455566", "06:00"));
        return list;
    }

    @Bean("station")
    public List<StationDTO> getStations() {
        List<StationDTO> list = new ArrayList<>();
        list.add(new StationDTO(1, "majestic", "bangalore", 10, true, true, "MJC"));
        list.add(new StationDTO(2, "mysore junction", "mysore", 5, true, false, "MYS"));
        list.add(new StationDTO(3, "tumkur station", "tumkur", 4, false, true, "TMR"));
        list.add(new StationDTO(4, "mandya station", "mandya", 3, true, false, "MDY"));
        list.add(new StationDTO(5, "hassan junction", "hassan", 4, true, true, "HSN"));
        list.add(new StationDTO(6, "shivamogga station", "shivamogga", 3, false, true, "SMG"));
        list.add(new StationDTO(7, "coorg station", "coorg", 2, false, false, "CGR"));
        list.add(new StationDTO(8, "mangalore central", "mangalore", 6, true, true, "MAQ"));
        list.add(new StationDTO(9, "udupi station", "udupi", 2, false, true, "UDU"));
        list.add(new StationDTO(10, "bellary junction", "bellary", 4, true, false, "BAY"));
        list.add(new StationDTO(11, "davangere station", "davangere", 3, true, true, "DVG"));
        list.add(new StationDTO(12, "shimoga junction", "shimoga", 3, false, false, "SME"));
        list.add(new StationDTO(13, "haveri station", "haveri", 2, true, true, "HVR"));
        list.add(new StationDTO(14, "bangalore city", "bangalore", 8, true, true, "SBC"));
        list.add(new StationDTO(15, "mysore central", "mysore", 6, true, false, "MYS"));
        return list;
    }

    @Bean("mall")
    public List<MallDTO> getMalls() {
        List<MallDTO> list = new ArrayList<>();
        list.add(new MallDTO(1, "orion mall", "bangalore", 2.0, 150, true, "10:00", "22:00"));
        list.add(new MallDTO(2, "mantri square", "bangalore", 1.8, 130, true, "10:00", "21:00"));
        list.add(new MallDTO(3, "central mall", "mysore", 1.2, 100, false, "09:00", "20:00"));
        list.add(new MallDTO(4, "mall of coorg", "coorg", 0.9, 50, true, "10:00", "21:00"));
        list.add(new MallDTO(5, "city center", "tumkur", 1.0, 80, true, "10:00", "22:00"));
        list.add(new MallDTO(6, "golden square", "hassan", 1.1, 90, false, "10:00", "21:00"));
        list.add(new MallDTO(7, "royal plaza", "mandya", 1.3, 120, true, "10:00", "22:00"));
        list.add(new MallDTO(8, "prime mall", "shivamogga", 1.0, 70, false, "09:00", "21:00"));
        list.add(new MallDTO(9, "ocean mall", "mangalore", 1.5, 110, true, "10:00", "22:00"));
        list.add(new MallDTO(10, "bellary mall", "bellary", 1.0, 80, true, "10:00", "21:00"));
        list.add(new MallDTO(11, "davangere mall", "davangere", 1.2, 100, false, "10:00", "22:00"));
        list.add(new MallDTO(12, "shimoga plaza", "shimoga", 0.9, 60, true, "09:00", "20:00"));
        list.add(new MallDTO(13, "haveri city mall", "haveri", 1.0, 70, true, "10:00", "21:00"));
        list.add(new MallDTO(14, "royal square", "bangalore", 1.6, 140, true, "10:00", "22:00"));
        list.add(new MallDTO(15, "mysore plaza", "mysore", 1.1, 90, false, "09:00", "21:00"));
        return list;
    }

    @Bean("park")
    public List<ParkDTO> getParks() {
        List<ParkDTO> list = new ArrayList<>();
        list.add(new ParkDTO(1, "lalbagh", "bangalore", 1.5, true, true, 20, "06:00"));
        list.add(new ParkDTO(2, "cubbon park", "bangalore", 2.0, true, true, 15, "05:30"));
        list.add(new ParkDTO(3, "brindavan garden", "mysore", 1.2, false, true, 25, "06:00"));
        list.add(new ParkDTO(4, "rajiv gandhi park", "tumkur", 0.8, true, false, 10, "06:30"));
        list.add(new ParkDTO(5, "mandya central park", "mandya", 0.9, true, true, 5, "06:00"));
        list.add(new ParkDTO(6, "hassan green park", "hassan", 1.0, false, false, 10, "05:30"));
        list.add(new ParkDTO(7, "shivamogga city park", "shivamogga", 1.1, true, true, 15, "06:00"));
        list.add(new ParkDTO(8, "coorg nature park", "coorg", 1.2, true, false, 20, "06:30"));
        list.add(new ParkDTO(9, "mangalore beach park", "mangalore", 1.3, false, true, 25, "05:30"));
        list.add(new ParkDTO(10, "bellary central park", "bellary", 0.9, true, false, 10, "06:00"));
        list.add(new ParkDTO(11, "davangere park", "davangere", 1.0, true, true, 15, "06:00"));
        list.add(new ParkDTO(12, "shimoga park", "shimoga", 0.8, true, false, 5, "06:30"));
        list.add(new ParkDTO(13, "haveri city park", "haveri", 0.9, true, true, 10, "06:00"));
        list.add(new ParkDTO(14, "bangalore east park", "bangalore", 1.2, true, true, 20, "06:00"));
        list.add(new ParkDTO(15, "mysore west park", "mysore", 1.0, true, false, 15, "05:30"));
        return list;
    }

    @Bean("museum")
    public List<MuseumDTO> getMuseums() {
        List<MuseumDTO> list = new ArrayList<>();
        list.add(new MuseumDTO(1, "visvesvaraya museum", "bangalore", "science", 20, true, "10:00", "17:00"));
        list.add(new MuseumDTO(2, "mysore palace museum", "mysore", "historical", 30, true, "09:30", "17:30"));
        list.add(new MuseumDTO(3, "government museum", "bangalore", "art", 25, false, "10:00", "18:00"));
        list.add(new MuseumDTO(4, "coorg heritage museum", "coorg", "culture", 15, true, "09:00", "16:30"));
        list.add(new MuseumDTO(5, "tumkur museum", "tumkur", "science", 10, false, "10:00", "16:00"));
        list.add(new MuseumDTO(6, "hassan museum", "hassan", "historical", 20, true, "09:30", "17:00"));
        list.add(new MuseumDTO(7, "shivamogga museum", "shivamogga", "art", 15, false, "10:00", "16:30"));
        list.add(new MuseumDTO(8, "mandya museum", "mandya", "culture", 10, true, "09:30", "16:00"));
        list.add(new MuseumDTO(9, "mangalore museum", "mangalore", "science", 25, true, "10:00", "17:00"));
        list.add(new MuseumDTO(10, "udupi museum", "udupi", "art", 15, false, "09:30", "16:00"));
        list.add(new MuseumDTO(11, "bellary museum", "bellary", "historical", 20, true, "10:00", "17:00"));
        list.add(new MuseumDTO(12, "davangere museum", "davangere", "culture", 10, false, "09:30", "16:30"));
        list.add(new MuseumDTO(13, "shimoga museum", "shimoga", "science", 15, true, "10:00", "17:00"));
        list.add(new MuseumDTO(14, "haveri museum", "haveri", "art", 10, false, "09:30", "16:00"));
        list.add(new MuseumDTO(15, "bangalore city museum", "bangalore", "historical", 25, true, "10:00", "18:00"));
        return list;
    }


    @Bean("library")
    public List<LibraryDTO> getLibraries() {
        List<LibraryDTO> list = new ArrayList<>();
        list.add(new LibraryDTO(1, "central library", "bangalore", 50000, 2000, true, "08:00", "20:00"));
        list.add(new LibraryDTO(2, "mysore city library", "mysore", 30000, 1500, true, "09:00", "18:00"));
        list.add(new LibraryDTO(3, "tumkur public library", "tumkur", 20000, 1200, false, "08:30", "17:30"));
        list.add(new LibraryDTO(4, "mandya central library", "mandya", 15000, 1000, false, "09:00", "18:00"));
        list.add(new LibraryDTO(5, "hassan city library", "hassan", 18000, 900, true, "08:00", "17:00"));
        list.add(new LibraryDTO(6, "shivamogga library", "shivamogga", 20000, 1100, true, "08:30", "18:00"));
        list.add(new LibraryDTO(7, "coorg central library", "coorg", 12000, 700, false, "09:00", "17:00"));
        list.add(new LibraryDTO(8, "mangalore city library", "mangalore", 25000, 1300, true, "08:30", "19:00"));
        list.add(new LibraryDTO(9, "udupi library", "udupi", 15000, 800, false, "09:00", "18:00"));
        list.add(new LibraryDTO(10, "bellary public library", "bellary", 18000, 900, true, "08:00", "17:30"));
        list.add(new LibraryDTO(11, "davangere library", "davangere", 16000, 850, false, "09:00", "18:00"));
        list.add(new LibraryDTO(12, "shimoga library", "shimoga", 14000, 700, true, "08:30", "17:30"));
        list.add(new LibraryDTO(13, "haveri library", "haveri", 12000, 600, false, "09:00", "16:30"));
        list.add(new LibraryDTO(14, "bangalore north library", "bangalore", 30000, 1500, true, "08:00", "20:00"));
        list.add(new LibraryDTO(15, "mysore east library", "mysore", 20000, 1100, false, "09:00", "18:00"));
        return list;
    }


    @Bean("fruits")
    public List<FruitDTO> getFruits() {
        List<FruitDTO> list = new ArrayList<>();
        list.add(new FruitDTO(1, "apple", "red", 150, false, 100, "himachal", true));
        list.add(new FruitDTO(2, "banana", "yellow", 60, true, 200, "kerala", false));
        list.add(new FruitDTO(3, "mango", "yellow", 120, true, 150, "karnataka", true));
        list.add(new FruitDTO(4, "orange", "orange", 100, false, 120, "maharashtra", false));
        list.add(new FruitDTO(5, "grapes", "green", 180, true, 80, "nashik", true));
        list.add(new FruitDTO(6, "pomegranate", "red", 200, false, 70, "andhra", true));
        list.add(new FruitDTO(7, "kiwi", "brown", 250, false, 50, "himachal", true));
        list.add(new FruitDTO(8, "papaya", "orange", 80, true, 90, "kerala", false));
        list.add(new FruitDTO(9, "guava", "green", 70, true, 60, "karnataka", false));
        list.add(new FruitDTO(10, "watermelon", "green", 30, true, 100, "tamilnadu", false));
        list.add(new FruitDTO(11, "cherry", "red", 300, false, 40, "uttarakhand", true));
        list.add(new FruitDTO(12, "strawberry", "red", 400, true, 30, "karnataka", true));
        list.add(new FruitDTO(13, "blueberry", "blue", 500, false, 20, "uttarakhand", true));
        list.add(new FruitDTO(14, "musk melon", "green", 90, true, 80, "maharashtra", false));
        list.add(new FruitDTO(15, "pineapple", "yellow", 120, false, 50, "kerala", true));
        return list;
    }


    @Bean("vegetables")
    public List<VegetableDTO> getVegetables() {
        List<VegetableDTO> list = new ArrayList<>();
        list.add(new VegetableDTO(1, "tomato", "red", 30, true, 200, "karnataka", false));
        list.add(new VegetableDTO(2, "potato", "brown", 25, false, 300, "west bengal", false));
        list.add(new VegetableDTO(3, "onion", "purple", 40, false, 250, "maharashtra", false));
        list.add(new VegetableDTO(4, "carrot", "orange", 50, true, 150, "uttarakhand", true));
        list.add(new VegetableDTO(5, "cabbage", "green", 35, true, 100, "karnataka", false));
        list.add(new VegetableDTO(6, "spinach", "green", 20, true, 120, "kerala", true));
        list.add(new VegetableDTO(7, "beans", "green", 60, true, 80, "tamilnadu", true));
        list.add(new VegetableDTO(8, "brinjal", "purple", 45, true, 90, "karnataka", false));
        list.add(new VegetableDTO(9, "cauliflower", "white", 55, true, 70, "haryana", true));
        list.add(new VegetableDTO(10, "pumpkin", "orange", 40, false, 60, "karnataka", false));
        list.add(new VegetableDTO(11, "beetroot", "red", 50, true, 50, "uttarakhand", true));
        list.add(new VegetableDTO(12, "cucumber", "green", 35, true, 90, "maharashtra", false));
        list.add(new VegetableDTO(13, "radish", "white", 25, true, 70, "uttar pradesh", false));
        list.add(new VegetableDTO(14, "ladies finger", "green", 30, true, 100, "karnataka", false));
        list.add(new VegetableDTO(15, "chili", "red", 150, true, 40, "maharashtra", true));
        return list;
    }


    @Bean("grains")
    public List<GrainDTO> getGrains() {
        List<GrainDTO> list = new ArrayList<>();
        list.add(new GrainDTO(1, "rice", "basmati", 120, 200, "karnataka", true, "india gate"));
        list.add(new GrainDTO(2, "wheat", "whole wheat", 40, 300, "uttar pradesh", true, "aashirvaad"));
        list.add(new GrainDTO(3, "barley", "pearl", 60, 100, "haryana", false, "grainex"));
        list.add(new GrainDTO(4, "millet", "ragi", 50, 150, "karnataka", true, "nutrigrain"));
        list.add(new GrainDTO(5, "oats", "rolled", 180, 80, "maharashtra", false, "quaker"));
        list.add(new GrainDTO(6, "corn", "yellow", 35, 200, "maharashtra", true, "maizeco"));
        list.add(new GrainDTO(7, "quinoa", "white", 500, 50, "uttarakhand", true, "healthgrain"));
        list.add(new GrainDTO(8, "buckwheat", "black", 300, 40, "himachal", true, "naturegrain"));
        list.add(new GrainDTO(9, "sorghum", "jowar", 45, 100, "karnataka", true, "grainfarm"));
        list.add(new GrainDTO(10, "lentil", "masoor", 120, 150, "uttar pradesh", false, "dalco"));
        list.add(new GrainDTO(11, "chickpea", "kabuli", 150, 100, "rajasthan", false, "dalhouse"));
        list.add(new GrainDTO(12, "soybean", "yellow", 200, 70, "maharashtra", true, "soycrop"));
        list.add(new GrainDTO(13, "rice", "sona masoori", 90, 250, "karnataka", true, "india gate"));
        list.add(new GrainDTO(14, "wheat", "atta", 50, 300, "uttar pradesh", true, "aashirvaad"));
        list.add(new GrainDTO(15, "millet", "bajra", 55, 120, "rajasthan", true, "nutrigrain"));
        return list;
    }

    @Bean("spices")
    public List<SpiceDTO> getSpices() {
        List<SpiceDTO> list = new ArrayList<>();
        list.add(new SpiceDTO(1, "turmeric", "powder", 50, false, "karnataka", true, "everest"));
        list.add(new SpiceDTO(2, "cumin", "seeds", 60, false, "rajasthan", true, "catch"));
        list.add(new SpiceDTO(3, "coriander", "powder", 40, false, "uttar pradesh", false, "aashirvaad"));
        list.add(new SpiceDTO(4, "chili", "powder", 80, true, "maharashtra", true, "everest"));
        list.add(new SpiceDTO(5, "black pepper", "whole", 150, true, "kerala", true, "catch"));
        list.add(new SpiceDTO(6, "cloves", "whole", 200, true, "tamilnadu", true, "everest"));
        list.add(new SpiceDTO(7, "cardamom", "whole", 250, false, "kerala", true, "catch"));
        list.add(new SpiceDTO(8, "cinnamon", "stick", 180, false, "tamilnadu", true, "everest"));
        list.add(new SpiceDTO(9, "mustard", "seeds", 40, true, "uttar pradesh", false, "aashirvaad"));
        list.add(new SpiceDTO(10, "fennel", "seeds", 50, false, "rajasthan", true, "catch"));
        list.add(new SpiceDTO(11, "asafoetida", "powder", 120, true, "tamilnadu", false, "everest"));
        list.add(new SpiceDTO(12, "nutmeg", "whole", 300, false, "kerala", true, "catch"));
        list.add(new SpiceDTO(13, "saffron", "threads", 1200, false, "kashmir", true, "aashirvaad"));
        list.add(new SpiceDTO(14, "ginger", "powder", 60, true, "karnataka", true, "everest"));
        list.add(new SpiceDTO(15, "garam masala", "powder", 90, true, "maharashtra", true, "catch"));
        return list;
    }

    @Bean("dairy")
    public List<DairyDTO> getDairyDetails() {
        List<DairyDTO> list = new ArrayList<>();
        list.add(new DairyDTO(1, "milk", "full cream", 50, 200, "nandini", true, "2025-01-15"));
        list.add(new DairyDTO(2, "curd", "plain", 40, 150, "amul", false, "2025-01-10"));
        list.add(new DairyDTO(3, "butter", "salted", 120, 100, "amul", false, "2025-03-01"));
        list.add(new DairyDTO(4, "cheese", "processed", 180, 80, "britania", false, "2025-04-01"));
        list.add(new DairyDTO(5, "cream", "fresh", 90, 60, "amul", true, "2025-02-10"));
        list.add(new DairyDTO(6, "paneer", "fresh", 150, 70, "nandini", true, "2025-01-20"));
        list.add(new DairyDTO(7, "ghee", "clarified butter", 400, 50, "amul", true, "2025-06-01"));
        list.add(new DairyDTO(8, "milk", "skimmed", 45, 180, "nandini", true, "2025-01-15"));
        list.add(new DairyDTO(9, "yogurt", "flavored", 60, 90, "amul", false, "2025-02-05"));
        list.add(new DairyDTO(10, "buttermilk", "plain", 35, 120, "nandini", true, "2025-01-12"));
        list.add(new DairyDTO(11, "cheese", "cheddar", 200, 70, "britania", false, "2025-04-05"));
        list.add(new DairyDTO(12, "milk", "toned", 48, 150, "amul", true, "2025-01-18"));
        list.add(new DairyDTO(13, "cream", "whipping", 100, 60, "nandini", false, "2025-02-20"));
        list.add(new DairyDTO(14, "curd", "sweetened", 50, 80, "amul", false, "2025-01-15"));
        list.add(new DairyDTO(15, "ghee", "pure", 450, 40, "nandini", true, "2025-06-10"));
        return list;
    }


}
