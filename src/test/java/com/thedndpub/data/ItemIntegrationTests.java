package com.thedndpub.data;

import com.thedndpub.data.dto.item.ItemCategory;
import com.thedndpub.data.dto.item.AfterItemUseCondition;
import com.thedndpub.data.dto.item.ItemUseConsumption;
import com.thedndpub.data.dto.item.ItemExternalAttachmentCapacity;
import com.thedndpub.data.dto.item.ItemArmorCategory;
import com.thedndpub.data.dto.item.ItemArmorDexterityContribution;
import com.thedndpub.data.dto.item.AfterItemActivityCondition;
import com.thedndpub.data.dto.item.AllOfConditions;
import com.thedndpub.data.dto.item.AlternativeOnHitSave;
import com.thedndpub.data.dto.item.ItemBindingAbilityCheck;
import com.thedndpub.data.dto.item.ItemBindingAttackRoll;
import com.thedndpub.data.dto.item.ItemBindingResolution;
import com.thedndpub.data.dto.item.ItemBindingSavingThrow;
import com.thedndpub.data.dto.item.ItemConditionalModifier;
import com.thedndpub.data.dto.item.ItemD20RollModifierValue;
import com.thedndpub.data.dto.item.AlternateRangedMode;
import com.thedndpub.data.dto.item.BonusActionFollowUp;
import com.thedndpub.data.dto.item.MeleeModeException;
import com.thedndpub.data.dto.item.ItemToolMechanics;
import com.thedndpub.data.dto.item.LanceRestrictions;
import com.thedndpub.data.dto.item.LanceCloseTargetPenalty;
import com.thedndpub.data.dto.item.NetRestraint;
import com.thedndpub.data.dto.item.ItemMovementScope;
import com.thedndpub.data.dto.item.ItemMovementSpeedModifier;
import com.thedndpub.data.dto.item.ItemConditionalModifierTopic;
import com.thedndpub.data.dto.item.UserUsingItemCondition;
import com.thedndpub.data.dto.item.WearerStrengthBelowArmorRequirementCondition;
import com.thedndpub.data.dto.item.TopicMatchesItemCondition;
import com.thedndpub.data.dto.item.EnergyCellDepletion;
import com.thedndpub.data.dto.item.ItemAmmunitionUse;
import com.thedndpub.data.dto.item.ItemCheckModifier;
import com.thedndpub.data.dto.item.ItemLightSource;
import com.thedndpub.data.dto.item.ItemMasteryReference;
import com.thedndpub.data.dto.item.ItemMasteryMechanic;
import com.thedndpub.data.dto.item.ItemMasteryRecord;
import com.thedndpub.data.dto.item.ItemPropertyMechanic;
import com.thedndpub.data.dto.item.ItemPropertyReference;
import com.thedndpub.data.dto.item.ItemSignal;
import com.thedndpub.data.dto.item.ItemSingleDistanceRange;
import com.thedndpub.data.dto.item.ItemWeaponRange;
import com.thedndpub.data.dto.item.ItemPropertyRecord;
import com.thedndpub.data.dto.item.ItemRecord;
import com.thedndpub.data.dto.item.ReferencedItemContent;
import com.thedndpub.data.dto.item.ItemBindingProcedure;
import com.thedndpub.data.dto.item.use.ItemUseMechanic;
import com.thedndpub.data.dto.item.use.ItemAnchoringProcedure;
import com.thedndpub.data.dto.item.use.ConsumableAttack;
import com.thedndpub.data.dto.item.use.ConsumableSavingThrow;
import com.thedndpub.data.dto.item.use.AttackResolution;
import com.thedndpub.data.dto.item.use.SaveResolution;
import com.thedndpub.data.dto.item.use.CoatingOutcome;
import com.thedndpub.data.dto.item.use.AreaHazard;
import com.thedndpub.data.dto.item.use.AreaDamageOutcome;
import com.thedndpub.data.dto.item.use.SquareArea;
import com.thedndpub.data.dto.item.use.AreaConditionOutcome;
import com.thedndpub.data.dto.item.use.AreaSpeedChangeOutcome;
import com.thedndpub.data.dto.item.use.StopMovementOutcome;
import com.thedndpub.data.dto.action.enums.ActionRollType;
import com.thedndpub.data.dto.action.enums.ActionRollDirection;
import com.thedndpub.data.dto.action.ActionStructuredDc;
import com.thedndpub.data.dto.action.enums.ActionAbility;
import com.thedndpub.data.dto.rule.mechanics.enums.RuleDamageType;
import com.thedndpub.data.dto.item.use.PoisonApplication;
import com.thedndpub.data.dto.item.use.PoisonApplicationSave;
import com.thedndpub.data.dto.item.use.OngoingDamage;
import com.thedndpub.data.dto.item.use.ActionWithConditionTermination;
import com.thedndpub.data.dto.item.use.EnvironmentalTermination;
import com.thedndpub.data.repositories.item.ItemMasteryRepository;
import com.thedndpub.data.repositories.item.ItemPropertyRepository;
import com.thedndpub.data.repositories.item.ItemRepository;
import com.thedndpub.data.services.item.ItemService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.Resource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import tools.jackson.core.JsonParser;
import tools.jackson.core.JsonToken;
import tools.jackson.core.json.JsonFactory;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Deque;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class ItemIntegrationTests {
    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private ItemPropertyRepository itemPropertyRepository;

    @Autowired
    private ItemMasteryRepository itemMasteryRepository;

    @Autowired
    private ItemService itemService;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Value("classpath:normalized/equipment/items.json")
    private Resource itemsDataset;

    @Value("classpath:normalized/equipment/item-properties.json")
    private Resource propertiesDataset;

    @Value("classpath:normalized/equipment/item-masteries.json")
    private Resource masteriesDataset;

    @Test
    void repositoriesLoadAllEquipmentRecordsWithUniqueIds() {
        assertEquals(636, itemRepository.findAll().size());
        assertEquals(25, itemPropertyRepository.findAll().size());
        assertEquals(8, itemMasteryRepository.findAll().size());
        assertEquals(636, itemRepository.findAll().stream().map(ItemRecord::id).distinct().count());
        assertEquals(25, itemPropertyRepository.findAll().stream().map(ItemPropertyRecord::id).distinct().count());
        assertEquals(8, itemMasteryRepository.findAll().stream().map(ItemMasteryRecord::id).distinct().count());
    }

    @Test
    void deserializesAndSerializesEveryEquipmentRecordWithoutChangingCanonicalJson() throws Exception {
        CoreRulesCanonicalAssertions.assertAllRecordsRoundTrip(objectMapper, itemsDataset, ItemRecord[].class, 636);
        CoreRulesCanonicalAssertions.assertAllRecordsRoundTrip(
                objectMapper, propertiesDataset, ItemPropertyRecord[].class, 25);
        CoreRulesCanonicalAssertions.assertAllRecordsRoundTrip(
                objectMapper, masteriesDataset, ItemMasteryRecord[].class, 8);

        assertInstanceOf(ItemCategory.class, itemRepository.findAll().getFirst().category());
        assertTrue(itemRepository.findAll().stream().anyMatch(item -> item.weapon() != null));
        assertTrue(itemRepository.findAll().stream().anyMatch(item -> item.useMechanics() != null));
    }

    @Test
    void findsItemsByExactIdAndNameAndReturnsNotFoundForUnknownId() throws Exception {
        ItemRecord item = itemService.getById("item:xphb:longsword").orElseThrow();
        assertEquals("Longsword", item.name());
        assertTrue(itemService.getById("item:missing:missing").isEmpty());
        assertTrue(itemService.getByName(item.name()).stream().anyMatch(candidate -> candidate.id().equals(item.id())));
        assertTrue(item.weapon().properties().stream().allMatch(ItemPropertyReference.class::isInstance));
        assertTrue(item.weapon().masteries().stream().allMatch(ItemMasteryReference.class::isInstance));

        MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        mockMvc.perform(get("/api/items/{id}", item.id()))
                .andExpect(status().isOk());
        mockMvc.perform(get("/api/items/{id}", "item:missing:missing"))
                .andExpect(status().isNotFound());
    }

    @Test
    void deserializesRepresentativePropertyAndMasteryPolymorphicVariants() {
        ItemPropertyMechanic ammunition = itemPropertyRepository.findAll().stream()
                .filter(property -> property.id().equals("item-property:xphb:ammunition"))
                .findFirst().orElseThrow().mechanic();
        ItemPropertyMechanic thrown = itemPropertyRepository.findAll().stream()
                .filter(property -> property.id().equals("item-property:xphb:thrown"))
                .findFirst().orElseThrow().mechanic();
        ItemMasteryMechanic topple = itemMasteryRepository.findAll().stream()
                .filter(mastery -> mastery.id().equals("item-mastery:xphb:topple"))
                .findFirst().orElseThrow().mechanic();

        assertInstanceOf(com.thedndpub.data.dto.item.AmmunitionProperty.class, ammunition);
        assertInstanceOf(com.thedndpub.data.dto.item.ThrownProperty.class, thrown);
        assertInstanceOf(com.thedndpub.data.dto.item.ToppleMastery.class, topple);
    }

    @Test
    void deserializesTypedSupportingMechanicsAndLessCommonVariants() throws Exception {
        ItemRecord lantern = itemService.getById("item:xphb:hooded-lantern").orElseThrow();
        ItemRecord antitoxin = itemService.getById("item:xphb:antitoxin").orElseThrow();
        ItemRecord bell = itemService.getById("item:xphb:bell").orElseThrow();
        ItemRecord firearmBullet = itemService.getById("item:xphb:firearm-bullet").orElseThrow();
        ItemRecord rope = itemService.getById("item:xphb:rope").orElseThrow();

        assertInstanceOf(ItemLightSource.class, lantern.lightSource());
        assertInstanceOf(ItemCheckModifier.class, antitoxin.checkModifiers().getFirst());
        assertInstanceOf(ItemSignal.class, bell.signals().getFirst());
        assertInstanceOf(ItemAmmunitionUse.class, firearmBullet.ammunitionUse());
        assertInstanceOf(EnergyCellDepletion.class, objectMapper.readValue(
                "{\"kind\":\"AMMUNITION_STATE_CHANGE\",\"trigger\":\"ENERGY_CELL_DEPLETED\","
                        + "\"result\":\"DEPLETED\",\"recharge\":{\"availability\":\"POSSIBLE\","
                        + "\"requires\":\"PROPER_EQUIPMENT\",\"atGmDiscretion\":true}}",
                ItemAmmunitionUse.class));
        assertTrue(rope.equipmentActivities().stream().anyMatch(activity -> activity.check() != null));
        assertInstanceOf(ItemWeaponRange.class, itemService.getById("item:dmg:antimatter-rifle")
                .orElseThrow().weapon().range());

        ItemWeaponRange singleDistance = objectMapper.readValue(
                "{\"kind\":\"SINGLE_DISTANCE\",\"distanceFeet\":20}", ItemWeaponRange.class);
        assertInstanceOf(ItemSingleDistanceRange.class, singleDistance);
    }

    @Test
    void auditsReusableSignalsAndSourceDefinedTentCapacities() {
        List<ItemRecord> signalingItems = itemRepository.findAll().stream()
                .filter(item -> item.signals() != null && !item.signals().isEmpty())
                .toList();
        assertEquals(Set.of(
                        "item:xphb:bell",
                        "item:xphb:signal-whistle",
                        "item:toa:arcanaloth-s-music-box",
                        "item:wdmm:orb-of-gonging"),
                signalingItems.stream().map(ItemRecord::id).collect(Collectors.toSet()));
        assertEquals(4, signalingItems.size());
        assertEquals(60, itemService.getById("item:xphb:bell").orElseThrow()
                .signals().getFirst().audibleRangeFeet().intValue());
        assertEquals(600, itemService.getById("item:xphb:signal-whistle").orElseThrow()
                .signals().getFirst().audibleRangeFeet().intValue());
        assertEquals(60, itemService.getById("item:toa:arcanaloth-s-music-box").orElseThrow()
                .signals().getFirst().audibleRangeFeet().intValue());
        assertEquals(600, itemService.getById("item:wdmm:orb-of-gonging").orElseThrow()
                .signals().getFirst().audibleRangeFeet().intValue());
        assertTrue(itemService.getById("item:phb:signal-whistle").orElseThrow().signals().isEmpty());

        ItemRecord phbTent = itemService.getById("item:phb:two-person-tent").orElseThrow();
        ItemRecord xphbTent = itemService.getById("item:xphb:tent").orElseThrow();
        assertEquals("PHB", phbTent.sourceMetadata().source());
        assertEquals("Two-Person Tent", phbTent.name());
        assertEquals(2, phbTent.capacity().creatureCount());
        assertEquals("XPHB", xphbTent.sourceMetadata().source());
        assertEquals("Tent", xphbTent.name());
        assertEquals(2, xphbTent.capacity().creatureCount());
        assertNull(phbTent.contents());
        assertNull(xphbTent.contents());
    }

    @Test
    void preservesOralSoothsaltsAndBothSindaConsumptionMethods() {
        ItemRecord soothsalts = itemService.getById("item:egw:soothsalts").orElseThrow();
        ConsumableSavingThrow perDoseSave = assertInstanceOf(
                ConsumableSavingThrow.class, soothsalts.useMechanics().getFirst());
        assertEquals("ORAL", perDoseSave.method());
        assertEquals("EACH_DOSE_CONSUMED", perDoseSave.trigger());
        AfterItemUseCondition soothsaltsUse = assertInstanceOf(
                AfterItemUseCondition.class, soothsalts.conditionalModifiers().getFirst().when());
        assertEquals(ItemUseConsumption.USE, soothsaltsUse.consumption());

        ItemRecord sindaBerries = itemService.getById("item:toa:sinda-berries-10").orElseThrow();
        AfterItemUseCondition berryConsumption = assertInstanceOf(
                AfterItemUseCondition.class, sindaBerries.conditionalModifiers().getFirst().when());
        assertEquals(ItemUseConsumption.USE, berryConsumption.consumption());
        assertEquals("DISEASE_OR_POISON",
                sindaBerries.conditionalModifiers().getFirst().appliesTo().context().name());
        assertEquals(24.0d, sindaBerries.conditionalModifiers().getFirst().duration().amount());
    }

    @Test
    void deserializesGroupTwoBindingToolConditionalAndWeaponMechanics() throws Exception {
        ItemRecord manacles = itemService.getById("item:xphb:manacles").orElseThrow();
        ItemRecord net = itemService.getById("item:xphb:net").orElseThrow();
        ItemRecord tools = itemService.getById("item:phb:alchemist-s-supplies").orElseThrow();
        ItemRecord calligrapherTools = itemService.getById("item:phb:calligrapher-s-supplies").orElseThrow();
        ItemRecord book = itemService.getById("item:xphb:book").orElseThrow();
        ItemRecord fungalClothing = itemService.getById("item:frhof:warm-fungal-clothing").orElseThrow();
        ItemRecord hookedShortspear = itemService.getById("item:oota:hooked-shortspear").orElseThrow();
        ItemRecord phbNet = itemService.getById("item:phb:net").orElseThrow();
        ItemRecord lance = itemService.getById("item:phb:lance").orElseThrow();
        ItemRecord hoopak = itemService.getById("item:dsotdq:hoopak").orElseThrow();
        ItemRecord doubleBladedScimitar = itemService.getById("item:erlw:double-bladed-scimitar").orElseThrow();

        assertInstanceOf(ItemBindingAbilityCheck.class, manacles.bindingProcedure().resolution());
        assertInstanceOf(ItemBindingSavingThrow.class, net.bindingProcedure().resolution());
        assertInstanceOf(ItemToolMechanics.class, tools.toolMechanics());
        assertTrue(tools.toolMechanics().proficiencyBenefits().stream()
                .anyMatch(benefit -> benefit.kind().name().equals("ADDITIONAL_INSIGHT")));
        assertTrue(calligrapherTools.toolMechanics().proficiencyBenefits().stream()
                .anyMatch(benefit -> benefit.kind().name().equals("EXPERTISE")));
        assertInstanceOf(TopicMatchesItemCondition.class, book.conditionalModifiers().getFirst().when());
        assertInstanceOf(com.thedndpub.data.dto.item.ItemAutomaticSavingThrowSuccess.class,
                fungalClothing.conditionalModifiers().getFirst().modifier());
        assertInstanceOf(ItemD20RollModifierValue.class,
                itemService.getById("item:egw:soothsalts").orElseThrow()
                        .conditionalModifiers().getFirst().modifier());
        assertInstanceOf(AlternativeOnHitSave.class, hookedShortspear.weapon().specialMechanics().getFirst());
        assertInstanceOf(NetRestraint.class, phbNet.weapon().specialMechanics().getFirst());
        assertInstanceOf(LanceRestrictions.class, lance.weapon().specialMechanics().getFirst());
        assertTrue(hoopak.weapon().specialMechanics().size() == 2);
        assertInstanceOf(AlternateRangedMode.class, hoopak.weapon().specialMechanics().getFirst());
        assertInstanceOf(MeleeModeException.class, hoopak.weapon().specialMechanics().get(1));
        assertInstanceOf(BonusActionFollowUp.class,
                doubleBladedScimitar.weapon().specialMechanics().getFirst());

        ItemConditionalModifier combinedCondition = itemService.getById("item:idrotf:clothing-cold-weather")
                .orElseThrow().conditionalModifiers().getFirst();
        assertInstanceOf(AllOfConditions.class, combinedCondition.when());
        ItemConditionalModifier activityCondition = objectMapper.readValue(
                "{\"kind\":\"CONDITIONAL_D20_MODIFIER\",\"modifier\":{\"kind\":\"D20_ROLL_MODIFIER\","
                        + "\"roll\":\"ability-check\",\"direction\":\"advantage\",\"diceCount\":2,"
                        + "\"select\":\"higher\"},\"appliesTo\":{\"roll\":\"ability-check\"},"
                        + "\"when\":{\"kind\":\"AFTER_ITEM_ACTIVITY\",\"activity\":\"test\"}}",
                ItemConditionalModifier.class);
        assertInstanceOf(AfterItemActivityCondition.class, activityCondition.when());

        ItemBindingResolution uncommonResolution = objectMapper.readValue(
                "{\"kind\":\"ATTACK_ROLL\",\"forms\":[\"melee\"],\"target\":\"creature\","
                        + "\"bonus\":{\"ability\":\"strength\"}}",
                ItemBindingResolution.class);
        assertInstanceOf(ItemBindingAttackRoll.class, uncommonResolution);
    }

    @Test
    void mapsAllApprovedUseMechanicVariantsAndSchemaOnlyBranches() throws Exception {
        Set<String> kinds = itemRepository.findAll().stream()
                .flatMap(item -> item.useMechanics().stream())
                .map(ItemUseMechanic::kind)
                .collect(Collectors.toSet());
        assertEquals(Set.of(
                "POISON_APPLICATION", "CONSUMABLE_ATTACK", "AREA_HAZARD", "TRAP_PROCEDURE", "IGNITION",
                "ITEM_ATTACK_DAMAGE", "STABILIZE_USE", "ONGOING_DAMAGE", "POISON_EXPOSURE", "ITEM_APPLICATION",
                "FOLLOWING_MOVEMENT", "DEPLOYMENT_PROCEDURE", "AREA_EVENT", "CONDITION_OR_EFFECT_REMOVAL",
                "CONSUMABLE_SAVING_THROW", "ANCHORING_PROCEDURE"), kinds);

        ItemBindingProcedure bindingProcedure = itemService.getById("item:xphb:manacles")
                .orElseThrow().bindingProcedure();
        String bindingJson = objectMapper.writeValueAsString(bindingProcedure);
        ItemUseMechanic bindingVariant = objectMapper.readValue(bindingJson, ItemUseMechanic.class);
        assertInstanceOf(ItemBindingProcedure.class, bindingVariant);
        assertEquals(objectMapper.readTree(bindingJson),
                objectMapper.readTree(objectMapper.writeValueAsString(bindingVariant)));

        String poisonApplicationJson = "{\"kind\":\"POISON_APPLICATION\",\"activation\":{"
                + "\"timing\":{\"kind\":\"action\"}},\"application\":{\"weaponCount\":1,"
                + "\"ammunitionCount\":3},\"eligibleDamageTypes\":[\"PIERCING\",\"SLASHING\"],"
                + "\"resolution\":{\"kind\":\"SAVING_THROW\",\"savingThrow\":{"
                + "\"kind\":\"SAVING_THROW\",\"abilities\":[\"constitution\"],\"dc\":15}},"
                + "\"outcomes\":[{\"kind\":\"DAMAGE\",\"when\":\"ON_HIT\",\"damage\":{"
                + "\"kind\":\"DAMAGE_ROLL\",\"damageTypes\":[\"poison\"],\"base\":{"
                + "\"kind\":\"DICE\",\"count\":1,\"die\":\"d4\"}}}],\"duration\":{\"minutes\":1}}";
        ItemUseMechanic poisonApplication = objectMapper.readValue(poisonApplicationJson, ItemUseMechanic.class);
        assertInstanceOf(PoisonApplication.class, poisonApplication);
        assertInstanceOf(PoisonApplicationSave.class, ((PoisonApplication) poisonApplication).resolution());
        assertEquals(objectMapper.readTree(poisonApplicationJson), objectMapper.readTree(
                objectMapper.writeValueAsString(poisonApplication)));

        String terminationJson = "{\"kind\":\"ONGOING_DAMAGE\",\"trigger\":\"ON_APPLICATION\","
                + "\"damage\":{\"kind\":\"DAMAGE_ROLL\",\"damageTypes\":[\"fire\"],\"base\":{"
                + "\"kind\":\"DICE\",\"count\":1,\"die\":\"d4\"}},\"startsAt\":\"IMMEDIATELY\","
                + "\"repeats\":{\"cadence\":\"EACH_TARGET_TURN\",\"resolution\":{\"kind\":\"AUTOMATIC\"}},"
                + "\"endsWhen\":[{\"kind\":\"ACTION_WITH_CONDITION\",\"timing\":{\"kind\":\"action\"},"
                + "\"condition\":{\"targetType\":\"condition\",\"id\":\"condition:phb:prone\"}},{"
                + "\"kind\":\"ENVIRONMENTAL\",\"state\":\"DOUSED\"}]}";
        OngoingDamage ongoingDamage = objectMapper.readValue(terminationJson, OngoingDamage.class);
        assertInstanceOf(ActionWithConditionTermination.class, ongoingDamage.endsWhen().getFirst());
        assertInstanceOf(EnvironmentalTermination.class, ongoingDamage.endsWhen().get(1));
        assertEquals(objectMapper.readTree(terminationJson), objectMapper.readTree(
                objectMapper.writeValueAsString(ongoingDamage)));
    }

    @Test
    void preservesEditionSpecificClimberAnchorAndBackpackCapacitySemantics() {
        ItemAnchoringProcedure phbAnchor = assertInstanceOf(ItemAnchoringProcedure.class,
                itemService.getById("item:phb:climber-s-kit").orElseThrow().useMechanics().getFirst());
        assertEquals("ACTION", phbAnchor.activation().timing().kind().name());
        assertEquals("action:phb:use-an-object", phbAnchor.activation().action().id());
        assertEquals("FIXED_POINT", phbAnchor.anchorPoint());
        assertEquals(25, phbAnchor.restrictions().maximumFallDistanceFeet());
        assertEquals(25, phbAnchor.restrictions().maximumDistanceFromAnchorFeet());
        assertEquals("CLIMBING", phbAnchor.restrictions().distanceRestrictionScope().name());
        assertTrue(phbAnchor.release().requiredToExceedDistance());
        assertNull(phbAnchor.release().timing());

        ItemAnchoringProcedure xphbAnchor = assertInstanceOf(ItemAnchoringProcedure.class,
                itemService.getById("item:xphb:climber-s-kit").orElseThrow().useMechanics().getFirst());
        assertEquals("action:xphb:utilize", xphbAnchor.activation().action().id());
        assertEquals("MOVEMENT", xphbAnchor.restrictions().distanceRestrictionScope().name());
        assertEquals("BONUS_ACTION", xphbAnchor.release().timing().kind().name());

        ItemRecord phbBackpack = itemService.getById("item:phb:backpack").orElseThrow();
        assertEquals(30, phbBackpack.capacity().weightPounds().intValue());
        assertEquals(1, phbBackpack.capacity().volumeCubicFeet().intValue());
        assertNull(phbBackpack.contents());
        ItemExternalAttachmentCapacity external = phbBackpack.externalAttachmentCapacity();
        assertTrue(external.itemsMayBeStrapped());
        assertEquals(Set.of("BEDROLL", "COIL_OF_ROPE"),
                external.examples().stream().map(Enum::name).collect(Collectors.toSet()));

        ItemRecord xphbBackpack = itemService.getById("item:xphb:backpack").orElseThrow();
        assertEquals(30, xphbBackpack.capacity().weightPounds().intValue());
        assertEquals(1, xphbBackpack.capacity().volumeCubicFeet().intValue());
        assertNull(xphbBackpack.contents());
        assertNull(xphbBackpack.externalAttachmentCapacity());

        ReferencedItemContent phbPackBackpack = assertInstanceOf(ReferencedItemContent.class,
                itemService.getById("item:phb:explorer-s-pack").orElseThrow().contents().getFirst());
        assertEquals("item:phb:backpack", phbPackBackpack.item().id());
        ReferencedItemContent xphbPackBackpack = assertInstanceOf(ReferencedItemContent.class,
                itemService.getById("item:xphb:explorer-s-pack").orElseThrow().contents().getFirst());
        assertEquals("item:xphb:backpack", xphbPackBackpack.item().id());
    }

    @Test
    void armorDexterityContributionAndOptionalRarityArePreserved() {
        for (ItemRecord item : itemRepository.findAll()) {
            assertTrue(item.rarity() == null || !Set.of("none", "unknown").contains(item.rarity()),
                    () -> "Absent rarity marker remains on " + item.id());
            if (item.armor() == null) {
                continue;
            }
            ItemArmorDexterityContribution expected = switch (item.armor().category()) {
                case LIGHT -> ItemArmorDexterityContribution.FULL;
                case MEDIUM -> ItemArmorDexterityContribution.CAPPED_AT_TWO;
                case HEAVY -> ItemArmorDexterityContribution.NONE;
                case SHIELD -> null;
            };
            assertEquals(expected, item.armor().dexterityContribution(),
                    () -> "Unexpected Dexterity contribution on " + item.id());
        }
    }

    @Test
    void representsLanceHeavyArmorAndOilMechanicsWithoutEditionConflation() {
        ItemRecord phbLance = itemService.getById("item:phb:lance").orElseThrow();
        assertEquals(2, phbLance.weapon().specialMechanics().size());
        assertInstanceOf(LanceRestrictions.class, phbLance.weapon().specialMechanics().getFirst());
        LanceCloseTargetPenalty closeTargetPenalty = assertInstanceOf(
                LanceCloseTargetPenalty.class, phbLance.weapon().specialMechanics().get(1));
        assertEquals(5, closeTargetPenalty.withinFeet().intValue());
        assertEquals("disadvantage", closeTargetPenalty.modifier().direction().name().toLowerCase());

        ItemRecord xphbLance = itemService.getById("item:xphb:lance").orElseThrow();
        assertTrue(xphbLance.weapon().masteries().stream()
                .anyMatch(mastery -> mastery.id().equals("item-mastery:xphb:topple")));
        assertTrue(itemMasteryRepository.findAll().stream()
                .anyMatch(mastery -> mastery.id().equals("item-mastery:xphb:topple")
                        && mastery.name().equals("Topple")));
        assertEquals(1, xphbLance.weapon().specialMechanics().size());
        assertInstanceOf(LanceRestrictions.class, xphbLance.weapon().specialMechanics().getFirst());

        for (String armorId : List.of(
                "item:phb:chain-mail", "item:xphb:chain-mail",
                "item:phb:splint-armor", "item:xphb:splint-armor",
                "item:phb:plate-armor", "item:xphb:plate-armor")) {
            ItemRecord armor = itemService.getById(armorId).orElseThrow();
            assertEquals(1, armor.conditionalModifiers().size(), armorId);
            ItemConditionalModifier movementPenalty = armor.conditionalModifiers().getFirst();
            assertEquals("CONDITIONAL_MOVEMENT_MODIFIER", movementPenalty.kind().name());
            ItemMovementSpeedModifier speedModifier = assertInstanceOf(
                    ItemMovementSpeedModifier.class, movementPenalty.modifier());
            assertEquals(-10, speedModifier.changeFeet());
            assertEquals(ItemMovementScope.WALKING_SPEED, movementPenalty.appliesTo().movement());
            assertInstanceOf(WearerStrengthBelowArmorRequirementCondition.class, movementPenalty.when());
            assertTrue(armor.armor().minimumStrength() != null, armorId);
        }
        for (String armorId : List.of("item:phb:ring-mail", "item:xphb:ring-mail")) {
            ItemRecord armor = itemService.getById(armorId).orElseThrow();
            assertNull(armor.armor().minimumStrength(), armorId);
            assertTrue(armor.conditionalModifiers().isEmpty(), armorId);
        }
        assertEquals(15, itemService.getById("item:phb:splint-armor").orElseThrow()
                .armor().minimumStrength());
        assertEquals(15, itemService.getById("item:xphb:splint-armor").orElseThrow()
                .armor().minimumStrength());

        ItemRecord phbOil = itemService.getById("item:phb:oil-flask").orElseThrow();
        ConsumableAttack phbOilCoating = (ConsumableAttack) phbOil.useMechanics().stream()
                .filter(ConsumableAttack.class::isInstance).findFirst().orElseThrow();
        assertInstanceOf(AttackResolution.class, phbOilCoating.resolution());
        AttackResolution phbAttack = (AttackResolution) phbOilCoating.resolution();
        assertTrue(phbAttack.attackRoll().forms().stream().map(Enum::name).toList().containsAll(
                List.of("RANGED", "WEAPON")));
        assertEquals(List.of(5.0, 20.0), phbOilCoating.delivery().stream()
                .map(delivery -> delivery.rangeFeet()).toList());
        CoatingOutcome phbCoating = assertInstanceOf(CoatingOutcome.class,
                phbOilCoating.outcomes().getFirst());
        assertEquals("TARGET_TAKES_FIRE_DAMAGE", phbCoating.trigger());
        assertEquals(1.0, phbCoating.durationMinutes());
        assertEquals("ON_HIT", phbCoating.when());
        assertTrue(phbCoating.damage().damageTypes().contains(RuleDamageType.FIRE));
        assertEquals(5.0, objectMapper.valueToTree(phbCoating.damage()).get("base").get("amount").asDouble());
        AreaHazard phbOilArea = phbOil.useMechanics().stream().filter(AreaHazard.class::isInstance)
                .map(AreaHazard.class::cast).findFirst().orElseThrow();
        assertInstanceOf(SquareArea.class, phbOilArea.area());
        assertEquals(2.0, phbOilArea.durationRounds());
        assertTrue(phbOilArea.oncePerTurn());

        ItemRecord xphbOil = itemService.getById("item:xphb:oil").orElseThrow();
        ConsumableAttack xphbOilCoating = (ConsumableAttack) xphbOil.useMechanics().stream()
                .filter(ConsumableAttack.class::isInstance).findFirst().orElseThrow();
        assertTrue(xphbOilCoating.activation().replacesOneAttack());
        assertInstanceOf(SaveResolution.class, xphbOilCoating.resolution());
        SaveResolution xphbSave = (SaveResolution) xphbOilCoating.resolution();
        assertTrue(xphbSave.savingThrow().abilities().contains(ActionAbility.DEXTERITY));
        ActionStructuredDc xphbDc = assertInstanceOf(ActionStructuredDc.class, xphbSave.savingThrow().dc());
        assertEquals(8, xphbDc.value().base());
        assertEquals(ActionAbility.DEXTERITY, xphbDc.value().ability());
        assertTrue(xphbDc.value().proficiencyBonus());
        assertEquals(List.of(20.0), xphbOilCoating.delivery().stream()
                .map(delivery -> delivery.rangeFeet()).toList());
        CoatingOutcome xphbCoating = (CoatingOutcome) xphbOilCoating.outcomes().getFirst();
        assertEquals("TARGET_TAKES_FIRE_DAMAGE", xphbCoating.trigger());
        assertEquals("ON_FAILED_SAVE", xphbCoating.when());
        assertEquals(1.0, xphbCoating.durationMinutes());
        assertTrue(xphbCoating.damage().damageTypes().contains(RuleDamageType.FIRE));
        assertEquals(2, xphbOil.useMechanics().size());
        AreaHazard xphbOilArea = xphbOil.useMechanics().stream().filter(AreaHazard.class::isInstance)
                .map(AreaHazard.class::cast).findFirst().orElseThrow();
        assertEquals(2.0, xphbOilArea.durationRounds());
        assertTrue(xphbOilArea.oncePerTurn());
    }

    @Test
    void preservesSourceSpecificAreaHazardsAntitoxinAndMilitarySaddleBenefits() {
        AreaHazard phbBearings = areaHazard("item:phb:ball-bearings-bag-of-1-000");
        SquareArea phbBearingArea = assertInstanceOf(SquareArea.class, phbBearings.area());
        assertEquals(10.0, phbBearingArea.sideFeet());
        assertNull(phbBearingArea.withinFeet());
        assertEquals("CROSSES_AREA", phbBearings.trigger());
        assertEquals(10, objectMapper.valueToTree(phbBearings.savingThrow().dc()).get("value").asInt());
        assertEquals(List.of(ActionAbility.DEXTERITY), phbBearings.savingThrow().abilities());
        assertTrue(phbBearings.avoidByMovingAtHalfSpeed());
        assertNull(phbBearings.recoveryMinutes());
        assertNull(phbBearings.firstEntryPerTurn());
        assertEquals("condition:phb:prone", ((AreaConditionOutcome) phbBearings.outcomes().getFirst())
                .condition().id());

        AreaHazard xphbBearings = areaHazard("item:xphb:ball-bearings");
        SquareArea xphbBearingArea = assertInstanceOf(SquareArea.class, xphbBearings.area());
        assertEquals(10.0, xphbBearingArea.sideFeet());
        assertEquals(10.0, xphbBearingArea.withinFeet());
        assertEquals(10.0, xphbBearings.recoveryMinutes());
        assertTrue(xphbBearings.firstEntryPerTurn());
        assertNull(xphbBearings.avoidByMovingAtHalfSpeed());
        assertEquals(List.of(ActionAbility.DEXTERITY), xphbBearings.savingThrow().abilities());

        AreaHazard phbCaltrops = areaHazard("item:phb:caltrops-bag-of-20");
        ItemRecord individualCaltrop = itemService.getById("item:phb:caltrop").orElseThrow();
        assertTrue(individualCaltrop.useMechanics().isEmpty());
        assertEquals("PHB", individualCaltrop.sourceMetadata().source());
        assertEquals("ADVENTURING_GEAR", individualCaltrop.category().name());
        assertEquals(0, new java.math.BigDecimal("5").compareTo(individualCaltrop.price().amount()));
        assertEquals(0, new java.math.BigDecimal("0.1").compareTo(individualCaltrop.weight().amount()));
        ItemRecord phbCaltropBag = itemService.getById("item:phb:caltrops-bag-of-20").orElseThrow();
        ReferencedItemContent individualCaltropContent = assertInstanceOf(
                ReferencedItemContent.class, phbCaltropBag.contents().getFirst());
        assertEquals("item:phb:caltrop", individualCaltropContent.item().id());
        assertEquals(20, individualCaltropContent.quantity().intValue());
        SquareArea phbCaltropArea = assertInstanceOf(SquareArea.class, phbCaltrops.area());
        assertEquals(5.0, phbCaltropArea.sideFeet());
        assertNull(phbCaltropArea.withinFeet());
        assertTrue(phbCaltrops.avoidByMovingAtHalfSpeed());
        assertNull(phbCaltrops.recoveryMinutes());
        assertNull(phbCaltrops.firstEntryPerTurn());
        assertTrue(phbCaltrops.outcomes().stream().anyMatch(StopMovementOutcome.class::isInstance));
        assertEquals(15, objectMapper.valueToTree(phbCaltrops.savingThrow().dc()).get("value").asInt());
        assertEquals(List.of(ActionAbility.DEXTERITY), phbCaltrops.savingThrow().abilities());
        assertTrue(phbCaltrops.outcomes().stream().filter(AreaDamageOutcome.class::isInstance)
                .map(AreaDamageOutcome.class::cast)
                .anyMatch(outcome -> outcome.damage().damageTypes().contains(RuleDamageType.PIERCING)
                        && objectMapper.valueToTree(outcome.damage().base()).get("amount").asInt() == 1));
        AreaSpeedChangeOutcome phbCaltropSpeedChange = phbCaltrops.outcomes().stream()
                .filter(AreaSpeedChangeOutcome.class::isInstance).map(AreaSpeedChangeOutcome.class::cast)
                .findFirst().orElseThrow();
        assertEquals("REDUCE_BY", phbCaltropSpeedChange.operation());
        assertEquals(10.0, phbCaltropSpeedChange.feet());
        assertEquals("UNTIL_REGAINS_HIT_POINTS", phbCaltropSpeedChange.duration());
        assertEquals("WALKING_ONLY", phbCaltropSpeedChange.speedScope());

        AreaHazard xphbCaltrops = areaHazard("item:xphb:caltrops");
        SquareArea xphbCaltropArea = assertInstanceOf(SquareArea.class, xphbCaltrops.area());
        assertEquals(5.0, xphbCaltropArea.sideFeet());
        assertEquals(5.0, xphbCaltropArea.withinFeet());
        assertEquals(10.0, xphbCaltrops.recoveryMinutes());
        assertTrue(xphbCaltrops.firstEntryPerTurn());
        assertNull(xphbCaltrops.avoidByMovingAtHalfSpeed());
        assertEquals(15, objectMapper.valueToTree(xphbCaltrops.savingThrow().dc()).get("value").asInt());
        assertEquals(List.of(ActionAbility.DEXTERITY), xphbCaltrops.savingThrow().abilities());
        assertTrue(xphbCaltrops.outcomes().stream().filter(AreaDamageOutcome.class::isInstance)
                .map(AreaDamageOutcome.class::cast)
                .anyMatch(outcome -> outcome.damage().damageTypes().contains(RuleDamageType.PIERCING)
                        && objectMapper.valueToTree(outcome.damage().base()).get("amount").asInt() == 1));
        AreaSpeedChangeOutcome xphbCaltropSpeedChange = xphbCaltrops.outcomes().stream()
                .filter(AreaSpeedChangeOutcome.class::isInstance).map(AreaSpeedChangeOutcome.class::cast)
                .findFirst().orElseThrow();
        assertEquals("SET_TO", xphbCaltropSpeedChange.operation());
        assertEquals(0.0, xphbCaltropSpeedChange.feet());
        assertEquals("UNTIL_START_OF_NEXT_TURN", xphbCaltropSpeedChange.duration());

        ItemCheckModifier phbAntitoxin = itemService.getById("item:phb:antitoxin-vial").orElseThrow()
                .checkModifiers().getFirst();
        assertEquals(ActionRollType.SAVING_THROW, phbAntitoxin.modifier().roll());
        assertEquals(ActionRollDirection.ADVANTAGE, phbAntitoxin.modifier().direction());
        assertEquals("SAVE_AGAINST_POISON", phbAntitoxin.scope().name());
        assertEquals(60, phbAntitoxin.durationMinutes().intValue());
        assertEquals(List.of("undead", "construct"), phbAntitoxin.excludesCreatureTypes());
        assertNull(phbAntitoxin.activation());

        ItemCheckModifier xphbAntitoxin = itemService.getById("item:xphb:antitoxin").orElseThrow()
                .checkModifiers().getFirst();
        assertEquals(ActionRollType.SAVING_THROW, xphbAntitoxin.modifier().roll());
        assertEquals(ActionRollDirection.ADVANTAGE, xphbAntitoxin.modifier().direction());
        assertEquals("SAVE_AGAINST_POISON", xphbAntitoxin.scope().name());
        assertEquals(60, xphbAntitoxin.durationMinutes().intValue());
        assertNull(xphbAntitoxin.condition());
        assertEquals("bonus-action", objectMapper.valueToTree(xphbAntitoxin.activation().timing())
                .get("kind").asString());

        for (String saddleId : List.of("item:phb:military-saddle", "item:xphb:military-saddle")) {
            ItemConditionalModifier benefit = itemService.getById(saddleId).orElseThrow()
                    .conditionalModifiers().getFirst();
            assertEquals(ActionRollType.ABILITY_CHECK, benefit.appliesTo().roll());
            assertEquals(ItemConditionalModifierTopic.REMAIN_MOUNTED, benefit.appliesTo().topic());
            assertEquals(ActionRollType.ABILITY_CHECK, ((ItemD20RollModifierValue) benefit.modifier()).roll());
            ItemD20RollModifierValue modifier = (ItemD20RollModifierValue) benefit.modifier();
            assertEquals(ActionRollDirection.ADVANTAGE, modifier.direction());
            assertEquals(2, modifier.diceCount());
            assertEquals("HIGHER", modifier.select().name());
            assertInstanceOf(UserUsingItemCondition.class, benefit.when());
        }
    }

    private AreaHazard areaHazard(String itemId) {
        return itemService.getById(itemId).orElseThrow().useMechanics().stream()
                .filter(AreaHazard.class::isInstance).map(AreaHazard.class::cast).findFirst().orElseThrow();
    }

    @Test
    void actualApiJsonContainsNoDuplicateObjectProperties() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        for (String path : List.of("/api/items", "/api/item-properties", "/api/item-masteries")) {
            String rawJson = mockMvc.perform(get(path)).andExpect(status().isOk())
                    .andReturn().getResponse().getContentAsString();
            assertNoDuplicateJsonProperties(rawJson, path);
        }
    }

    private void assertNoDuplicateJsonProperties(String rawJson, String responsePath) throws Exception {
        Deque<Set<String>> objectProperties = new ArrayDeque<>();
        try (JsonParser parser = new JsonFactory().createParser(rawJson)) {
            JsonToken token;
            while ((token = parser.nextToken()) != null) {
                if (token == JsonToken.START_OBJECT) {
                    objectProperties.push(new HashSet<>());
                } else if (token == JsonToken.PROPERTY_NAME) {
                    String property = parser.currentName();
                    assertTrue(objectProperties.peek().add(property),
                            () -> "Duplicate JSON property '" + property + "' in " + responsePath);
                } else if (token == JsonToken.END_OBJECT) {
                    objectProperties.pop();
                }
            }
        }
    }

    @Test
    void allReadEndpointsMatchTheCanonicalDatasets() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        CoreRulesCanonicalAssertions.assertAllApiLookupsMatchCanonicalDataset(
                mockMvc, objectMapper, itemsDataset, "/api/items", "/api/items/{id}", "/api/items/name/{name}", 636);
        CoreRulesCanonicalAssertions.assertAllApiLookupsMatchCanonicalDataset(
                mockMvc, objectMapper, propertiesDataset, "/api/item-properties",
                "/api/item-properties/{id}", "/api/item-properties/name/{name}", 25);
        CoreRulesCanonicalAssertions.assertAllApiLookupsMatchCanonicalDataset(
                mockMvc, objectMapper, masteriesDataset, "/api/item-masteries",
                "/api/item-masteries/{id}", "/api/item-masteries/name/{name}", 8);

        JsonNode canonicalItems = readDataset(itemsDataset);
        JsonNode cannonicalItem = canonicalItems.get(0);
        String itemId = cannonicalItem.get("id").asString();
        JsonNode itemResponse = objectMapper.readTree(mockMvc.perform(get("/api/items/{id}", itemId))
                .andExpect(status().isOk()).andReturn().getResponse().getContentAsString());
        assertEquals(null, CoreRulesCanonicalAssertions.firstDifference("$", cannonicalItem, itemResponse));
    }

    private JsonNode readDataset(Resource dataset) throws Exception {
        try (InputStream input = dataset.getInputStream()) {
            return objectMapper.readTree(input);
        }
    }
}
