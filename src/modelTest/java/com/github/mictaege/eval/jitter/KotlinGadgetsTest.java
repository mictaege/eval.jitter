package com.github.mictaege.eval.jitter;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

import com.github.mictaege.jitter.api.OnlyIf;

class KotlinGadgetsTest {

    @OnlyIf(Flavour.ESA)
    @Test
    void gatedTextEu() {
        assertThat(new KotlinGadgets().gatedText(), equalTo("EU"));
    }

    @OnlyIf({ Flavour.NASA, Flavour.ROSKOSMOS })
    @Test
    void gatedTextNoneEu() {
        assertThat(new KotlinGadgets().gatedText(), equalTo("NONE-EU"));
    }

    @OnlyIf(Flavour.ESA)
    @Test
    void gatedValueTextEu() {
        assertThat(new KotlinGadgets().gatedValueText(), equalTo("EU"));
    }

    @OnlyIf({ Flavour.NASA, Flavour.ROSKOSMOS })
    @Test
    void gatedValueTextNoneEu() {
        assertThat(new KotlinGadgets().gatedValueText(), equalTo("NONE-EU"));
    }

    @OnlyIf(Flavour.ESA)
    @Test
    void gatedTextNamedEu() {
        assertThat(new KotlinGadgets().gatedTextNamed(), equalTo("EU"));
    }

    @OnlyIf({ Flavour.NASA, Flavour.ROSKOSMOS })
    @Test
    void gatedTextNamedNoneEu() {
        assertThat(new KotlinGadgets().gatedTextNamed(), equalTo("NONE-EU"));
    }

    @OnlyIf(Flavour.ESA)
    @Test
    void gatedValueTextNamedEu() {
        assertThat(new KotlinGadgets().gatedValueTextNamed(), equalTo("EU"));
    }

    @OnlyIf({ Flavour.NASA, Flavour.ROSKOSMOS })
    @Test
    void gatedValueTextNamedNoneEu() {
        assertThat(new KotlinGadgets().gatedValueTextNamed(), equalTo("NONE-EU"));
    }

}
