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

    @OnlyIf(Flavour.ESA)
    @Test
    void gatedStringEu() {
        assertThat(GatedBlocks.GATED_STRING, equalTo("EU"));
    }

    @OnlyIf({ Flavour.NASA, Flavour.ROSKOSMOS })
    @Test
    void gatedStringNoneEu() {
        assertThat(GatedBlocks.GATED_STRING, equalTo("NONE-EU"));
    }

    @OnlyIf(Flavour.ESA)
    @Test
    void gatedRegionEu() {
        assertThat(GatedBlocks.GatedEnum.REGION.region(), equalTo("EU"));
    }

    @OnlyIf({ Flavour.NASA, Flavour.ROSKOSMOS })
    @Test
    void gatedRegionNoneEu() {
        assertThat(GatedBlocks.GatedEnum.REGION.region(), equalTo("NONE-EU"));
    }

    @OnlyIf(Flavour.ESA)
    @Test
    void gatedInSwitchEu() {
        assertThat(new GatedBlocks().gatedInSwitch(1), equalTo("EU"));
        assertThat(new GatedBlocks().gatedInSwitch(2), equalTo("OTHER"));
    }

    @OnlyIf({ Flavour.NASA, Flavour.ROSKOSMOS })
    @Test
    void gatedInSwitchNoneEu() {
        assertThat(new GatedBlocks().gatedInSwitch(1), equalTo("NONE-EU"));
    }

    @OnlyIf(Flavour.ESA)
    @Test
    void gatedInTryCatchEu() {
        assertThat(new GatedBlocks().gatedInTryCatch(), equalTo("EU"));
    }

    @OnlyIf({ Flavour.NASA, Flavour.ROSKOSMOS })
    @Test
    void gatedInTryCatchNoneEu() {
        assertThat(new GatedBlocks().gatedInTryCatch(), equalTo("NONE-EU"));
    }

    @OnlyIf(Flavour.ESA)
    @Test
    void gatedInTernaryEu() {
        assertThat(new GatedBlocks().gatedInTernary(true), equalTo("EU"));
        assertThat(new GatedBlocks().gatedInTernary(false), equalTo("NO"));
    }

    @OnlyIf({ Flavour.NASA, Flavour.ROSKOSMOS })
    @Test
    void gatedInTernaryNoneEu() {
        assertThat(new GatedBlocks().gatedInTernary(true), equalTo("NONE-EU"));
    }

    @OnlyIf(Flavour.ESA)
    @Test
    void gatedBlockInLoopEu() {
        assertThat(new GatedBlocks().gatedBlockInLoop(), equalTo("plainEU0EU1"));
    }

    @OnlyIf({ Flavour.NASA, Flavour.ROSKOSMOS })
    @Test
    void gatedBlockInLoopNoneEu() {
        assertThat(new GatedBlocks().gatedBlockInLoop(), equalTo("plainNONE-EU0NONE-EU1"));
    }

}
