package dev.mrsterner.besmirchment.common.entity;

import com.google.common.collect.Sets;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;
import dev.mrsterner.besmirchment.common.registry.BSMEntityTypes;
import dev.mrsterner.besmirchment.common.registry.BSMSounds;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import moriyashiine.bewitchment.api.BewitchmentAPI;
import moriyashiine.bewitchment.api.entity.Pledgeable;
import moriyashiine.bewitchment.client.packet.SpawnSmokeParticlesPacket;
import moriyashiine.bewitchment.common.entity.living.util.BWHostileEntity;
import moriyashiine.bewitchment.common.misc.BWUtil;
import moriyashiine.bewitchment.common.packet.TransformationAbilityPacket;
import moriyashiine.bewitchment.common.registry.BWComponents;
import moriyashiine.bewitchment.common.registry.BWMaterials;
import moriyashiine.bewitchment.common.registry.BWObjects;
import moriyashiine.bewitchment.common.registry.BWSoundEvents;
import moriyashiine.bewitchment.common.registry.BWStatusEffects;
import moriyashiine.bewitchment.common.registry.BWTransformations;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.minecraft.class_1259;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1282;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1310;
import net.minecraft.class_1347;
import net.minecraft.class_1361;
import net.minecraft.class_1366;
import net.minecraft.class_1376;
import net.minecraft.class_1394;
import net.minecraft.class_1399;
import net.minecraft.class_1400;
import net.minecraft.class_1588;
import net.minecraft.class_1657;
import net.minecraft.class_1738;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3213;
import net.minecraft.class_3222;
import net.minecraft.class_3414;
import net.minecraft.class_4081;
import net.minecraft.class_5132;
import net.minecraft.class_5134;
import net.minecraft.class_7;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/entity/BeelzebubEntity.class */
public class BeelzebubEntity extends BWHostileEntity implements Pledgeable {
    private static final class_1291[] POSSIBLE_EFFECTS = {class_1294.field_5921, class_1294.field_5921, class_1294.field_5899, class_1294.field_5899, class_1294.field_5909, class_1294.field_5909, BWStatusEffects.CORROSION, class_1294.field_5920, class_1294.field_5911, class_1294.field_5916, BWStatusEffects.MORTAL_COIL};
    private final Set<UUID> pledgedPlayerUUIDS;
    private final class_3213 bossBar;
    private int timeSinceLastAttack;

