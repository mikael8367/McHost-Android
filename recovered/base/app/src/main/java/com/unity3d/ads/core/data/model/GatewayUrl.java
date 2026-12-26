package com.unity3d.ads.core.data.model;

import a4.a;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class GatewayUrl {
    private final String url;

    private /* synthetic */ GatewayUrl(String str) {
        this.url = str;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ GatewayUrl m142boximpl(String str) {
        return new GatewayUrl(str);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m143constructorimpl(String url) {
        m.f(url, "url");
        return url;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m144equalsimpl(String str, Object obj) {
        return (obj instanceof GatewayUrl) && m.a(str, ((GatewayUrl) obj).m148unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m145equalsimpl0(String str, String str2) {
        return m.a(str, str2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m146hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m147toStringimpl(String str) {
        return a.f(')', "GatewayUrl(url=", str);
    }

    public boolean equals(Object obj) {
        return m144equalsimpl(this.url, obj);
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return m146hashCodeimpl(this.url);
    }

    public String toString() {
        return m147toStringimpl(this.url);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m148unboximpl() {
        return this.url;
    }
}
