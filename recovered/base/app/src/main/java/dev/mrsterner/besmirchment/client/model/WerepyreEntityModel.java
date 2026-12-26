package dev.mrsterner.besmirchment.client.model;

import com.unity3d.services.UnityAdsConstants;
import dev.mrsterner.besmirchment.common.entity.WerepyreEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1306;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_5603;
import net.minecraft.class_5605;
import net.minecraft.class_5606;
import net.minecraft.class_5607;
import net.minecraft.class_5609;
import net.minecraft.class_5610;
import net.minecraft.class_572;
import net.minecraft.class_630;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/client/model/WerepyreEntityModel.class */
@Environment(EnvType.CLIENT)
public class WerepyreEntityModel<T extends WerepyreEntity> extends class_572<T> {
    public final class_630 neck;
    public final class_630 body;
    private final class_630 tail01;
    private final class_630 lWing01;
    private final class_630 lWingMembrane01;
    private final class_630 lWingMembrane02;
    private final class_630 lWing02;
    private final class_630 lWing03;
    private final class_630 lWing04;
    private final class_630 lWing05;
    private final class_630 rWing01;
    private final class_630 rWingMembrane01;
    private final class_630 rWingMembrane02;
    private final class_630 rWing02;
    private final class_630 rWing03;
    private final class_630 rWing04;
    private final class_630 rWing05;
    private final class_630 lLeg01;
    private final class_630 rLeg01;
    public final class_630 lArm01;
    public final class_630 rArm01;
    private boolean realArm;

    public WerepyreEntityModel(class_630 root) {
        super(root);
        this.realArm = false;
        this.neck = root.method_32086("neck");
        this.body = root.method_32086("body");
        this.tail01 = this.body.method_32086("stomach").method_32086("tail01");
        this.lWing01 = this.body.method_32086("lWing01");
        this.lWingMembrane01 = this.lWing01.method_32086("lWingMembrane01");
        this.lWing02 = this.lWing01.method_32086("lWing02");
        this.lWingMembrane02 = this.lWing02.method_32086("lWingMembrane02");
        this.lWing03 = this.lWing02.method_32086("lWing03");
        this.lWing04 = this.lWing03.method_32086("lWing04");
        this.lWing05 = this.lWing04.method_32086("lWing05");
        this.rWing01 = this.body.method_32086("rWing01");
        this.rWingMembrane01 = this.rWing01.method_32086("rWingMembrane01");
        this.rWing02 = this.rWing01.method_32086("rWing02");
        this.rWingMembrane02 = this.rWing02.method_32086("rWingMembrane02");
        this.rWing03 = this.rWing02.method_32086("rWing03");
        this.rWing04 = this.rWing03.method_32086("rWing04");
        this.rWing05 = this.rWing04.method_32086("rWing05");
        this.lLeg01 = this.body.method_32086("stomach").method_32086("lLeg01");
        this.rLeg01 = this.body.method_32086("stomach").method_32086("rLeg01");
        this.lArm01 = root.method_32086("lArm01");
        this.rArm01 = root.method_32086("rArm01");
    }

