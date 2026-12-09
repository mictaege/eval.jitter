package com.github.mictaege.eval.jitter;


import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import com.github.mictaege.jitter.api.Gate;
import com.github.mictaege.jitter.api.OnlyIf;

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

    /**
     * Edge case: a gated block that mutates a local needs a holder such as
     * {@link AtomicReference}, because a Java lambda cannot assign to a
     * captured local. For the common case of a gated result value use
     * {@link #localGatedTAndSuppliedText()} instead.
     */
    public String atomicLocalGatedText() {
        final AtomicReference<String> localTxt = new AtomicReference<>("plain");
        Gate.onlyIf(List.of(Flavour.ESA), () -> localTxt.set("EU"));
        Gate.onlyIf(List.of(Flavour.NASA, Flavour.ROSKOSMOS), () -> localTxt.set("NONE-EU"));
        return localTxt.get();
    }

    /**
     * Common case: the gated block supplies the value of a local via a plain
     * assignment; the orElse branch covers every non-listed flavour.
     */
    public String localGatedTAndSuppliedText() {
        var localTxt = Gate.getOnlyIf(List.of(Flavour.ESA), () -> "EU", () -> "NONE-EU");
        return localTxt;
    }

    public Policy gatedPolicy() {
        var policy = Gate.getOnlyIf(List.of(Flavour.ESA), EsaPolicy::new, OtherPolicy::new);
        return policy;
    }


    interface Policy {

    }

    @OnlyIf(Flavour.ESA)
    class EsaPolicy implements Policy {

    }

    @OnlyIf({Flavour.NASA, Flavour.ROSKOSMOS})
    class OtherPolicy implements Policy {

    }

    public static String GATED_STRING = Gate.getOnlyIf(List.of(Flavour.ESA), () -> "EU", () -> "NONE-EU");

    public enum GatedEnum {
        REGION(Gate.getOnlyIf(List.of(Flavour.ESA), () -> "EU", () -> "NONE-EU"));

        private final String region;

        private GatedEnum(final String region) {
            this.region = region;
        }

        public String region() {
            return region;
        }
    }

    public String gatedInSwitch(final int code) {
        return switch (code) {
            case 1 -> Gate.getOnlyIf(List.of(Flavour.ESA), () -> "EU", () -> "NONE-EU");
            default -> "OTHER";
        };
    }

    public String gatedInTryCatch() {
        try {
            return Gate.getOnlyIf(List.of(Flavour.ESA), () -> "EU", () -> "NONE-EU");
        } catch (final RuntimeException e) {
            return "ERR";
        }
    }

    public String gatedInTernary(final boolean flag) {
        return flag
                ? Gate.getOnlyIf(List.of(Flavour.ESA), () -> "EU", () -> "NONE-EU")
                : "NO";
    }

    public String gatedBlockInLoop() {
        final StringBuilder sb = new StringBuilder("plain");
        for (int i = 0; i < 2; i++) {
            final int j = i;
            Gate.onlyIf(List.of(Flavour.ESA), () -> sb.append("EU").append(j));
            Gate.onlyIf(List.of(Flavour.NASA, Flavour.ROSKOSMOS), () -> sb.append("NONE-EU").append(j));
        }
        return sb.toString();
    }

}
