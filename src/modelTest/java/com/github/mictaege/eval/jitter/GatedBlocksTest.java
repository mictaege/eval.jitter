package com.github.mictaege.eval.jitter;

import static org.hamcrest.CoreMatchers.equalTo;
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

}