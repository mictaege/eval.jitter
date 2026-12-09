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

    @OnlyIf(Flavour.ESA)
    @Test
    void gatedInWhenEu() {
        assertThat(new KotlinGadgets().gatedInWhen(1), equalTo("EU"));
        assertThat(new KotlinGadgets().gatedInWhen(2), equalTo("OTHER"));
    }

    @OnlyIf({ Flavour.NASA, Flavour.ROSKOSMOS })
    @Test
    void gatedInWhenNoneEu() {
        assertThat(new KotlinGadgets().gatedInWhen(1), equalTo("NONE-EU"));
    }

    @OnlyIf(Flavour.ESA)
    @Test
    void gatedInTryEu() {
        assertThat(new KotlinGadgets().gatedInTry(), equalTo("EU"));
    }

    @OnlyIf({ Flavour.NASA, Flavour.ROSKOSMOS })
    @Test
    void gatedInTryNoneEu() {
        assertThat(new KotlinGadgets().gatedInTry(), equalTo("NONE-EU"));
    }

    @OnlyIf(Flavour.ESA)
    @Test
    void gatedBlockInLoopEu() {
        assertThat(new KotlinGadgets().gatedBlockInLoop(), equalTo("plainEU0EU1"));
    }

    @OnlyIf({ Flavour.NASA, Flavour.ROSKOSMOS })
    @Test
    void gatedBlockInLoopNoneEu() {
        assertThat(new KotlinGadgets().gatedBlockInLoop(), equalTo("plainNONE-EU0NONE-EU1"));
    }

}
