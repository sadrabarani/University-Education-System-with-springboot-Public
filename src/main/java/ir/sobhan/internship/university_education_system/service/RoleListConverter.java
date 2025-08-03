package ir.sobhan.internship.university_education_system.service;
import ir.sobhan.internship.university_education_system.model.entities.Role;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Converter(autoApply = true)
public class RoleListConverter implements AttributeConverter<List<Role>, String> {

    private static final String SPLIT_CHAR = ",";

    @Override
    public String convertToDatabaseColumn(List<Role> roles) {
        if (roles == null || roles.isEmpty()) {
            return "";
        }
        return roles.stream().map(Role::name).collect(Collectors.joining(SPLIT_CHAR));
    }

    @Override
    public List<Role> convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isEmpty()) {
            return List.of();
        }
        return Arrays.stream(dbData.split(SPLIT_CHAR))
                .map(String::trim)
                .map(Role::valueOf)
                .collect(Collectors.toList());
    }
}

