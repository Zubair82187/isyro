package isyro_backend.helper_classes;

import isyro_backend.enums.Availability;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import java.util.Locale;


@Component
public class AvailabilityConverter implements Converter<String, Availability> {

    @Override
    public Availability convert(String source) {
        return Availability.valueOf(
                source.trim().toUpperCase(Locale.ROOT)
        );
    }
}
