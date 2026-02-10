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
        /*
        //Заглушки созданные при помощи класса Mock
        GeoServiceMock geoServiceMock = new GeoServiceMock();
        geoServiceMock.setLocation(new Location("MSK", Country.RUSSIA, "Lenina", 1));

        LocalizationServiceMock localizationServiceMock = new LocalizationServiceMock();
        localizationServiceMock.setCountry(Country.RUSSIA); //country = Country.RUSSIA;
        LocalizationServiceImpl localizationService = new LocalizationServiceImpl();
        */

        //Заглушки созданные при помощи Mockito
        GeoServiceImpl geoService = Mockito.mock(GeoServiceImpl.class);
        Mockito.when(geoService.byIp(GeoServiceImpl.MOSCOW_IP)).thenReturn(new Location("MSK", Country.RUSSIA, "Lenina", 1));

        LocalizationServiceImpl localizationService = Mockito.mock(LocalizationServiceImpl.class);
        Mockito.when(localizationService.locale(geoService.byIp(GeoServiceImpl.MOSCOW_IP).getCountry())).thenReturn("Добро пожаловать");

        assertEquals(localizationService.locale(Country.RUSSIA), "Добро пожаловать");
    }

    @Test
    void MessageSenderImplTestEnglishText() {
        //проверка на английский текст
        /*
        //Заглушки созданные при помощи класса Mock
        GeoServiceMock geoServiceMock = new GeoServiceMock();
        geoServiceMock.setLocation(new Location("QWE", Country.USA, "Len", 1));
        GeoServiceImpl geoService = new GeoServiceImpl();

        LocalizationServiceMock localizationServiceMock = new LocalizationServiceMock();
        localizationServiceMock.setCountry(Country.USA);
        LocalizationServiceImpl localizationService = new LocalizationServiceImpl();
        */

        //Заглушки созданные при помощи Mockito
        GeoServiceImpl geoService = Mockito.mock(GeoServiceImpl.class);
        Mockito.when(geoService.byIp(GeoServiceImpl.NEW_YORK_IP)).thenReturn(new Location("NEW_YORK", Country.USA, "Len", 1));

        LocalizationServiceImpl localizationService = Mockito.mock(LocalizationServiceImpl.class);
        Mockito.when(localizationService.locale(geoService.byIp(GeoServiceImpl.NEW_YORK_IP).getCountry())).thenReturn("Welcome");

        assertEquals(localizationService.locale(Country.USA), "Welcome");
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
