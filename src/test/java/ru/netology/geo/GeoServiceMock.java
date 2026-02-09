package ru.netology.geo;

import ru.netology.entity.Country;
import ru.netology.entity.Location;

public class GeoServiceMock implements GeoService {

    public Location location;// = new Location("Msk", Country.RUSSIA, "Lenina", 1);

    @Override
    public Location byIp(String ip) {
        return location;
    }

    @Override
    public Location byCoordinates(double latitude, double longitude) {
        return location;
    }
}
