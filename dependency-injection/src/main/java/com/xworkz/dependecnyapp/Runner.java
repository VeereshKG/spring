package com.xworkz.dependecnyapp;

import com.xworkz.dependecnyapp.airport.Airport;
import com.xworkz.dependecnyapp.airport.Terminal;
import com.xworkz.dependecnyapp.airportsecurity.AirportSecurity;
import com.xworkz.dependecnyapp.amazon.Amazon;
import com.xworkz.dependecnyapp.apartment.Apartment;
import com.xworkz.dependecnyapp.apartment.Security;
import com.xworkz.dependecnyapp.atm.Atm;
import com.xworkz.dependecnyapp.atm.Cash;
import com.xworkz.dependecnyapp.bank.Account;
import com.xworkz.dependecnyapp.bank.Bank;
import com.xworkz.dependecnyapp.banklocker.Assests;
import com.xworkz.dependecnyapp.banklocker.BankLocker;
import com.xworkz.dependecnyapp.browser.Browser;
import com.xworkz.dependecnyapp.bus.Bus;
import com.xworkz.dependecnyapp.bus.Driver;
import com.xworkz.dependecnyapp.camera.Camera;
import com.xworkz.dependecnyapp.camera.Lens;
import com.xworkz.dependecnyapp.cinemahall.CinemaHall;
import com.xworkz.dependecnyapp.cinemahall.TicketCounter;
import com.xworkz.dependecnyapp.college.College;
import com.xworkz.dependecnyapp.college.Student;
import com.xworkz.dependecnyapp.company.Company;
import com.xworkz.dependecnyapp.company.Hr;
import com.xworkz.dependecnyapp.computer.CPU;
import com.xworkz.dependecnyapp.computer.Computer;
import com.xworkz.dependecnyapp.config.DependencyConfiguration;
import com.xworkz.dependecnyapp.court.Court;
import com.xworkz.dependecnyapp.court.Judge;
import com.xworkz.dependecnyapp.courtcase.CourtCase;
import com.xworkz.dependecnyapp.customer.Address;
import com.xworkz.dependecnyapp.customer.Customer;
import com.xworkz.dependecnyapp.dam.Dam;
import com.xworkz.dependecnyapp.datacenter.DataCenter;
import com.xworkz.dependecnyapp.director.Director;
import com.xworkz.dependecnyapp.director.Movie;
import com.xworkz.dependecnyapp.election.Election;
import com.xworkz.dependecnyapp.factory.Factory;
import com.xworkz.dependecnyapp.factory.Machine;
import com.xworkz.dependecnyapp.fire.FireStation;
import com.xworkz.dependecnyapp.flight.Flight;
import com.xworkz.dependecnyapp.flight.Pilot;
import com.xworkz.dependecnyapp.gym.Gym;
import com.xworkz.dependecnyapp.gym.Trainer;
import com.xworkz.dependecnyapp.hospital.Doctor;
import com.xworkz.dependecnyapp.hospital.Hospital;
import com.xworkz.dependecnyapp.hotel.Floor;
import com.xworkz.dependecnyapp.hotel.Hotel;
import com.xworkz.dependecnyapp.browser.Internet;
import com.xworkz.dependecnyapp.amazon.Product;
import com.xworkz.dependecnyapp.hplaptop.Battery;
import com.xworkz.dependecnyapp.hplaptop.HpLaptop;
import com.xworkz.dependecnyapp.institute.Institute;
import com.xworkz.dependecnyapp.institute.Trainee;
import com.xworkz.dependecnyapp.itcompany.Employee;
import com.xworkz.dependecnyapp.itcompany.ItCompany;
import com.xworkz.dependecnyapp.laptop.Laptop;
import com.xworkz.dependecnyapp.laptop.OperatingSystem;
import com.xworkz.dependecnyapp.library.Book;
import com.xworkz.dependecnyapp.library.Library;
import com.xworkz.dependecnyapp.mall.Mall;
import com.xworkz.dependecnyapp.mall.Shops;
import com.xworkz.dependecnyapp.mining.MiningSite;
import com.xworkz.dependecnyapp.mobile.Mobile;
import com.xworkz.dependecnyapp.mobile.Sim;
import com.xworkz.dependecnyapp.multispecalityhospital.MultiSpecalityHospital;
import com.xworkz.dependecnyapp.multispecalityhospital.Patients;
import com.xworkz.dependecnyapp.music.MusicSystem;
import com.xworkz.dependecnyapp.music.Speaker;
import com.xworkz.dependecnyapp.news.NewsChannel;
import com.xworkz.dependecnyapp.news.Reporter;
import com.xworkz.dependecnyapp.office.Office;
import com.xworkz.dependecnyapp.office.Printer;
import com.xworkz.dependecnyapp.passport.PassportOffice;
import com.xworkz.dependecnyapp.policestation.PoliceOfficer;
import com.xworkz.dependecnyapp.policestation.PoliceStation;
import com.xworkz.dependecnyapp.port.Port;
import com.xworkz.dependecnyapp.postoffice.PostOffice;
import com.xworkz.dependecnyapp.postoffice.Postman;
import com.xworkz.dependecnyapp.power.PowerPlant;
import com.xworkz.dependecnyapp.projector.Cinema;
import com.xworkz.dependecnyapp.projector.Projector;
import com.xworkz.dependecnyapp.restaurant.Chef;
import com.xworkz.dependecnyapp.restaurant.Restaurant;
import com.xworkz.dependecnyapp.runway.KiaAirport;
import com.xworkz.dependecnyapp.runway.Runway;
import com.xworkz.dependecnyapp.satellite.WeatherReport;
import com.xworkz.dependecnyapp.school.School;
import com.xworkz.dependecnyapp.school.Teacher;
import com.xworkz.dependecnyapp.shop.Owner;
import com.xworkz.dependecnyapp.shop.Shop;
import com.xworkz.dependecnyapp.space.SpaceMission;
import com.xworkz.dependecnyapp.stock.StockMarket;
import com.xworkz.dependecnyapp.temple.Priest;
import com.xworkz.dependecnyapp.temple.Temple;
import com.xworkz.dependecnyapp.tractor.Farm;
import com.xworkz.dependecnyapp.tractor.Tractor;
import com.xworkz.dependecnyapp.train.Engine;
import com.xworkz.dependecnyapp.train.Train;
import com.xworkz.dependecnyapp.tv.Remote;
import com.xworkz.dependecnyapp.tv.TV;
import com.xworkz.dependecnyapp.village.Panchayat;
import com.xworkz.dependecnyapp.village.Village;
import com.xworkz.dependecnyapp.watch.SmartWatch;
import com.xworkz.dependecnyapp.watch.Strap;
import com.xworkz.dependecnyapp.zoo.Animal;
import com.xworkz.dependecnyapp.zoo.Zoo;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Runner {

    public static void main(String[] args) {
        System.out.println("main started");

        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(DependencyConfiguration.class);

        Amazon amazon = applicationContext.getBean(Amazon.class);
        System.out.println("Amazon--> " + amazon);

        Product product = amazon.getProduct();
        System.out.println("product--> " + product);
        System.out.println("-----------------------------------------------------------");


        Browser browser = applicationContext.getBean(Browser.class);
        System.out.println("browser--> " + browser);

        Internet internet = browser.getInternet();
        System.out.println("internet -- >" + internet);
        System.out.println("-------------------------------------------------------");

        Hotel hotel = applicationContext.getBean(Hotel.class);
        System.out.println("hotel-->" + hotel);

        Floor floor = hotel.getFloor();
        System.out.println("floor--> " + floor);
        System.out.println("--------------------------------------------------");

        Airport airport = applicationContext.getBean(Airport.class);
        System.out.println("Airport -- >" + airport);

        Terminal terminal = airport.getTerminal();
        System.out.println("terminal-->" + terminal);
        System.out.println("---------------------------------------------------------");


        Institute institute = applicationContext.getBean(Institute.class);
        System.out.println("Institute -- >" + institute);

        Trainee trainee = institute.getTrainee();
        System.out.println("trainee-->" + trainee);
        System.out.println("---------------------------------------------------------");

        Laptop laptop = applicationContext.getBean(Laptop.class);
        System.out.println("laptop --> " + laptop);

        OperatingSystem os = laptop.getOperatingSystem();
        System.out.println("operatingSystem --> " + os);
        System.out.println("----------------------------------");

        Mobile mobile = applicationContext.getBean(Mobile.class);
        System.out.println("mobile --> " + mobile);

        Sim sim = mobile.getSim();
        System.out.println("sim --> " + sim);
        System.out.println("----------------------------------");

        College college = applicationContext.getBean(College.class);
        System.out.println("college-->" + college);

        Student student = college.getStudent();
        System.out.println("student-->" + student);
        System.out.println("----------------------------------------------");

        School school = applicationContext.getBean(School.class);
        System.out.println("school --> " + school);

        Teacher teacher = school.getTeacher();
        System.out.println("teacher --> " + teacher);
        System.out.println("----------------------------------");

        Hospital hospital = applicationContext.getBean(Hospital.class);
        System.out.println("hospital --> " + hospital);

        Doctor doctor = hospital.getDoctor();
        System.out.println("doctor --> " + doctor);
        System.out.println("----------------------------------");

        Library library = applicationContext.getBean(Library.class);
        System.out.println("library --> " + library);

        Book book = library.getBook();
        System.out.println("Book --> " + book);
        System.out.println("----------------------------------");

        Bank bank = applicationContext.getBean(Bank.class);
        System.out.println("bank --> " + bank);

        Account account = bank.getAccount();
        System.out.println("account --> " + account);
        System.out.println("----------------------------------");

        Atm atm = applicationContext.getBean(Atm.class);
        System.out.println("atm --> " + atm);

        Cash cash = atm.getCash();
        System.out.println("cash --> " + cash);
        System.out.println("----------------------------------");

        Company company = applicationContext.getBean(Company.class);
        System.out.println("company --> " + company);

        Hr hr = company.getHr();
        System.out.println("hr --> " + hr);
        System.out.println("----------------------------------");

        Restaurant restaurant = applicationContext.getBean(Restaurant.class);
        System.out.println("restaurant --> " + restaurant);

        Chef chef = restaurant.getChef();
        System.out.println("chef --> " + chef);
        System.out.println("----------------------------------");

        Bus bus = applicationContext.getBean(Bus.class);
        System.out.println("bus --> " + bus);

        Driver driver = bus.getDriver();
        System.out.println("driver --> " + driver);
        System.out.println("----------------------------------");

        Customer customer = applicationContext.getBean(Customer.class);
        System.out.println("customer --> " + customer);

        Address address = customer.getAddress();
        System.out.println("address --> " + address);
        System.out.println("----------------------------------");

        Flight flight = applicationContext.getBean(Flight.class);
        System.out.println("flight --> " + flight);

        Pilot pilot = flight.getPilot();
        System.out.println("pilot --> " + pilot);
        System.out.println("----------------------------------");

        Movie movie = applicationContext.getBean(Movie.class);
        System.out.println("movie --> " + movie);

        Director director = movie.getDirector();
        System.out.println("director --> " + director);
        System.out.println("----------------------------------");

        Shop shop = applicationContext.getBean(Shop.class);
        System.out.println("shop --> " + shop);

        Owner owner = shop.getOwner();
        System.out.println("owner --> " + owner);
        System.out.println("----------------------------------");

        Gym gym = applicationContext.getBean(Gym.class);
        System.out.println("gym --> " + gym);

        Trainer trainer = gym.getTrainer();
        System.out.println("trainer --> " + trainer);
        System.out.println("----------------------------------");

        Train train = applicationContext.getBean(Train.class);
        System.out.println("train --> " + train);

        Engine engine = train.getEngine();
        System.out.println("engine --> " + engine);
        System.out.println("----------------------------------");

        Computer computer = applicationContext.getBean(Computer.class);
        System.out.println("computer --> " + computer);

        CPU cpu = computer.getCpu();
        System.out.println("cpu --> " + cpu);
        System.out.println("----------------------------------");

        Village village = applicationContext.getBean(Village.class);
        System.out.println("village --> " + village);

        Panchayat panchayat = village.getPanchayat();
        System.out.println("panchayat --> " + panchayat);
        System.out.println("----------------------------------");

        NewsChannel channel = applicationContext.getBean(NewsChannel.class);
        System.out.println("newsChannel --> " + channel);

        Reporter reporter = channel.getReporter();
        System.out.println("reporter --> " + reporter);
        System.out.println("----------------------------------");

        MusicSystem musicSystem = applicationContext.getBean(MusicSystem.class);
        System.out.println("musicSystem --> " + musicSystem);

        Speaker speaker = musicSystem.getSpeaker();
        System.out.println("speaker --> " + speaker);
        System.out.println("----------------------------------");

        Camera camera = applicationContext.getBean(Camera.class);
        System.out.println("camera --> " + camera);

        Lens lens = camera.getLens();
        System.out.println("lens --> " + lens);
        System.out.println("----------------------------------");

        TV tv = applicationContext.getBean(TV.class);
        System.out.println("tv --> " + tv);

        Remote remote = tv.getRemote();
        System.out.println("remote --> " + remote);
        System.out.println("----------------------------------");

        SmartWatch watch = applicationContext.getBean(SmartWatch.class);
        System.out.println("watch --> " + watch);

        Strap strap = watch.getStrap();
        System.out.println("strap --> " + strap);
        System.out.println("----------------------------------");

        Farm farm = applicationContext.getBean(Farm.class);
        System.out.println("farm --> " + farm);

        Tractor tractor = farm.getTractor();
        System.out.println("tractor --> " + tractor);
        System.out.println("----------------------------------");

        Cinema cinema = applicationContext.getBean(Cinema.class);
        System.out.println("cinema --> " + cinema);

        Projector projector = cinema.getProjector();
        System.out.println("projector --> " + projector);
        System.out.println("----------------------------------");

        BankLocker locker = applicationContext.getBean(BankLocker.class);
        System.out.println("bankLocker --> " + locker);

        Assests assests = locker.getAssests();
        System.out.println("Assests --> " + assests);
        System.out.println("----------------------------------");

        Zoo zoo = applicationContext.getBean(Zoo.class);
        System.out.println("zoo --> " + zoo);

        Animal animal = zoo.getAnimal();
        System.out.println("animal --> " + animal);
        System.out.println("----------------------------------");

        KiaAirport kiaAirport = applicationContext.getBean(KiaAirport.class);
        System.out.println("airport --> " + kiaAirport);

        Runway runway = kiaAirport.getRunway();
        System.out.println("runway --> " + runway);
        System.out.println("----------------------------------");

        Court court = applicationContext.getBean(Court.class);
        System.out.println("court --> " + court);

        Judge judge = court.getJudge();
        System.out.println("judge --> " + judge);
        System.out.println("----------------------------------");

        Temple temple = applicationContext.getBean(Temple.class);
        System.out.println("temple --> " + temple);

        Priest priest = temple.getPriest();
        System.out.println("priest --> " + priest);
        System.out.println("----------------------------------");

        PostOffice postOffice = applicationContext.getBean(PostOffice.class);
        System.out.println("postOffice --> " + postOffice);

        Postman postman = postOffice.getPostman();
        System.out.println("postman --> " + postman);
        System.out.println("----------------------------------");

        Factory factory = applicationContext.getBean(Factory.class);
        System.out.println("factory --> " + factory);

        Machine machine = factory.getMachine();
        System.out.println("machine --> " + machine);
        System.out.println("----------------------------------");

       ItCompany itCompany  = applicationContext.getBean(ItCompany.class);
        System.out.println("itCompany --> " + itCompany);

        Employee employee = itCompany.getEmployee();
        System.out.println("employee --> " + employee);
        System.out.println("----------------------------------");

        Apartment apartment = applicationContext.getBean(Apartment.class);
        System.out.println("apartment --> " + apartment);

        Security security = apartment.getSecurity();
        System.out.println("security --> " + security);
        System.out.println("----------------------------------");

        Mall mall = applicationContext.getBean(Mall.class);
        System.out.println("mall --> " + mall);

        Shops shops = mall.getShop();
        System.out.println("shop --> " + shops);
        System.out.println("----------------------------------");

        MultiSpecalityHospital multiSpecalityHospital = applicationContext.getBean(MultiSpecalityHospital.class);
        System.out.println("hospital --> " + multiSpecalityHospital);

       Patients patients = multiSpecalityHospital.getPatients();
        System.out.println("patients -->"+patients);

        System.out.println("----------------------------------");

        PoliceStation policeStation = applicationContext.getBean(PoliceStation.class);
        System.out.println("policeStation --> " + policeStation);

        PoliceOfficer officer = policeStation.getPoliceOfficer();
        System.out.println("policeOfficer --> " + officer);
        System.out.println("----------------------------------");

        CinemaHall cinemaHall = applicationContext.getBean(CinemaHall.class);
        System.out.println("cinemaHall --> " + cinemaHall);

        TicketCounter counter = cinemaHall.getTicketCounter();
        System.out.println("ticketCounter --> " + counter);
        System.out.println("----------------------------------");

        Office office = applicationContext.getBean(Office.class);
        System.out.println("office --> " + office);

        Printer printer = office.getPrinter();
        System.out.println("printer --> " + printer);
        System.out.println("----------------------------------");

        HpLaptop hpLaptop = applicationContext.getBean(HpLaptop.class);
        System.out.println("hpLaptop-->"+hpLaptop);

       Battery battery = hpLaptop.getBattery();
        System.out.println("battery-->"+battery);
        System.out.println("---------------------------------------------------------");


        PassportOffice passportOffice = applicationContext.getBean(PassportOffice.class);
        System.out.println("office-->"+passportOffice);
        System.out.println(passportOffice.getPassportOfficer());
        System.out.println("-------------------------------------");


        CourtCase courtCase = applicationContext.getBean(CourtCase.class);
        System.out.println(courtCase);
        System.out.println(courtCase.getLawyer());
        System.out.println("--------------------------------------------");

        Election election = applicationContext.getBean(Election.class);
        System.out.println(election);
        System.out.println(election.getVotingMachine());
        System.out.println("----------------------------------------------------");


        WeatherReport report = applicationContext.getBean(WeatherReport.class);
        System.out.println(report);
        System.out.println(report.getSatellite());
        System.out.println("------------------------------------------");

        MiningSite site = applicationContext.getBean(MiningSite.class);
        System.out.println(site);
        System.out.println(site.getExcavator());
        System.out.println("---------------------------------------");

        AirportSecurity airportSecurity = applicationContext.getBean(AirportSecurity.class);
        System.out.println(airportSecurity);
        System.out.println(airportSecurity.getScanner());
        System.out.println("--------------------------------------------");

        SpaceMission mission = applicationContext.getBean(SpaceMission.class);
        System.out.println(mission);
        System.out.println(mission.getRocket());
        System.out.println("-----------------------------------------");


        StockMarket market = applicationContext.getBean(StockMarket.class);
        System.out.println(market);
        System.out.println(market.getBroker());
        System.out.println("-------------------------------------------");

        FireStation station = applicationContext.getBean(FireStation.class);
        System.out.println(station);
        System.out.println(station.getFireEngine());
        System.out.println("---------------------------------------------");

        Port port = applicationContext.getBean(Port.class);
        System.out.println(port);
        System.out.println(port.getCrane());
        System.out.println("----------------------------------------------------");

        PowerPlant plant = applicationContext.getBean(PowerPlant.class);
        System.out.println(plant);
        System.out.println(plant.getTurbine());
        System.out.println("------------------------------------------");


        DataCenter dc = applicationContext.getBean(DataCenter.class);
        System.out.println(dc);
        System.out.println(dc.getServer());
        System.out.println("-------------------------------------");

        Dam dam = applicationContext.getBean(Dam.class);
        System.out.println(dam);
        System.out.println(dam.getGate());
        System.out.println("----------------------------------------------");
        System.out.println("main ended");
    }
}