    public static class_5607 getTexturedModelData() {
        class_5609 data = class_572.method_32011(class_5605.field_27715, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        class_5610 root = data.method_32111();
        class_5610 body = root.method_32117("body", class_5606.method_32108().method_32101(49, 15).method_32097(-5.5f, -3.3f, -2.0f, 11.0f, 11.0f, 8.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5672f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        body.method_32117("head", class_5606.method_32108().method_32101(1, 2).method_32097(-0.5f, 0.7f, -0.4f, 1.0f, 1.0f, 1.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, 2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 stomach = body.method_32117("stomach", class_5606.method_32108().method_32101(16, 16).method_32097(-5.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -3.0f, 10.0f, 12.0f, 6.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 6.9f, 2.6f, -0.3927f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 tail01 = stomach.method_32117("tail01", class_5606.method_32108().method_32101(112, 18).method_32097(-1.5f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, 3.0f, 4.0f, 3.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8.6f, 2.0f, 0.1047f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 tail02 = tail01.method_32117("tail02", class_5606.method_32108().method_32101(115, 27).method_32097(-1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.0f, 2.0f, 7.0f, 2.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.7f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.2094f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 tail03 = tail02.method_32117("tail03", class_5606.method_32108().method_32101(112, 40).method_32098(-1.5f, 0.2f, -1.5f, 3.0f, 4.0f, 3.0f, new class_5605(-0.2f, -0.2f, -0.2f)), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 6.5f, 0.1f, 0.1396f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        tail03.method_32117("tail04", class_5606.method_32108().method_32101(116, 7).method_32098(-1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, 2.0f, 7.0f, 2.0f, new class_5605(-0.1f, -0.1f, -0.1f)), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.4f, 0.0698f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        stomach.method_32117("fur06", class_5606.method_32108().method_32101(90, 52).method_32097(-2.0f, -1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4.0f, 5.0f, 2.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 6.6f, 1.5f, 0.6981f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        stomach.method_32117("fur05", class_5606.method_32108().method_32101(90, 43).method_32097(-2.0f, -1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4.0f, 5.0f, 2.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4.7f, 1.6f, 0.6981f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 lLeg01 = stomach.method_32117("lLeg01", class_5606.method_32108().method_32101(11, 46).method_32097(-2.3f, -1.1f, -1.9f, 5.0f, 13.0f, 5.0f), class_5603.method_32091(2.7f, 10.2f, -0.4f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 lLeg02 = lLeg01.method_32117("lLeg02", class_5606.method_32108().method_32101(0, 35).method_32097(-2.01f, 0.4f, -2.0f, 4.0f, 7.0f, 4.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 9.8f, 0.5f, 1.309f, -0.0524f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 lLeg03 = lLeg02.method_32117("lLeg03", class_5606.method_32108().method_32101(0, 22).method_32097(-1.5f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, 3.0f, 10.0f, 3.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.9f, 0.8f, -0.7854f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.0873f));
        class_5610 lFoot = lLeg03.method_32117("lFoot", class_5606.method_32108().method_32101(0, 14).method_32097(-2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.8f, 4.0f, 2.0f, 5.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8.7f, -1.2f, 0.1309f, 0.0436f, -0.0087f));
        lFoot.method_32117("lFootClaw01", class_5606.method_32108().method_32101(1, 48).method_32097(-0.5f, -0.5f, -1.7f, 1.0f, 2.0f, 3.0f), class_5603.method_32091(-1.3f, 0.5f, -2.6f, 0.2269f, 0.1047f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        lFoot.method_32117("lFootClaw02", class_5606.method_32108().method_32101(1, 48).method_32097(-0.5f, -0.5f, -1.7f, 1.0f, 2.0f, 3.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5f, -2.6f, 0.2269f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        lFoot.method_32117("lFootClaw03", class_5606.method_32108().method_32101(1, 48).method_32097(-0.5f, -0.5f, -1.7f, 1.0f, 2.0f, 3.0f), class_5603.method_32091(1.3f, 0.5f, -2.6f, 0.2269f, -0.1047f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 rLeg01 = stomach.method_32117("rLeg01", class_5606.method_32108().method_32101(11, 46).method_32106(true).method_32097(-2.7f, -1.1f, -1.9f, 5.0f, 13.0f, 5.0f), class_5603.method_32091(-2.7f, 10.2f, -0.4f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 rLeg02 = rLeg01.method_32117("rLeg02", class_5606.method_32108().method_32101(0, 35).method_32106(true).method_32097(-1.99f, 0.4f, -2.0f, 4.0f, 7.0f, 4.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 9.8f, 0.5f, 1.309f, 0.0524f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 rLeg03 = rLeg02.method_32117("rLeg03", class_5606.method_32108().method_32101(0, 22).method_32106(true).method_32097(-1.5f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5f, 3.0f, 10.0f, 3.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.9f, 0.8f, -0.7854f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.0873f));
        class_5610 rFoot = rLeg03.method_32117("rFoot", class_5606.method_32108().method_32101(0, 14).method_32106(true).method_32097(-2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.8f, 4.0f, 2.0f, 5.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8.7f, -1.2f, 0.1309f, -0.0436f, 0.0087f));
        rFoot.method_32117("rFootClaw01", class_5606.method_32108().method_32101(1, 48).method_32106(true).method_32097(-0.5f, -0.5f, -1.7f, 1.0f, 2.0f, 3.0f), class_5603.method_32091(1.3f, 0.5f, -2.6f, 0.2269f, -0.1047f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        rFoot.method_32117("rFootClaw02", class_5606.method_32108().method_32101(1, 48).method_32106(true).method_32097(-0.5f, -0.5f, -1.7f, 1.0f, 2.0f, 3.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5f, -2.6f, 0.2269f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        rFoot.method_32117("rFootClaw03", class_5606.method_32108().method_32101(1, 48).method_32106(true).method_32097(-0.5f, -0.5f, -1.7f, 1.0f, 2.0f, 3.0f), class_5603.method_32091(-1.3f, 0.5f, -2.6f, 0.2269f, 0.1047f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        body.method_32117("fur04", class_5606.method_32108().method_32101(90, 35).method_32097(-2.5f, -1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.0f, 4.0f, 2.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.3f, 4.9f, 0.4363f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        body.method_32117("fur03", class_5606.method_32108().method_32101(90, 24).method_32097(-4.0f, -1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8.0f, 7.0f, 2.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -3.6f, 4.5f, 0.6807f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        body.method_32117("fur02", class_5606.method_32108().method_32101(90, 11).method_32097(-5.0f, -1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 10.0f, 8.0f, 2.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -4.7f, 3.4f, 1.0908f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 lWing01 = body.method_32117("lWing01", class_5606.method_32108().method_32101(78, 99).method_32097(-1.7f, -0.5f, -1.1f, 2.0f, 4.0f, 9.0f), class_5603.method_32091(2.5f, 1.2f, 6.4f, -0.2618f, 0.5236f, -0.2618f));
        class_5610 lWing02 = lWing01.method_32117("lWing02", class_5606.method_32108().method_32101(93, 114).method_32097(-1.7243f, -1.5568f, -1.8828f, 2.0f, 3.0f, 11.0f), class_5603.method_32091(0.346f, 0.3487f, 9.1164f, 1.3526f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 lWing03 = lWing02.method_32117("lWing03", class_5606.method_32108().method_32101(108, 99).method_32097(-1.7f, -0.7f, -1.9f, 2.0f, 13.0f, 3.0f), class_5603.method_32091(0.1f, -0.5f, 9.1f, -0.1222f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 lWing04 = lWing03.method_32117("lWing04", class_5606.method_32108().method_32101(118, 99).method_32097(-1.2f, -0.4f, -0.9f, 1.0f, 17.0f, 2.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 11.7f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.0472f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        lWing04.method_32117("lWing05", class_5606.method_32108().method_32101(124, 99).method_32097(-0.3f, -1.0f, -1.0f, 1.0f, 15.0f, 1.0f), class_5603.method_32091(-0.7f, 17.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.6981f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        lWing04.method_32117("lWingMembrane03", class_5606.method_32108().method_32101(0, 62).method_32097(-0.6f, -9.6f, -29.5f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 37.0f, 29.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 7.7f, -0.4f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        lWing02.method_32117("lWingMembrane02", class_5606.method_32108().method_32101(54, 38).method_32097(-0.554f, -2.2513f, -13.2836f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 30.0f, 25.0f), class_5603.method_32091(-0.046f, 0.5513f, 7.4836f, -1.5795f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        lWing02.method_32117("lWingFur2", class_5606.method_32108().method_32101(90, 24).method_32097(-4.5f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, 8.0f, 7.0f, 2.0f), class_5603.method_32091(-2.1f, 0.3f, 2.7f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5272f, 0.2182f));
        lWing01.method_32117("lWingMembrane01", class_5606.method_32108().method_32101(0, 50).method_32097(-0.7f, -9.2f, 0.6f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 22.0f, 16.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.9f, -5.0f, -0.3491f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        lWing01.method_32117("lWingFur01", class_5606.method_32108().method_32101(90, 11).method_32097(-7.5f, 1.0f, -2.0f, 10.0f, 8.0f, 2.0f), class_5603.method_32091(-2.0f, 1.5f, 7.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.5272f, 0.2182f));
        class_5610 rWing01 = body.method_32117("rWing01", class_5606.method_32108().method_32101(78, 99).method_32106(true).method_32097(-0.3f, -0.5f, -1.1f, 2.0f, 4.0f, 9.0f), class_5603.method_32091(-2.5f, 1.2f, 6.4f, -0.2618f, -0.5236f, 0.2618f));
        class_5610 rWing02 = rWing01.method_32117("rWing02", class_5606.method_32108().method_32101(93, 114).method_32106(true).method_32097(-0.2757f, -1.5568f, -1.8828f, 2.0f, 3.0f, 11.0f), class_5603.method_32091(-0.346f, 0.3487f, 9.1164f, 1.3526f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 rWing03 = rWing02.method_32117("rWing03", class_5606.method_32108().method_32101(108, 99).method_32106(true).method_32097(-0.3f, -0.7f, -1.9f, 2.0f, 13.0f, 3.0f), class_5603.method_32091(-0.1f, -0.5f, 9.1f, -0.1222f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 rWing04 = rWing03.method_32117("rWing04", class_5606.method_32108().method_32101(118, 99).method_32106(true).method_32097(0.2f, -0.4f, -0.9f, 1.0f, 17.0f, 2.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 11.7f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.0472f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        rWing04.method_32117("rWing05", class_5606.method_32108().method_32101(124, 99).method_32106(true).method_32097(-0.7f, -1.0f, -1.0f, 1.0f, 15.0f, 1.0f), class_5603.method_32091(0.7f, 17.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.6981f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        rWing04.method_32117("rWingMembrane03", class_5606.method_32108().method_32101(0, 62).method_32106(true).method_32097(0.6f, -9.6f, -29.5f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 37.0f, 29.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 7.7f, -0.4f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        rWing02.method_32117("rWingMembrane02", class_5606.method_32108().method_32101(54, 38).method_32106(true).method_32097(0.554f, -2.2513f, -13.2836f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 30.0f, 25.0f), class_5603.method_32091(0.046f, 0.5513f, 7.4836f, -1.5795f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        rWing02.method_32117("rWingFur02", class_5606.method_32108().method_32101(90, 24).method_32106(true).method_32097(-3.5f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, 8.0f, 7.0f, 2.0f), class_5603.method_32091(2.1f, 0.3f, 2.7f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.5272f, -0.2182f));
        rWing01.method_32117("rWingMembrane01", class_5606.method_32108().method_32101(0, 50).method_32106(true).method_32097(0.7f, -9.2f, 0.6f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 22.0f, 16.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.9f, -5.0f, -0.3491f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        rWing01.method_32117("rWingFur01", class_5606.method_32108().method_32101(90, 11).method_32106(true).method_32097(-2.5f, 1.0f, -2.0f, 10.0f, 8.0f, 2.0f), class_5603.method_32091(2.0f, 1.5f, 7.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.5272f, -0.2182f));
        class_5610 lArm01 = root.method_32117("lArm01", class_5606.method_32108().method_32101(32, 47).method_32097(-2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, 4.0f, 12.0f, 4.0f), class_5603.method_32091(5.5f, -15.0f, 2.0f, 0.1745f, -0.0873f, -0.2356f));
        class_5610 lArm02 = lArm01.method_32117("lArm02", class_5606.method_32108().method_32101(49, 46).method_32097(-1.5f, -1.0f, -1.5f, 3.0f, 13.0f, 3.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 11.5f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.5236f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.1484f));
        lArm02.method_32117("lArmFur", class_5606.method_32108().method_32101(62, 50).method_32097(-0.5f, -0.5f, 1.5f, 1.0f, 8.0f, 4.0f), class_5603.method_32091(0.4f, -4.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.4363f, 0.0873f, 0.0873f));
        class_5610 lClawJoint = lArm02.method_32117("lClawJoint", class_5606.method_32108().method_32097(-0.4f, 1.5f, -0.5f, 1.0f, 1.0f, 1.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8.6f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        lClawJoint.method_32117("lClaw01", class_5606.method_32108().method_32101(27, 0).method_32097(-1.4f, 1.2f, -1.6f, 2.0f, 5.0f, 1.0f), class_5603.method_32091(1.0f, 0.2f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.1047f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.2269f));
        lClawJoint.method_32117("lClaw02", class_5606.method_32108().method_32101(27, 0).method_32097(-1.4f, 1.2f, -0.5f, 2.0f, 5.0f, 1.0f), class_5603.method_32091(1.0f, 0.2f, -0.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.2269f));
        lClawJoint.method_32117("lClaw03", class_5606.method_32108().method_32101(27, 0).method_32097(-1.4f, 1.2f, -0.5f, 2.0f, 5.0f, 1.0f), class_5603.method_32091(1.0f, 0.2f, 0.8f, 0.1047f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.2269f));
        class_5610 rArm01 = root.method_32117("rArm01", class_5606.method_32108().method_32101(32, 47).method_32106(true).method_32097(-2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, 4.0f, 12.0f, 4.0f), class_5603.method_32091(-5.5f, -15.0f, 2.0f, 0.1745f, 0.0873f, 0.2356f));
        class_5610 rArm02 = rArm01.method_32117("rArm02", class_5606.method_32108().method_32101(49, 46).method_32106(true).method_32097(-1.5f, -1.0f, -1.5f, 3.0f, 13.0f, 3.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 11.5f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.5236f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.1484f));
        rArm02.method_32117("rArmFur", class_5606.method_32108().method_32101(62, 50).method_32106(true).method_32097(-0.5f, -0.5f, 1.5f, 1.0f, 8.0f, 4.0f), class_5603.method_32091(-0.4f, -4.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.4363f, -0.0873f, -0.0873f));
        class_5610 rClawJoint = rArm02.method_32117("rClawJoint", class_5606.method_32108().method_32106(true).method_32097(-0.6f, 1.5f, -0.5f, 1.0f, 1.0f, 1.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8.6f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        rClawJoint.method_32117("rClaw01", class_5606.method_32108().method_32101(27, 0).method_32106(true).method_32097(-0.6f, 1.2f, -1.6f, 2.0f, 5.0f, 1.0f), class_5603.method_32091(-1.0f, 0.2f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.1047f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.2269f));
        rClawJoint.method_32117("rClaw02", class_5606.method_32108().method_32101(27, 0).method_32106(true).method_32097(-0.6f, 1.2f, -0.5f, 2.0f, 5.0f, 1.0f), class_5603.method_32091(-1.0f, 0.2f, -0.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.2269f));
        rClawJoint.method_32117("rClaw03", class_5606.method_32108().method_32101(27, 0).method_32106(true).method_32097(-0.6f, 1.2f, -0.5f, 2.0f, 5.0f, 1.0f), class_5603.method_32091(-1.0f, 0.2f, 0.8f, 0.1047f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.2269f));
        class_5610 neck = root.method_32117("neck", class_5606.method_32108().method_32097(-3.5f, -1.5f, -1.0f, 7.0f, 5.0f, 5.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -18.2f, -1.0f, -0.2531f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 head2 = neck.method_32117("head2", class_5606.method_32108().method_32101(44, 0).method_32097(-4.0f, -3.0f, -4.4f, 8.0f, 6.0f, 7.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.5f, -3.6f, 1.9199f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 jawUpperLeft = head2.method_32117("jawUpperLeft", class_5606.method_32108().method_32101(20, 36).method_32097(-1.1f, -1.0f, -2.0f, 2.0f, 4.0f, 2.0f).method_32101(69, 42).method_32097(-0.11f, -0.7f, -4.1f, 1.0f, 2.0f, 4.0f), class_5603.method_32091(1.2f, -5.1f, -1.5f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.1396f));
        jawUpperLeft.method_32117("upperTeethLeft01", class_5606.method_32108().method_32101(56, 37).method_32097(-0.6f, 2.0f, -1.8f, 1.0f, 4.0f, 2.0f), class_5603.method_32091(0.4f, -2.8f, -1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        jawUpperLeft.method_32117("upperTeethLeft02", class_5606.method_32108().method_32101(63, 38).method_32097(-2.27f, 2.4f, -1.4f, 3.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -3.2f, -1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.1367f));
        class_5610 jawUpperRight = head2.method_32117("jawUpperRight", class_5606.method_32108().method_32101(20, 36).method_32106(true).method_32097(-0.9f, -1.0f, -2.0f, 2.0f, 4.0f, 2.0f).method_32101(69, 42).method_32097(-0.81f, -0.7f, -4.1f, 1.0f, 2.0f, 4.0f), class_5603.method_32091(-1.2f, -5.1f, -1.5f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.1396f));
        jawUpperRight.method_32117("upperTeethRight", class_5606.method_32108().method_32101(56, 37).method_32106(true).method_32097(-0.4f, 2.0f, -1.8f, 1.0f, 4.0f, 2.0f), class_5603.method_32091(-0.4f, -2.8f, -1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 jawLower = head2.method_32117("jawLower", class_5606.method_32108().method_32101(39, 37).method_32097(-2.0f, -3.9f, -1.5f, 4.0f, 4.0f, 1.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.1f, -3.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 lowerTeeth01 = jawLower.method_32117("lowerTeeth01", class_5606.method_32108().method_32101(63, 41).method_32097(-1.6f, 2.3f, -0.6f, 1.0f, 3.0f, 1.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -5.7f, 0.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        lowerTeeth01.method_32117("lowerTeeth02", class_5606.method_32108().method_32101(63, 41).method_32097(0.6f, 2.3f, -0.7f, 1.0f, 3.0f, 1.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        class_5610 lEar01 = head2.method_32117("lEar01", class_5606.method_32108().method_32101(77, 0).method_32106(true).method_32097(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, -2.6f, 1.0f, 5.0f, 4.0f), class_5603.method_32091(2.8f, -0.1f, 2.8f, 0.6981f, 0.1222f, -0.6981f));
        lEar01.method_32117("lEar02", class_5606.method_32108().method_32101(81, 11).method_32106(true).method_32097(-1.4f, 2.0f, -2.4f, 1.0f, 7.0f, 2.0f), class_5603.method_32091(-0.3f, -3.0f, -0.5f, 0.2269f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.2618f));
        class_5610 rEar01 = head2.method_32117("rEar01", class_5606.method_32108().method_32101(77, 0).method_32097(-1.0f, -2.0f, -2.6f, 1.0f, 5.0f, 4.0f), class_5603.method_32091(-2.8f, -0.1f, 2.8f, 0.6981f, -0.1222f, 0.6981f));
        rEar01.method_32117("rEar02", class_5606.method_32108().method_32101(81, 11).method_32097(0.4f, 2.0f, -2.4f, 1.0f, 7.0f, 2.0f), class_5603.method_32091(0.3f, -3.0f, -0.5f, 0.2269f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.2618f));
        head2.method_32117("lCheekFur", class_5606.method_32108().method_32101(26, 4).method_32106(true).method_32097(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.8f, -3.3f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 6.0f, 5.0f), class_5603.method_32091(3.5f, -0.5f, -0.6f, 0.1222f, -0.0873f, -0.5236f));
        head2.method_32117("rCheekFur", class_5606.method_32108().method_32101(26, 4).method_32097(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.8f, -3.3f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 6.0f, 5.0f), class_5603.method_32091(-3.5f, -0.5f, -0.6f, 0.1222f, 0.0873f, 0.5236f));
        head2.method_32117("snout", class_5606.method_32108().method_32101(29, 35).method_32097(-1.5f, -2.2f, -2.0f, 3.0f, 4.0f, 2.0f), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -4.2f, -0.1f, 0.182f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        neck.method_32117("fur01", class_5606.method_32108().method_32101(90, 0).method_32098(-3.5f, 2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 7.0f, 7.0f, 2.0f, new class_5605(0.1f, 0.1f, 0.1f)), class_5603.method_32091(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.9f, 1.9635f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        return class_5607.method_32110(data, 128, 128);
    }

    /* JADX INFO: renamed from: setAngles, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void method_2819(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.realArm = false;
        super.method_17087(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        this.realArm = true;
        copyRotation(this.neck, ((class_572) this).field_3398);
        this.neck.method_2851(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -18.2f, -1.0f);
        this.neck.field_3654 -= 0.2531f;
        copyRotation(this.body, ((class_572) this).field_3391);
        this.body.method_2851(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -12.7f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.body.field_3654 += 0.5672f;
        copyRotation(this.lArm01, ((class_572) this).field_27433);
        this.lArm01.method_2851(5.5f, -15.0f, 2.0f);
        this.lArm01.field_3654 += 0.1745f;
        this.lArm01.field_3675 -= 0.0873f;
        this.lArm01.field_3674 -= 0.2356f;
        copyRotation(this.rArm01, ((class_572) this).field_3401);
        this.rArm01.method_2851(-5.5f, -15.0f, 2.0f);
        this.rArm01.field_3654 += 0.1745f;
        this.rArm01.field_3675 += 0.0873f;
        this.rArm01.field_3674 += 0.2356f;
        copyRotation(this.lLeg01, ((class_572) this).field_3397);
        this.lLeg01.field_3654 /= 2.0f;
        this.lLeg01.field_3654 -= 0.75f;
        this.lLeg01.field_3675 -= 0.2269f;
        this.lLeg01.field_3674 -= 0.0873f;
        copyRotation(this.rLeg01, ((class_572) this).field_3392);
        this.rLeg01.field_3654 /= 2.0f;
        this.rLeg01.field_3654 -= 0.75f;
        this.rLeg01.field_3675 -= -0.2269f;
        this.rLeg01.field_3674 += 0.0873f;
        this.tail01.field_3674 = class_3532.method_15374(ageInTicks / 8.0f) / 8.0f;
        boolean flying = entity.getLastJumpTime() <= 20;
        if (flying) {
            if (entity.jumpBeginProgress < 1.0f) {
                entity.jumpBeginProgress += class_310.method_1551().method_1488() / 10.0f;
            }
        } else if (entity.jumpBeginProgress > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            entity.jumpBeginProgress -= class_310.method_1551().method_1488() / 10.0f;
        }
        this.lWing01.field_3675 = class_3532.method_16439(entity.jumpBeginProgress, 0.5236f, 1.0036f);
        this.rWing01.field_3675 = class_3532.method_16439(entity.jumpBeginProgress, -0.5236f, -1.0036f);
        this.lWing02.field_3654 = class_3532.method_16439(entity.jumpBeginProgress, 1.3526f, 1.0036f);
        this.rWing02.field_3654 = class_3532.method_16439(entity.jumpBeginProgress, 1.3526f, 1.0036f);
        this.lWing03.field_3654 = class_3532.method_16439(entity.jumpBeginProgress, -0.1222f, 0.9687f);
        this.rWing03.field_3654 = class_3532.method_16439(entity.jumpBeginProgress, -0.1222f, 0.9687f);
        this.lWing04.field_3654 = class_3532.method_16439(entity.jumpBeginProgress, -1.0472f, -0.2182f);
        this.rWing04.field_3654 = class_3532.method_16439(entity.jumpBeginProgress, -1.0472f, -0.2182f);
        this.lWingMembrane02.field_3654 = class_3532.method_16439(entity.jumpBeginProgress, -1.5795f, -0.7505f);
        this.rWingMembrane02.field_3654 = class_3532.method_16439(entity.jumpBeginProgress, -1.5795f, -0.7505f);
        if (flying) {
            this.lWing01.field_3675 += class_3532.method_15374(ageInTicks / 1.5f) / 3.0f;
            this.rWing01.field_3675 += (-class_3532.method_15374(ageInTicks / 1.5f)) / 3.0f;
        } else {
            this.lWing01.field_3675 += class_3532.method_15374(ageInTicks / 8.0f) / 8.0f;
            this.rWing01.field_3675 += (-class_3532.method_15374(ageInTicks / 8.0f)) / 8.0f;
        }
        if (flying) {
            this.neck.field_3656 += 2.0f;
            this.neck.field_3655 -= 4.0f;
            this.body.field_3656 += 2.0f;
            this.body.field_3655 -= 4.0f;
            this.body.field_3654 += 0.5f;
            this.lArm01.field_3656 += 2.0f;
            this.lArm01.field_3655 -= 4.0f;
            this.rArm01.field_3656 += 2.0f;
            this.rArm01.field_3655 -= 4.0f;
            return;
        }
        if (entity.method_5715()) {
            this.neck.field_3656 += 2.0f;
            this.neck.field_3655 -= 4.0f;
            this.body.field_3656 += 2.0f;
            this.body.field_3655 -= 4.0f;
            this.body.field_3654 += 0.5f;
            this.lArm01.field_3656 += 2.0f;
            this.lArm01.field_3655 -= 4.0f;
            this.rArm01.field_3656 += 2.0f;
            this.rArm01.field_3655 -= 4.0f;
            this.rLeg01.field_3654 -= 0.5f;
            this.lLeg01.field_3654 -= 0.5f;
        }
    }

    public void method_2828(class_4587 matrixStack, class_4588 buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.neck.method_22699(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
        this.lArm01.method_22699(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
        this.rArm01.method_22699(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
        this.body.method_22699(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    protected class_630 method_2808(class_1306 arm) {
        if (this.realArm) {
            return arm == class_1306.field_6182 ? this.lArm01 : this.rArm01;
        }
        return super.method_2808(arm);
    }

    private void copyRotation(class_630 to, class_630 from) {
        to.field_3654 = from.field_3654;
        to.field_3675 = from.field_3675;
        to.field_3674 = from.field_3674;
    }
}
