package com.draconicarcher.bangles.datagen;

import com.draconicarcher.bangles.Bangles;
import com.draconicarcher.bangles.registry.BangJewelryTypeRegistry;
import io.redspace.ironsjewelry.core.actions.ApplyDamageAction;
import io.redspace.ironsjewelry.core.data.Bonus;
import io.redspace.ironsjewelry.core.data.MaterialDefinition;
import io.redspace.ironsjewelry.core.data.PartDefinition;
import io.redspace.ironsjewelry.core.data.PartIngredient;
import io.redspace.ironsjewelry.core.data.PatternDefinition;
import io.redspace.ironsjewelry.core.data.QualityScalar;
import io.redspace.ironsjewelry.core.parameters.ActionParameter;
import io.redspace.ironsjewelry.registry.BonusTypeRegistry;
import io.redspace.ironsjewelry.registry.IronsJewelryRegistries;
import io.redspace.ironsjewelry.registry.ParameterTypeRegistry;
import io.redspace.ironsjewelry.utils.JewelryModTags;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class BangJewelryDataRegistryGenerator {

    public static Holder<PartDefinition> PLAIN_BANGLE;
    public static Holder<PartDefinition> BEADED_BRACELET;
    public static Holder<PartDefinition> GAUDY_BRACELET;
    public static Holder<PartDefinition> JEWELED_BANGLE;
    public static Holder<PartDefinition> JEWELED_BRACER;
    public static Holder<PartDefinition> PLAIN_BRACER;
    public static Holder<PartDefinition> PLAIN_ANKLET;
    public static Holder<PartDefinition> JEWELED_ANKLET;
    public static Holder<PartDefinition> GEM_ANKLET;
    public static Holder<PartDefinition> GEM_BANGLE;
    public static Holder<PartDefinition> GEM_BEAD_A;
    public static Holder<PartDefinition> GEM_BEAD_B;
    public static Holder<PartDefinition> GEM_BRACER;
    public static Holder<PartDefinition> GEM_GAUDY_A;
    public static Holder<PartDefinition> GEM_GAUDY_B;
    public static Holder<PartDefinition> GEM_GAUDY_C;


    public static Holder<PatternDefinition> PLAIN_BANGLES;
    public static Holder<PatternDefinition> PLAIN_BRACERS;
    public static Holder<PatternDefinition> PLAIN_ANKLETS;
    public static Holder<PatternDefinition> JEWELED_BRACERS;
    public static Holder<PatternDefinition> JEWELED_BANGLES;
    public static Holder<PatternDefinition> JEWELED_ANKLETS;
    public static Holder<PatternDefinition> GAUDY_BRACELETS;
    public static Holder<PatternDefinition> BEADED_BRACELETS;


    public static final RegistrySetBuilder builder = new RegistrySetBuilder()
            .add(IronsJewelryRegistries.Keys.MATERIAL_REGISTRY_KEY, ctx -> {})   // empty, only so the lookup/ops know it
            .add(IronsJewelryRegistries.Keys.PART_REGISTRY_KEY, BangJewelryDataRegistryGenerator::bootstrapParts)
            .add(IronsJewelryRegistries.Keys.PATTERN_REGISTRY_KEY, BangJewelryDataRegistryGenerator::bootstrapPatterns);


    private static void bootstrapParts(BootstrapContext<PartDefinition> bootstrap) {
        HolderGetter<MaterialDefinition> materialGetter = bootstrap.lookup(IronsJewelryRegistries.Keys.MATERIAL_REGISTRY_KEY);
        HolderSet.Named<MaterialDefinition> metals = materialGetter.getOrThrow(JewelryModTags.METAL);
        HolderSet.Named<MaterialDefinition> gems = materialGetter.getOrThrow(JewelryModTags.GEM);
        HolderSet.Named<MaterialDefinition> metalsOrGems = materialGetter.getOrThrow(JewelryModTags.METAL_OR_GEM);

        PLAIN_BANGLE = bootstrap.register(partKey(Bangles.id("plain_bangle")), PartDefinition.simpleMetalPart(Bangles.MODID, "plain_bangle", metals));
        PLAIN_ANKLET = bootstrap.register(partKey(Bangles.id("plain_anklet")), PartDefinition.simpleMetalPart(Bangles.MODID, "plain_anklet", metals));
        PLAIN_BRACER = bootstrap.register(partKey(Bangles.id("plain_bracer")), PartDefinition.simpleMetalPart(Bangles.MODID, "plain_bracer", metals));
        BEADED_BRACELET = bootstrap.register(partKey(Bangles.id("beaded_bracelet")), PartDefinition.simpleMetalPart(Bangles.MODID, "beaded_bracelet", metals));
        GAUDY_BRACELET = bootstrap.register(partKey(Bangles.id("gaudy_bracelet")), PartDefinition.simpleMetalPart(Bangles.MODID, "gaudy_bracelet", metals));
        JEWELED_BANGLE = bootstrap.register(partKey(Bangles.id("jeweled_bangle")), PartDefinition.simpleMetalPart(Bangles.MODID, "jeweled_bangle", metals));
        JEWELED_BRACER = bootstrap.register(partKey(Bangles.id("jeweled_bracer")), PartDefinition.simpleMetalPart(Bangles.MODID, "jeweled_bracer", metals));
        JEWELED_ANKLET = bootstrap.register(partKey(Bangles.id("jeweled_anklet")), PartDefinition.simpleMetalPart(Bangles.MODID, "jeweled_anklet", metals));
        GEM_BANGLE = bootstrap.register(partKey(Bangles.id("gem_bangle")), PartDefinition.simpleGemPart(Bangles.MODID, "gem_bangle", gems));
        GEM_BEAD_A = bootstrap.register(partKey(Bangles.id("gem_bead_a")), PartDefinition.simpleGemPart(Bangles.MODID, "gem_bead_a", gems));
        GEM_BEAD_B = bootstrap.register(partKey(Bangles.id("gem_bead_b")), PartDefinition.simpleGemPart(Bangles.MODID, "gem_bead_b", gems));
        GEM_BRACER = bootstrap.register(partKey(Bangles.id("gem_bracer")), PartDefinition.simpleGemPart(Bangles.MODID, "gem_bracer", gems));
        GEM_GAUDY_A = bootstrap.register(partKey(Bangles.id("gem_gaudy_a")), PartDefinition.simpleGemPart(Bangles.MODID, "gem_gaudy_a", gems));
        GEM_GAUDY_B = bootstrap.register(partKey(Bangles.id("gem_gaudy_b")), PartDefinition.simpleGemPart(Bangles.MODID, "gem_gaudy_b", gems));
        GEM_GAUDY_C = bootstrap.register(partKey(Bangles.id("gem_gaudy_c")), PartDefinition.simpleGemPart(Bangles.MODID, "gem_gaudy_c", gems));




        GEM_ANKLET = bootstrap.register(partKey(Bangles.id("gem_anklet")),  PartDefinition.simpleGemPart(Bangles.MODID,"gem_anklet", gems));

    }

    private static void bootstrapPatterns(BootstrapContext<PatternDefinition> bootstrap) {
        HolderGetter<DamageType> damageGetter = bootstrap.lookup(Registries.DAMAGE_TYPE);
        PLAIN_BANGLES = bootstrap.register(patternKey(Bangles.id("plain_bangles")), new PatternDefinition(
                "pattern.bangles.plain_bangles",
                BangJewelryTypeRegistry.BRACELET.get(),
                List.of(
                        new PartIngredient(PLAIN_BANGLE, 5, 0, List.of(new Bonus(BonusTypeRegistry.ON_TAKE_DAMAGE_BONUS.get(), 1)))
                ),
                Optional.of(PLAIN_BANGLE),
                true, 0.75
        ));
        JEWELED_ANKLETS = bootstrap.register(patternKey(Bangles.id("jeweled_anklets")), new PatternDefinition(
                "pattern.bangles.jeweled_anklets",
                BangJewelryTypeRegistry.ANKLET.get(),
                List.of(
                        new PartIngredient(JEWELED_ANKLET, 5, 0, List.of(new Bonus(BonusTypeRegistry.ATTRIBUTE_BONUS.get(), 1))),
                        new PartIngredient(GEM_ANKLET, 2, 1, List.of(new Bonus(BonusTypeRegistry.ATTRIBUTE_BONUS.get(), 0.75)))
                ),
                Optional.of(JEWELED_ANKLET),
                false, 1
        ));
        JEWELED_BANGLES = bootstrap.register(patternKey(Bangles.id("jeweled_bangles")), new PatternDefinition(
                "pattern.bangles.jeweled_bangles",
                BangJewelryTypeRegistry.BRACELET.get(),
                List.of(
                        new PartIngredient(JEWELED_BANGLE, 6, 0, List.of(new Bonus(BonusTypeRegistry.EFFECT_IMMUNITY_BONUS.get(), 1))),
                        new PartIngredient(GEM_BANGLE, 2, 1, List.of(
                                new Bonus(BonusTypeRegistry.EFFECT_ON_HIT_BONUS.get(), 1, Optional.of(new QualityScalar(200, 1)), Map.of())
                        ))
                ),
                Optional.of(JEWELED_BANGLE),
                false,
                1.5
        ));
        JEWELED_BRACERS = bootstrap.register(patternKey(Bangles.id("jeweled_bracers")), new PatternDefinition(
                "pattern.bangles.jeweled_bracers",
                BangJewelryTypeRegistry.BRACELET.get(),
                List.of(
                        new PartIngredient(JEWELED_BRACER, 8, 0, List.of(
                                new Bonus(BonusTypeRegistry.EFFECT_IMMUNITY_BONUS.get(), 1)


                        )),
                        new PartIngredient(GEM_BRACER, 3, 1, List.of(
                                new Bonus(BonusTypeRegistry.ON_ATTACK_BONUS.get(), 1, Optional.of(new QualityScalar(20)),
                                Map.of(ParameterTypeRegistry.ACTION_PARAMETER.get(), new ActionParameter.ActionRunnable(
                                        new ApplyDamageAction(
                                                damageGetter.getOrThrow(DamageTypes.MAGIC),
                                                new QualityScalar(1, 0.5),
                                                Optional.empty(),
                                                Optional.empty()
                                        ), false)))
                        ))),
                Optional.of(JEWELED_BRACER), false, 0.75
        ));

        BEADED_BRACELETS = bootstrap.register(patternKey(Bangles.id("beaded_bracelets")), new PatternDefinition(
                "pattern.bangles.beaded_bracelets",
                BangJewelryTypeRegistry.BRACELET.get(),
                List.of(
                        new PartIngredient(BEADED_BRACELET, 6, 0, List.of()),
                        new PartIngredient(GEM_BEAD_A, 3, 1, List.of(
                                new Bonus(BonusTypeRegistry.ATTRIBUTE_BONUS.get(), 0.5)
                        )),
                        new PartIngredient(GEM_BEAD_B, 3, 2, List.of(
                                new Bonus(BonusTypeRegistry.ATTRIBUTE_BONUS.get(), 0.5)
                        ))
                ),
                Optional.of(BEADED_BRACELET),
                false, 1
        ));



        PLAIN_BRACERS = bootstrap.register(patternKey(Bangles.id("plain_bracer")), new PatternDefinition(
                "pattern.bangles.plain_bracers",
                BangJewelryTypeRegistry.BRACELET.get(),
                List.of(
                        new PartIngredient(PLAIN_BRACER, 8, 0, List.of(
                                new Bonus(BonusTypeRegistry.ON_ATTACK_BONUS.get(), 1)
                        ))
                ),
                Optional.of(PLAIN_BRACER),
                true,
                1
        ));
        PLAIN_ANKLETS = bootstrap.register(patternKey(Bangles.id("plain_anklets")), new PatternDefinition(
                "pattern.bangles.plain_anklets",
                BangJewelryTypeRegistry.ANKLET.get(),
                List.of(
                        new PartIngredient(PLAIN_ANKLET, 4, 0, List.of(
                                new Bonus(BonusTypeRegistry.ON_PROJECTILE_HIT_BONUS.get(), 1)
                        ))
                ),
                Optional.of(PLAIN_ANKLET),
                true,
                1
        ));


        GAUDY_BRACELETS = bootstrap.register(patternKey(Bangles.id("gaudy_bracelets")), new PatternDefinition(
                "pattern.bangles.gaudy_bracelets",
                BangJewelryTypeRegistry.BRACELET.get(),
                List.of(
                        new PartIngredient(GAUDY_BRACELET, 6, 0, List.of()),
                        new PartIngredient(GEM_GAUDY_A, 1, 1, List.of(
                                new Bonus(BonusTypeRegistry.ON_ATTACK_BONUS.get(), 0.5)
                        )),
                        new PartIngredient(GEM_GAUDY_B, 1, 2, List.of(
                                new Bonus(BonusTypeRegistry.ON_PROJECTILE_HIT_BONUS.get(), 0.5)
                        )),

                        new PartIngredient(GEM_GAUDY_C, 1, 3, List.of(
                                new Bonus(BonusTypeRegistry.ON_TAKE_DAMAGE_BONUS.get(), 0.5)
                        ))
                ),
                Optional.of(GAUDY_BRACELET),
                false, 1.25
        ));
    }





    private static ResourceKey<PatternDefinition> patternKey(ResourceLocation location) {
        return ResourceKey.create(IronsJewelryRegistries.Keys.PATTERN_REGISTRY_KEY, location);
    }

    private static ResourceKey<PartDefinition> partKey(ResourceLocation location) {
        return ResourceKey.create(IronsJewelryRegistries.Keys.PART_REGISTRY_KEY, location);
    }

    
}