package com.github.mictaege.eval.jitter

import com.github.mictaege.jitter.api.Gate
import com.github.mictaege.jitter.api.OnlyIf
import java.util.function.Supplier

/**
 * The Kotlin flavour of the model sources: like the Java sources, the Kotlin
 * sources carry the flavour specific code of every flavour, and the
 * dejittering surgery creates the source delivery of the active flavour -
 * the flavour gated members of the inactive flavours leave the variant, the
 * jitter annotations are cleaned.
 */
class KotlinGadgets {

    fun plain(): String = "plain"

    @OnlyIf(Flavour.ESA)
    fun esaOnly(): String = "esa"

    @OnlyIf(Flavour.NASA, Flavour.ROSKOSMOS)
    fun nasaRoskosmosOnly(): String = "nasa/roskosmos"

    @OnlyIf(Flavour.ESA)
    class EsaGadget

    @OnlyIf(Flavour.NASA, Flavour.ROSKOSMOS)
    class NasaRoskosmosGadget

    /**
     * Block-level flavour gate: the block runs only in the listed flavours;
     * in every other flavour the stripping removes the whole call.
     */
    fun gatedText(): String {
        var text = "plain"
        Gate.onlyIf(listOf(Flavour.ESA)) { text = "EU" }
        Gate.onlyIf(listOf(Flavour.NASA, Flavour.ROSKOSMOS)) { text = "NONE-EU" }
        return text
    }

    /**
     * Value-returning gate: the block branch supplies the value in the listed
     * flavours, the orElse branch in every other flavour. The block argument
     * is not the last parameter, so it needs an explicit `Supplier` SAM
     * constructor; the orElse can be the trailing lambda.
     */
    fun gatedValueText(): String {
        return Gate.getOnlyIf(listOf(Flavour.ESA), { "EU" }) { "NONE-EU" }
    }

    /**
     * Same gates as [gatedText] / [gatedValueText], written with named parameters
     * for readability — compiles to the identical call sites.
     */
    fun gatedTextNamed(): String {
        var text = "plain"
        Gate.onlyIf(flavours = listOf(Flavour.ESA)) { text = "EU" }
        Gate.onlyIf(flavours = listOf(Flavour.NASA, Flavour.ROSKOSMOS)) { text = "NONE-EU" }
        return text
    }

    fun gatedValueTextNamed(): String {
        return Gate.getOnlyIf(
            flavours = listOf(Flavour.ESA),
            then = { "EU" },
            orElse = { "NONE-EU" })
    }

    /** Value gate as a `when` branch — same as a Java switch expression. */
    fun gatedInWhen(code: Int): String = when (code) {
        1 -> Gate.getOnlyIf(listOf(Flavour.ESA), then = { "EU" }, orElse = { "NONE-EU" })
        else -> "OTHER"
    }

    /** Value gate inside a try expression. */
    fun gatedInTry(): String = try {
        Gate.getOnlyIf(listOf(Flavour.ESA), then = { "EU" }, orElse = { "NONE-EU" })
    } catch (e: RuntimeException) {
        "ERR"
    }

    /** Block gate inside a loop, mutating a captured builder. */
    fun gatedBlockInLoop(): String {
        val sb = StringBuilder("plain")
        for (i in 0..1) {
            Gate.onlyIf(flavours = listOf(Flavour.ESA)) { sb.append("EU").append(i) }
            Gate.onlyIf(flavours = listOf(Flavour.NASA, Flavour.ROSKOSMOS)) { sb.append("NONE-EU").append(i) }
        }
        return sb.toString()
    }
}
