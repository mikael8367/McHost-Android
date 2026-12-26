package com.android.billingclient.api;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zzdz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f5819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BillingResult f5820b;

    public zzdz(BillingResult billingResult, List list) {
        this.f5819a = list;
        this.f5820b = billingResult;
    }

    public final BillingResult zza() {
        return this.f5820b;
    }

    public final List zzb() {
        return this.f5819a;
    }
}
