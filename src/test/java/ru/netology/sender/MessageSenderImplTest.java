package ru.netology.sender;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import ru.netology.entity.Country;
import ru.netology.entity.Location;
import ru.netology.geo.GeoServiceImpl;
import ru.netology.geo.GeoServiceMock;
import ru.netology.i18n.LocalizationServiceImpl;
import ru.netology.i18n.LocalizationServiceMock;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MessageSenderImplTest {
    @Test
    void MessageSenderImplTestRussionText() {
        //проверка на русский текст
        GeoServiceMock geoServiceMock = new GeoServiceMock();
        geoServiceMock.setLocation(new Location("MSK", Country.RUSSIA, "Lenina", 1));

        LocalizationServiceMock localizationServiceMock = new LocalizationServiceMock();
        localizationServiceMock.setCountry(Country.RUSSIA); //country = Country.RUSSIA;
        LocalizationServiceImpl localizationService = new LocalizationServiceImpl();

        assertEquals(localizationService.locale(localizationServiceMock.getCountry()), "Добро пожаловать");
        /*if (geoServiceMock.byIp(GeoServiceImpl.MOSCOW_IP).getCountry().equals(Country.RUSSIA)) {
            if (localizationService.locale(localizationServiceMock.country).equals("Добро пожаловать")) {
                MessageSenderImpl messageSender = new MessageSenderImpl(geoService, localizationService);

                Map<String, String> headers = new HashMap<>();
                headers.put(GeoServiceImpl.MOSCOW_IP, GeoServiceImpl.MOSCOW_IP);
            }
        }*/
    }

    @Test
    void MessageSenderImplTestEnglishText() {
        //проверка на английский текст
        GeoServiceMock geoServiceMock = new GeoServiceMock();
        geoServiceMock.setLocation(new Location("QWE", Country.USA, "Len", 1));
        GeoServiceImpl geoService = new GeoServiceImpl();

        LocalizationServiceMock localizationServiceMock = new LocalizationServiceMock();
        localizationServiceMock.setCountry(Country.USA);
        LocalizationServiceImpl localizationService = new LocalizationServiceImpl();

        assertEquals(localizationService.locale(localizationServiceMock.getCountry()), "Welcome");
    }

    @Test
    void byIpTest() {
        Location location = new Location("MSK", Country.RUSSIA, "Lenina", 1);
        GeoServiceImpl geoService = new GeoServiceImpl();

        assertEquals(location.getCountry(), geoService.byIp(GeoServiceImpl.MOSCOW_IP).getCountry());
    }

    @Test
    void localeTest() {
        Country country = Country.RUSSIA;
        LocalizationServiceImpl localizationService = new LocalizationServiceImpl();

        assertEquals(localizationService.locale(country), "Добро пожаловать");
    }
}
