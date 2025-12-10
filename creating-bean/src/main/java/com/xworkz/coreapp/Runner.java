package com.xworkz.coreapp;

import com.xworkz.coreapp.config.CoreConfiguration;
import com.xworkz.coreapp.dto.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class Runner {

    public static void main(String[] args) {
        System.out.println("main started");

        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(CoreConfiguration.class);

        List<PersonDetailsDTO> list = applicationContext.getBean("person", List.class);
        list.forEach(System.out::println);
        System.out.println("---------------------------------------------------------------------------------");

        List<EmployeeDTO> employees = applicationContext.getBean("employees", List.class);
        employees.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<StudentDTO> students = applicationContext.getBean("students", List.class);
        students.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<ProductDTO> products = applicationContext.getBean("products", List.class);
        products.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<VehicleDTO> vehicles = applicationContext.getBean("vehicle", List.class);
        vehicles.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<BookDTO> books = applicationContext.getBean("book", List.class);
        books.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<CustomerDTO> customers = applicationContext.getBean("customer", List.class);
        customers.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<OrderDTO> orders = applicationContext.getBean("order", List.class);
        orders.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<HotelDTO> hotels = applicationContext.getBean("hotel", List.class);
        hotels.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<MovieDTO> movies = applicationContext.getBean("movie", List.class);
        movies.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<RestaurantDTO> restaurants = applicationContext.getBean("restaurant", List.class);
        restaurants.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<BankAccountDTO> bankAccounts = applicationContext.getBean("bankAccount", List.class);
        bankAccounts.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<FlightDTO> flights = applicationContext.getBean("flight", List.class);
        flights.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");


        List<GadgetDTO> gadget = applicationContext.getBean("gadget", List.class);
        gadget.forEach(System.out::println);
        System.out.println("---------------------------------------------------------------------------------");

        List<ClinicDTO> clinic = applicationContext.getBean("clinic", List.class);
        clinic.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<HotelRoomDTO> hotelRoom = applicationContext.getBean("hotelRoom", List.class);
        hotelRoom.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<CourseDTO> course = applicationContext.getBean("course", List.class);
        course.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<InsuranceDTO> insurance = applicationContext.getBean("insurance", List.class);
        insurance.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<EventDTO> event = applicationContext.getBean("event", List.class);
        event.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<GymDTO> gym = applicationContext.getBean("gym", List.class);
        gym.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<LaptopDTO> laptop = applicationContext.getBean("laptop", List.class);
        laptop.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<TrainDTO> train = applicationContext.getBean("train", List.class);
        train.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<PaintingDTO> painting = applicationContext.getBean("painting", List.class);
        painting.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<HospitalDTO> hospital = applicationContext.getBean("hospital", List.class);
        hospital.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<AirportDTO> airport = applicationContext.getBean("airport", List.class);
        airport.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<StationDTO> station = applicationContext.getBean("station", List.class);
        station.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");


        List<MallDTO> mall = applicationContext.getBean("mall", List.class);
        mall.forEach(System.out::println);
        System.out.println("---------------------------------------------------------------------------------");

        List<ParkDTO> park = applicationContext.getBean("park", List.class);
        park.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<MuseumDTO> museum = applicationContext.getBean("museum", List.class);
        museum.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<LibraryDTO> library = applicationContext.getBean("library", List.class);
        library.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<FruitDTO> fruits = applicationContext.getBean("fruits", List.class);
        fruits.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<VegetableDTO> vegetables = applicationContext.getBean("vegetables", List.class);
        vegetables.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<GrainDTO> grains = applicationContext.getBean("grains", List.class);
        grains.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<SpiceDTO> spices = applicationContext.getBean("spices", List.class);
        spices.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");

        List<DairyDTO> dairy = applicationContext.getBean("dairy", List.class);
        dairy.forEach(System.out::println);
        System.out.println("------------------------------------------------------------");


        System.out.println("main ended");
    }
}
