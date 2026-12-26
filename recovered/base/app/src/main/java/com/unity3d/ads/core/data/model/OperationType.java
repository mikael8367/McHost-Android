package com.unity3d.ads.core.data.model;

import cf.j3;
import dg.a;
import java.util.Locale;
import x8.b;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public enum OperationType {
    UNKNOWN,
    INITIALIZATION,
    LOAD,
    LOAD_HEADER_BIDDING,
    SHOW,
    REFRESH,
    AD_VIEWER_REQUEST,
    PRIVACY_UPDATE,
    INITIALIZATION_COMPLETED,
    TRANSACTION_EVENT,
    AD_REVENUE_EVENT,
    LIFECYCLE_EVENT,
    GET_TOKEN,
    DIAGNOSTIC_EVENT,
    OPERATIVE_EVENT,
    UNIVERSAL_EVENT;

    private static final /* synthetic */ a $ENTRIES = j3.h(values());

    public static a getEntries() {
        return $ENTRIES;
    }

    @Override // java.lang.Enum
    public String toString() {
        String string = super.toString();
        Locale locale = Locale.ROOT;
        return b.c(locale, "ROOT", string, locale, "toLowerCase(...)");
    }
}
