package com.github.mictaege.eval.jitter;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.instanceOf;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

import com.github.mictaege.jitter.api.OnlyIf;

class GatedBlocksTest {

    @OnlyIf(Flavour.ESA)
    @Test
    void gatedTextEu() {
        assertThat(new GatedBlocks().gatedText(), equalTo("EU"));
    }

    @OnlyIf({ Flavour.NASA, Flavour.ROSKOSMOS })
    @Test
    void gatedTextNoneEu() {
        assertThat(new GatedBlocks().gatedText(), equalTo("NONE-EU"));
    }

    @OnlyIf(Flavour.ESA)
    @Test
    void atomicLocalGatedTextEu() {
        assertThat(new GatedBlocks().atomicLocalGatedText(), equalTo("EU"));
    }

    @OnlyIf({ Flavour.NASA, Flavour.ROSKOSMOS })
    @Test
    void atomicLocalGatedTextNoneEu() {
        assertThat(new GatedBlocks().atomicLocalGatedText(), equalTo("NONE-EU"));
    }

    @OnlyIf(Flavour.ESA)
    @Test
    void localGatedTAndSuppliedTextEu() {
        assertThat(new GatedBlocks().localGatedTAndSuppliedText(), equalTo("EU"));
    }

    @OnlyIf({ Flavour.NASA, Flavour.ROSKOSMOS })
    @Test
    void localGatedTAndSuppliedTextNoneEu() {
        assertThat(new GatedBlocks().localGatedTAndSuppliedText(), equalTo("NONE-EU"));
    }

    @OnlyIf(Flavour.ESA)
    @Test
    void gatedPolicyEu() {
        assertThat(new GatedBlocks().gatedPolicy(), instanceOf(GatedBlocks.EsaPolicy.class));
    }

    @OnlyIf({ Flavour.NASA, Flavour.ROSKOSMOS })
    @Test
    void gatedPolicyNoneEu() {
        assertThat(new GatedBlocks().gatedPolicy(), instanceOf(GatedBlocks.OtherPolicy.class));
    }

}
