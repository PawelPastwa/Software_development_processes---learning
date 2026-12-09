package com.example;

import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class NamingRefactored {

    // 1. Zgodność z funkcjonalnością

    /* ORYGINAŁ:
    public Date d; // data rejestracji użytkownika
    public List<Item> get(User user) {...}; //znajdź przedmioty
    */

    public Date registrationDate;
    public List<Item> getPurchasedItems(User user) { return new ArrayList<>(); }

    // 2. Unikanie dezinformacji

    /* ORYGINAŁ:
    public Payments[] PaymentList;
    private int piConstant;
    protected ArrayList<Member> memberMap;
    */

    public Payment[] payments;
    public final double PI_CONSTANT = 3.14159;
    protected ArrayList<Member> members;

    // 3. Unikanie skróconych nazw

    /* ORYGINAŁ:
    public URL u;
    private List<User> ul;
    public double[] dTable;
    */

    public URL url;
    private List<User> userList;
    public double[] dataTable;

    // 4. Klasy to rzeczowniki, metody to czasowniki

    /* ORYGINAŁ:
    public class TemperatureLoad {
        public double[] loader(File f) {...}
        public File saver(double[] t) {...}
    }
    class CreateWeatherData {
        private WindData wind() {...}
        private PressureData pressure() {...}
        private TemperatureLoad temperatures(double[] t) {...}
    }
    */

    public class TemperatureLoader {
        public double[] load(File f) { return new double[0]; }
        public File save(double[] t) { return new File(""); }
    }

    class WeatherDataCreator {
        private WindData createWindData() { return new WindData(); }
        private PressureData createPressureData() { return new PressureData(); }
        private TemperatureLoader createTemperatureLoader(double[] t) { return new TemperatureLoader(); }
    }

    // 5. Jedno słowo na jedno pojęcie

    /* ORYGINAŁ:
    public class HospitalVisit{
        public Patient createPatient(String name, String identity) {...}
        public Visit makeVisit(Date d, Patient p) {...}
        public VisitReport produceVisitReport(Date d, Patient p, Visit v) {...}
    }
    */

    public class HospitalVisit {
        public Patient createPatient(String name, String identity) { return new Patient(); }
        public Visit createVisit(Date d, Patient p) { return new Visit(); }
        public VisitReport createVisitReport(Date d, Patient p, Visit v) { return new VisitReport(); }
    }

    // 6. Nazwy z domeny rozwiązań

    /* ORYGINAŁ:
    public class Shop extends RestController {...}
    public interface Drivers extends CrudRepository{...}
    public class Foods extends Service {...}
    public class Payment extend Facade {...}
    */

    public class ShopController extends RestController {}
    public interface DriverRepository extends CrudRepository {}
    public class FoodService extends Service {}
    public class PaymentFacade extends Facade {}

    // 7. Nazwy z domeny problemu (brak redundancji)

    /* ORYGINAŁ:
    public class Car extends Vehicle{
        private String cBrand;
        private String cType;
        private String cPlateNumber;
        public Car get() { return this; }
        public void set(Car c) { this.cPlateNumber = c.getPlateNumber(); }
        public void modify(Car c) { this.cBrand = c.getBrand(); }
        public void change(Car c) { this.cType = c.getModel(); }
    }
    */

    public class Car extends Vehicle {
        private String brand;
        private String model;
        private String plateNumber;

        public Car getCar() { return this; }
        public void updatePlateNumber(Car c) { this.plateNumber = c.getPlateNumber(); }
        public void updateBrand(Car c) { this.brand = c.getBrand(); }
        public void updateModel(Car c) { this.model = c.getModel(); }
    }

    // 8. Unikanie zbyt długich nazw

    /* ORYGINAŁ:
    public class AnimalWhichEatMilkWhenItIsYoung {...}
    private class PrivateClassForSecretPersistance {...}
    public String getNameOfUserWhichIsNewAndIsLoggedIn(Date t) {...}
    */

    public class Mammal {}
    private class SecretPersistence {}
    public String getNewLoggedInUserName(Date t) { return ""; }

    // 9. Stałe i wyliczenia zamiast magicznych liczb

    /* ORYGINAŁ:
    if (i == 3.14 && r > 0) { p = 2 * i * r; }
    int secondsInHour = 3600;
    int alarmType = 4;
    int us = 3;
    int r;
    if (us == 1 || us > 2 && us < 5 || us == 8) {
        System.out.println("User has appropriate permissions");
        r = alarm(3, 9, 15, "user");
        switch(r) { ... }
    }
    */

    final double PI = 3.14;
    final int SECONDS_IN_HOUR = 3600;
    int year;

    enum AlarmType { LOW, MEDIUM, HIGH, CRITICAL }
    enum ProcessType { FIRST, SECOND, THIRD, FIFTH }

    public void processAlarm(AlarmType alarm, ProcessType process) {
        if (alarm == AlarmType.CRITICAL) {
            System.out.println("User has appropriate permissions");
            switch (process) {
                case FIRST: doFirstProcess(); break;
                case SECOND: doSecondProcess(); break;
                case FIFTH: doFifthProcess(SECONDS_IN_HOUR); break;
                default: doThirdProcess(year);
            }
        }
    }
}