package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r6 extends com.google.android.gms.internal.ads.th implements t6 {
    @Override // com.google.android.gms.internal.measurement.t6
    public final void beginAdUnitExposure(String str, long j) {
        Parcel parcelU0 = u0();
        parcelU0.writeString(str);
        parcelU0.writeLong(j);
        E0(parcelU0, 23);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelU0 = u0();
        parcelU0.writeString(str);
        parcelU0.writeString(str2);
        i6.b(parcelU0, bundle);
        E0(parcelU0, 9);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void endAdUnitExposure(String str, long j) {
        Parcel parcelU0 = u0();
        parcelU0.writeString(str);
        parcelU0.writeLong(j);
        E0(parcelU0, 24);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void generateEventId(v6 v6Var) {
        Parcel parcelU0 = u0();
        i6.c(parcelU0, v6Var);
        E0(parcelU0, 22);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void getCachedAppInstanceId(v6 v6Var) {
        Parcel parcelU0 = u0();
        i6.c(parcelU0, v6Var);
        E0(parcelU0, 19);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void getConditionalUserProperties(String str, String str2, v6 v6Var) {
        Parcel parcelU0 = u0();
        parcelU0.writeString(str);
        parcelU0.writeString(str2);
        i6.c(parcelU0, v6Var);
        E0(parcelU0, 10);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void getCurrentScreenClass(v6 v6Var) {
        Parcel parcelU0 = u0();
        i6.c(parcelU0, v6Var);
        E0(parcelU0, 17);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void getCurrentScreenName(v6 v6Var) {
        Parcel parcelU0 = u0();
        i6.c(parcelU0, v6Var);
        E0(parcelU0, 16);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void getGmpAppId(v6 v6Var) {
        Parcel parcelU0 = u0();
        i6.c(parcelU0, v6Var);
        E0(parcelU0, 21);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void getMaxUserProperties(String str, v6 v6Var) {
        Parcel parcelU0 = u0();
        parcelU0.writeString(str);
        i6.c(parcelU0, v6Var);
        E0(parcelU0, 6);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void getUserProperties(String str, String str2, boolean z2, v6 v6Var) {
        Parcel parcelU0 = u0();
        parcelU0.writeString(str);
        parcelU0.writeString(str2);
        ClassLoader classLoader = i6.f17318a;
        parcelU0.writeInt(z2 ? 1 : 0);
        i6.c(parcelU0, v6Var);
        E0(parcelU0, 5);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void initialize(e9.a aVar, d7 d7Var, long j) {
        Parcel parcelU0 = u0();
        i6.c(parcelU0, aVar);
        i6.b(parcelU0, d7Var);
        parcelU0.writeLong(j);
        E0(parcelU0, 1);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void initializeWithElapsedTime(e9.a aVar, d7 d7Var, long j, long j10) {
        Parcel parcelU0 = u0();
        i6.c(parcelU0, aVar);
        i6.b(parcelU0, d7Var);
        parcelU0.writeLong(j);
        parcelU0.writeLong(j10);
        E0(parcelU0, 60);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z2, boolean z8, long j, long j10) {
        Parcel parcelU0 = u0();
        parcelU0.writeString(str);
        parcelU0.writeString(str2);
        i6.b(parcelU0, bundle);
        parcelU0.writeInt(z2 ? 1 : 0);
        parcelU0.writeInt(1);
        parcelU0.writeLong(j);
        parcelU0.writeLong(j10);
        E0(parcelU0, 59);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void logHealthData(int i4, String str, e9.a aVar, e9.a aVar2, e9.a aVar3) {
        Parcel parcelU0 = u0();
        parcelU0.writeInt(5);
        parcelU0.writeString("Error with data collection. Data lost.");
        i6.c(parcelU0, aVar);
        i6.c(parcelU0, aVar2);
        i6.c(parcelU0, aVar3);
        E0(parcelU0, 33);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void onActivityCreatedByScionActivityInfo(f7 f7Var, Bundle bundle, long j) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, f7Var);
        i6.b(parcelU0, bundle);
        parcelU0.writeLong(j);
        E0(parcelU0, 53);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void onActivityDestroyedByScionActivityInfo(f7 f7Var, long j) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, f7Var);
        parcelU0.writeLong(j);
        E0(parcelU0, 54);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void onActivityPausedByScionActivityInfo(f7 f7Var, long j) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, f7Var);
        parcelU0.writeLong(j);
        E0(parcelU0, 55);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void onActivityResumedByScionActivityInfo(f7 f7Var, long j) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, f7Var);
        parcelU0.writeLong(j);
        E0(parcelU0, 56);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void onActivitySaveInstanceStateByScionActivityInfo(f7 f7Var, v6 v6Var, long j) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, f7Var);
        i6.c(parcelU0, v6Var);
        parcelU0.writeLong(j);
        E0(parcelU0, 57);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void onActivityStartedByScionActivityInfo(f7 f7Var, long j) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, f7Var);
        parcelU0.writeLong(j);
        E0(parcelU0, 51);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void onActivityStoppedByScionActivityInfo(f7 f7Var, long j) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, f7Var);
        parcelU0.writeLong(j);
        E0(parcelU0, 52);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void registerOnMeasurementEventListener(z6 z6Var) {
        Parcel parcelU0 = u0();
        i6.c(parcelU0, z6Var);
        E0(parcelU0, 35);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void resetAnalyticsData(long j) {
        Parcel parcelU0 = u0();
        parcelU0.writeLong(j);
        E0(parcelU0, 12);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void resetAnalyticsDataWithElapsedTime(long j, long j10) {
        Parcel parcelU0 = u0();
        parcelU0.writeLong(j);
        parcelU0.writeLong(j10);
        E0(parcelU0, 61);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void retrieveAndUploadBatches(x6 x6Var) {
        Parcel parcelU0 = u0();
        i6.c(parcelU0, x6Var);
        E0(parcelU0, 58);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, bundle);
        parcelU0.writeLong(j);
        E0(parcelU0, 8);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void setConsentThirdParty(Bundle bundle, long j) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, bundle);
        parcelU0.writeLong(j);
        E0(parcelU0, 45);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void setCurrentScreenByScionActivityInfo(f7 f7Var, String str, String str2, long j) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, f7Var);
        parcelU0.writeString(str);
        parcelU0.writeString(str2);
        parcelU0.writeLong(j);
        E0(parcelU0, 50);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void setDataCollectionEnabled(boolean z2) {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void setMeasurementEnabled(boolean z2, long j) {
        Parcel parcelU0 = u0();
        ClassLoader classLoader = i6.f17318a;
        parcelU0.writeInt(z2 ? 1 : 0);
        parcelU0.writeLong(j);
        E0(parcelU0, 11);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public final void setUserProperty(String str, String str2, e9.a aVar, boolean z2, long j) {
        Parcel parcelU0 = u0();
        parcelU0.writeString(str);
        parcelU0.writeString(str2);
        i6.c(parcelU0, aVar);
        parcelU0.writeInt(z2 ? 1 : 0);
        parcelU0.writeLong(j);
        E0(parcelU0, 4);
    }
}
