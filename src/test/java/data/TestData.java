package data;

import com.github.javafaker.Faker;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

public class TestData {
    public static final String BASE_URL = "https://qa-scooter.praktikum-services.ru";
    public static Faker fakeData = new Faker();
    public static final String RANDOM_LOGIN = fakeData.name().username() + System.currentTimeMillis();
    public static final String RANDOM_PASSWORD = "1234" + System.currentTimeMillis();

    public static String getRandomLogin() {
        return fakeData.name().username() + System.currentTimeMillis();
    }

    public static String getRandomPassword() {
        return "1234" + System.currentTimeMillis();
    }

    public static final int ADD_DAYS = fakeData.number().numberBetween(0, 8);
    public static final String FIRST_NAME = fakeData.name().firstName();
    public static final String LAST_NAME = fakeData.name().lastName();
    public static final String ADDRESS = fakeData.address().streetAddress();
    public static final String METRO_STATION = String.valueOf(fakeData.number().numberBetween(1, 40));
    public static final String PHONE = "79" + fakeData.number().numberBetween(100000000, 900000000);
    public static final String RENT_TIME = String.valueOf(fakeData.number().numberBetween(1, 5));
    public static final String DELIVERY_DATE = LocalDate.now().plusDays(ADD_DAYS).format(DateTimeFormatter.ISO_LOCAL_DATE);
    public static final String COMMENT = fakeData.rickAndMorty().character();
    public static final List<String> COLOR_BLACK = Arrays.asList("BLACK");
    public static final List<String> COLOR_GREY = Arrays.asList("GREY");
    public static final List<String> COLOR_BLACK_AND_GREY = Arrays.asList("BLACK", "GREY");
    public static final List<String> COLOR_NONE = Arrays.asList();
}
