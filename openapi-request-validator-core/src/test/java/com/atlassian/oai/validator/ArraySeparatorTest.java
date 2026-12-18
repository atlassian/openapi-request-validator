package com.atlassian.oai.validator;

import com.atlassian.oai.validator.interaction.request.ArraySeparator;
import io.swagger.v3.oas.models.parameters.Parameter;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.swagger.v3.oas.models.parameters.Parameter.StyleEnum.FORM;
import static io.swagger.v3.oas.models.parameters.Parameter.StyleEnum.PIPEDELIMITED;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ArraySeparatorTest {

    @Test
    public void pipeDelimitedValue_splitsOnlyOnPipes() {
        final ArraySeparator separator = ArraySeparator.from(new Parameter().name("tags").style(PIPEDELIMITED));

        assertFalse(separator.isMultiValueParam());
        assertIterableEquals(List.of("red,blue", "green"), separator.split("red,blue|green"));
    }

    @Test
    public void explodedForm_keepsEachOccurrenceAsOneItem() {
        final ArraySeparator separator = ArraySeparator.from(new Parameter().name("tags").style(FORM));

        assertTrue(separator.isMultiValueParam());
        assertIterableEquals(List.of("red,blue"), separator.split("red,blue"));
    }

    @Test
    public void unspecifiedStyle_splitsOnCommas() {
        final ArraySeparator separator = ArraySeparator.from(new Parameter().name("tags").in("query"));

        assertFalse(separator.isMultiValueParam());
        assertIterableEquals(List.of("red", "blue"), separator.split("red,blue"));
    }
}