    public BeelzebubEntity(class_1299<? extends class_1588> entityType, class_1937 world) {
        super(entityType, world);
        this.pledgedPlayerUUIDS = new HashSet();
        this.timeSinceLastAttack = 0;
        this.bossBar = new class_3213(method_5476(), class_1259.class_1260.field_5784, class_1259.class_1261.field_5795);
        method_5941(class_7.field_9, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        method_5941(class_7.field_3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.field_6194 = 69;
    }

    public static class_5132.class_5133 createAttributes() {
        return class_1308.method_26828().method_26868(class_5134.field_23716, 300.0d).method_26868(class_5134.field_23721, 14.0d).method_26868(class_5134.field_23724, 10.0d).method_26868(class_5134.field_23719, 0.3d).method_26868(class_5134.field_23718, 0.8d).method_26868(class_5134.field_23717, 32.0d);
    }

    public void method_5773() {
        super.method_5773();
        if (!method_37908().field_9236) {
            this.bossBar.method_5408(method_6032() / method_6063());
            class_1309 target = method_5968();
            int timer = this.field_6012 + method_5628();
            if (timer % 10 == 0) {
                method_6025(1.0f);
            }
            if (target != null) {
                this.timeSinceLastAttack++;
                if (this.timeSinceLastAttack >= 600) {
                    BWUtil.teleport(this, target.method_23317(), target.method_23318(), target.method_23321(), true);
                    this.timeSinceLastAttack = 0;
                }
                method_5951(target, 360.0f, 360.0f);
                if (timer % 80 == 0 && method_6057(target)) {
                    spitAt(target);
                }
                if (timer % 600 == 0) {
                    summonMinions(this);
                    return;
                }
                return;
            }
            if (method_23318() > -64.0d) {
                method_6025(8.0f);
            }
            this.timeSinceLastAttack = 0;
        }
    }

    private void spitAt(class_1309 target) {
        InfectiousSpitEntity spit = BSMEntityTypes.INFECTIOUS_SPIT.method_5883(method_37908());
        spit.init(this, target, selectPotionEffects());
        if (!method_5701()) {
            method_37908().method_43128((class_1657) null, method_23317(), method_23318(), method_23321(), BSMSounds.ENTITY_GENERIC_SPIT, method_5634(), 1.0f, 1.0f + ((this.field_5974.method_43057() - this.field_5974.method_43057()) * 0.2f));
        }
        method_37908().method_8649(spit);
        this.timeSinceLastAttack = 0;
    }

    public boolean method_5753() {
        return true;
    }

    private Set<class_1293> selectPotionEffects() {
        Map<class_1291, Integer> effects = new HashMap<>();
        int count = 1 + this.field_5974.method_43048(2);
        for (int i4 = 0; i4 < count; i4++) {
            effects.compute(POSSIBLE_EFFECTS[this.field_5974.method_43048(POSSIBLE_EFFECTS.length)], (key, value) -> {
                return Integer.valueOf(value != null ? Integer.valueOf(value.intValue() + 1).intValue() : 1);
            });
        }
        Set<class_1293> statusEffects = new HashSet<>();
        Iterator<class_1291> it = effects.keySet().iterator();
        while (it.hasNext()) {
            class_1291 effect = it.next();
            statusEffects.add(new class_1293(effect, effect == BWStatusEffects.MORTAL_COIL ? 1200 : CommonGatewayClient.CODE_400 / effects.get(effect).intValue(), effects.get(effect).intValue() - 1));
        }
        return statusEffects;
    }

    public String getPledgeID() {
        return BSMEntityTypes.BEELZEBUB_PLEDGE;
    }

    public Collection<UUID> getPledgedPlayerUUIDs() {
        return this.pledgedPlayerUUIDS;
    }

    public class_1299<?> getMinionType() {
        return this.field_5974.method_43056() ? class_1299.field_20346 : class_1299.field_6084;
    }

    public Collection<class_1293> getMinionBuffs() {
        return Sets.newHashSet(new class_1293[]{new class_1293(class_1294.field_5910, Integer.MAX_VALUE, 1), new class_1293(class_1294.field_5907, Integer.MAX_VALUE, 0), new class_1293(BWStatusEffects.HARDENING, Integer.MAX_VALUE, 1)});
    }

    public int getTimeSinceLastAttack() {
        return this.timeSinceLastAttack;
    }

    public void setTimeSinceLastAttack(int timeSinceLastAttack) {
        this.timeSinceLastAttack = timeSinceLastAttack;
    }

    public class_1310 method_6046() {
        return BewitchmentAPI.DEMON;
    }

    @Nullable
    protected class_3414 method_5994() {
        return BSMSounds.BEELZEBUB_AMBIENT;
    }

    protected class_3414 method_6011(class_1282 source) {
        return BSMSounds.BEELZEBUB_HURT;
    }

    protected class_3414 method_6002() {
        return BSMSounds.BEELZEBUB_DEATH;
    }

    protected class_1269 method_5992(class_1657 player, class_1268 hand) {
        if (method_5805() && method_5968() == null && BewitchmentAPI.isWerewolf(player, true)) {
            class_1799 stack = player.method_5998(hand);
            if (stack.method_7909() == BWObjects.GARLIC_BREAD) {
                boolean client = method_37908().field_9236;
                if (!client) {
                    if (!player.method_7337()) {
                        stack.method_7934(1);
                    }
                    PlayerLookup.tracking(player).forEach(foundPlayer -> {
                        SpawnSmokeParticlesPacket.send(foundPlayer, player);
                    });
                    SpawnSmokeParticlesPacket.send(player, player);
                    method_37908().method_8396((class_1657) null, method_24515(), BWSoundEvents.ENTITY_GENERIC_PLING, player.method_5634(), 1.0f, 1.0f);
                    if (BWComponents.TRANSFORMATION_COMPONENT.get(player).isAlternateForm()) {
                        TransformationAbilityPacket.useAbility(player, true);
                    }
                    BWComponents.TRANSFORMATION_COMPONENT.get(player).getTransformation().onRemoved(player);
                    BWComponents.TRANSFORMATION_COMPONENT.get(player).setTransformation(BWTransformations.HUMAN);
                    BWComponents.TRANSFORMATION_COMPONENT.get(player).getTransformation().onAdded(player);
                }
                return class_1269.method_29236(client);
            }
        }
        return super.method_5992(player, hand);
    }

    public boolean method_5931(class_1657 player) {
        return false;
    }

    public boolean method_6049(class_1293 effect) {
        return effect.method_5579().method_18792() == class_4081.field_18271;
    }

    public boolean method_6086() {
        return false;
    }

    public boolean method_17326() {
        return true;
    }

    public boolean method_6121(class_1297 target) {
        boolean flag = super.method_6121(target);
        if (flag && (target instanceof class_1309)) {
            ((class_1309) target).method_6092(new class_1293(BWStatusEffects.MORTAL_COIL, 1200));
            ((class_1309) target).method_6092(new class_1293(class_1294.field_5920, 80, 0));
            target.method_5762(0.0d, 0.2d, 0.0d);
            method_6104(class_1268.field_5808);
        }
        return flag;
    }

    public boolean method_5747(float fallDistance, float damageMultiplier, class_1282 damageSource) {
        return false;
    }

    protected void method_5623(double heightDifference, boolean onGround, class_2680 landedState, class_2338 landedPosition) {
    }

    public void method_5980(@Nullable class_1309 target) {
        if (method_37908().method_8530()) {
            target = null;
        }
        super.method_5980(target);
    }

    public void method_5665(@Nullable class_2561 name) {
        super.method_5665(name);
        this.bossBar.method_5413(method_5476());
    }

    public void method_5837(class_3222 player) {
        super.method_5837(player);
        this.bossBar.method_14088(player);
    }

    public void method_5742(class_3222 player) {
        super.method_5742(player);
        this.bossBar.method_14089(player);
    }

    public void method_5749(class_2487 tag) {
        super.method_5749(tag);
        if (method_16914()) {
            this.bossBar.method_5413(method_5476());
        }
        this.timeSinceLastAttack = tag.method_10550("TimeSinceLastAttack");
        fromNbtPledgeable(tag);
    }

    public void method_5652(class_2487 tag) {
        super.method_5652(tag);
        tag.method_10569("TimeSinceLastAttack", this.timeSinceLastAttack);
        toNbtPledgeable(tag);
    }

    protected boolean hasShiny() {
        return false;
    }

    public int getVariants() {
        return 0;
    }

    protected void method_5959() {
        this.field_6201.method_6277(0, new class_1347(this));
        this.field_6201.method_6277(1, new class_1366(this, 1.0d, true));
        this.field_6201.method_6277(2, new class_1394(this, 1.0d));
        this.field_6201.method_6277(3, new class_1361(this, class_1657.class, 8.0f));
        this.field_6201.method_6277(3, new class_1376(this));
        this.field_6185.method_6277(0, new class_1399(this, new Class[0]));
        this.field_6185.method_6277(1, new class_1400(this, class_1309.class, 10, true, false, entity -> {
            return (entity.method_6046() == BewitchmentAPI.DEMON || BWUtil.getArmorPieces(entity, stack -> {
                return (stack.method_7909() instanceof class_1738) && stack.method_7909().method_7686() == BWMaterials.BESMIRCHED_ARMOR;
            }) >= 3 || ((entity instanceof class_1657) && BewitchmentAPI.isPledged((class_1657) entity, getPledgeID()))) ? false : true;
        }));
    }
}
