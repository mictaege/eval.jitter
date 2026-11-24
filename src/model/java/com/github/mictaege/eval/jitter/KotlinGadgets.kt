package com.github.mictaege.eval.jitter

import com.github.mictaege.jitter.api.Gate
import com.github.mictaege.jitter.api.OnlyIf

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
}
