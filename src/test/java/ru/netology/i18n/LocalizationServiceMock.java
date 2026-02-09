package ru.netology.i18n;

import ru.netology.entity.Country;

public class LocalizationServiceMock implements LocalizationService {
    public Country country;
    @Override
    public String locale(Country country) {
        return country.toString();
    }
}
