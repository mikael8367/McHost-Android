package com.android.billingclient.api;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class AccountIdentifiers {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5537b;

    public AccountIdentifiers(String str, String str2) {
        this.f5536a = str;
        this.f5537b = str2;
    }

    public String getObfuscatedAccountId() {
        return this.f5536a;
    }

    public String getObfuscatedProfileId() {
        return this.f5537b;
    }
}
