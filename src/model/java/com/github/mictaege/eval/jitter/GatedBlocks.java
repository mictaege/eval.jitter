package com.github.mictaege.eval.jitter;


import java.util.List;

import com.github.mictaege.jitter.api.Gate;

/**
 * Demo of the block-level flavour gate: the block runs only in the listed
 * flavours; in every other flavour the stripping removes the whole call
 * from the bytecode.
 */
public class GatedBlocks {

    private String text = "plain";

    public String gatedText() {
        Gate.onlyIf(List.of(Flavour.ESA), () -> text = "EU");
        Gate.onlyIf(List.of(Flavour.NASA, Flavour.ROSKOSMOS), () -> text = "NONE-EU");
        return text;
    }

}
