package com.rfaic.poc.protection.pii;

import java.util.*;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

@Service
public class PiiProtectionService {

    private final PiiProtectionProperties properties;

    private final Set<String> restrictedFields;

    private static final Pattern SSN_PATTERN =
        Pattern.compile(
            "(?<!\\d)\\d{3}-\\d{2}-\\d{4}(?!\\d)"
        );

    private static final Pattern EMAIL_PATTERN =
        Pattern.compile(
            "[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}"
        );

    private static final Pattern PHONE_PATTERN =
        Pattern.compile(
            "(?<!\\d)(?:\\+1[-.\\s]?)?" +
            "(?:\\(\\d{3}\\)|\\d{3})[-.\\s]?" +
            "\\d{3}[-.\\s]?\\d{4}(?!\\d)"
        );

    public PiiProtectionService(
            PiiProtectionProperties properties) {

        this.properties = properties;

        if (!properties.isEnabled()
                || properties.getRestrictedFields() == null
                || properties.getRestrictedFields().isEmpty()) {

            throw new IllegalStateException(
                "PII_PROTECTION_CONFIGURATION_INVALID"
            );
        }

        this.restrictedFields = new HashSet<>();

        properties.getRestrictedFields()
            .forEach(field ->
                restrictedFields.add(normalize(field))
            );
    }

    public Map<String, Object> protect(
            Map<String, Object> response) {

        if (response == null) {
            throw new PiiProtectionException();
        }

        return protectMap(response);
    }

    private Map<String, Object> protectMap(
            Map<?, ?> source) {

        Map<String, Object> result =
            new LinkedHashMap<>();

        for (Map.Entry<?, ?> entry : source.entrySet()) {

            if (!(entry.getKey() instanceof String key)) {
                throw new PiiProtectionException();
            }

            if (restrictedFields.contains(normalize(key))) {
                continue;
            }

            validateText(key);

            result.put(
                key,
                protectValue(entry.getValue())
            );
        }

        return result;
    }

    private Object protectValue(Object value) {

        if (value instanceof Map<?, ?> map) {
            return protectMap(map);
        }

        if (value instanceof List<?> list) {

            List<Object> protectedList =
                new ArrayList<>();

            for (Object item : list) {
                protectedList.add(protectValue(item));
            }

            return protectedList;
        }

        if (value instanceof String text) {

            validateText(text);

            return text;
        }

        if (value == null
                || value instanceof Number
                || value instanceof Boolean) {

            return value;
        }

        throw new PiiProtectionException();
    }

    private void validateText(String text) {

        if (!properties.isDetectSensitiveText()) {
            return;
        }

        if (SSN_PATTERN.matcher(text).find()
                || EMAIL_PATTERN.matcher(text).find()
                || PHONE_PATTERN.matcher(text).find()) {

            throw new PiiProtectionException();
        }
    }

    private String normalize(String fieldName) {

        return fieldName
            .replaceAll("[^a-zA-Z0-9]", "")
            .toLowerCase(Locale.ROOT);
    }
}
