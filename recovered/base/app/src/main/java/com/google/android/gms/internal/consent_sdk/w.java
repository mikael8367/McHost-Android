package com.google.android.gms.internal.consent_sdk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f16133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ w[] f16134b;

    /* JADX INFO: Fake field, exist only in values array */
    w EF0;

    static {
        w wVar = new w("DEBUG_PARAM_UNKNOWN", 0);
        w wVar2 = new w("ALWAYS_SHOW", 1);
        w wVar3 = new w("GEO_OVERRIDE_EEA", 2);
        w wVar4 = new w("GEO_OVERRIDE_REGULATED_US_STATE", 3);
        w wVar5 = new w("GEO_OVERRIDE_OTHER", 4);
        w wVar6 = new w("GEO_OVERRIDE_NON_EEA", 5);
        w wVar7 = new w("PREVIEWING_DEBUG_MESSAGES", 6);
        f16133a = wVar7;
        f16134b = new w[]{wVar, wVar2, wVar3, wVar4, wVar5, wVar6, wVar7, new w("GEO_OVERRIDE_USFL", 7)};
    }

    public static w[] values() {
        return (w[]) f16134b.clone();
    }
}
