package com.ensurance.order.enums;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InsuranceTypesEnumTest {

    @Test
    void fromString_vida_returnsLife() {
        assertThat(InsuranceTypesEnum.fromString("VIDA")).isEqualTo(InsuranceTypesEnum.LIFE);
    }

    @Test
    void fromString_auto_returnsAuto() {
        assertThat(InsuranceTypesEnum.fromString("AUTO")).isEqualTo(InsuranceTypesEnum.AUTO);
    }

    @Test
    void fromString_residential_returnsResidential() {
        assertThat(InsuranceTypesEnum.fromString("RESIDÊNCIAL")).isEqualTo(InsuranceTypesEnum.RESIDENTIAL);
    }

    @Test
    void fromString_negocios_returnsBusiness() {
        assertThat(InsuranceTypesEnum.fromString("NEGÓCIOS")).isEqualTo(InsuranceTypesEnum.BUSINESS);
    }

    @Test
    void fromString_outros_returnsOther() {
        assertThat(InsuranceTypesEnum.fromString("OUTROS")).isEqualTo(InsuranceTypesEnum.OTHER);
    }

    @Test
    void fromString_caseInsensitive_matches() {
        assertThat(InsuranceTypesEnum.fromString("vida")).isEqualTo(InsuranceTypesEnum.LIFE);
        assertThat(InsuranceTypesEnum.fromString("auto")).isEqualTo(InsuranceTypesEnum.AUTO);
    }

    @Test
    void fromString_unknownValue_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> InsuranceTypesEnum.fromString("UNKNOWN"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("UNKNOWN");
    }
}
