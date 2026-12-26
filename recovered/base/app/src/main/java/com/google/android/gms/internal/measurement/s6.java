package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class s6 extends h6 implements t6 {
    public static t6 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof t6 ? (t6) iInterfaceQueryLocalInterface : new r6(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService", 1);
    }

    @Override // com.google.android.gms.internal.measurement.h6
    public final boolean m(int i4, Parcel parcel, Parcel parcel2) {
        boolean z2;
        v6 u6Var = null;
        x6 w6Var = null;
        v6 u6Var2 = null;
        v6 u6Var3 = null;
        v6 u6Var4 = null;
        v6 u6Var5 = null;
        z6 y6Var = null;
        z6 y6Var2 = null;
        z6 y6Var3 = null;
        v6 u6Var6 = null;
        v6 u6Var7 = null;
        v6 u6Var8 = null;
        v6 u6Var9 = null;
        v6 u6Var10 = null;
        v6 u6Var11 = null;
        c7 a7Var = null;
        v6 u6Var12 = null;
        v6 u6Var13 = null;
        v6 u6Var14 = null;
        v6 u6Var15 = null;
        v6 u6Var16 = null;
        switch (i4) {
            case 1:
                e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
                d7 d7Var = (d7) i6.a(parcel, d7.CREATOR);
                long j = parcel.readLong();
                i6.d(parcel);
                initialize(aVarZ1, d7Var, j);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) i6.a(parcel, Bundle.CREATOR);
                boolean z8 = parcel.readInt() != 0;
                boolean z10 = parcel.readInt() != 0;
                long j10 = parcel.readLong();
                i6.d(parcel);
                logEvent(string, string2, bundle, z8, z10, j10);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) i6.a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u6Var = iInterfaceQueryLocalInterface instanceof v6 ? (v6) iInterfaceQueryLocalInterface : new u6(strongBinder);
                }
                v6 v6Var = u6Var;
                long j11 = parcel.readLong();
                i6.d(parcel);
                logEventAndBundle(string3, string4, bundle2, v6Var, j11);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                e9.a aVarZ2 = e9.b.z1(parcel.readStrongBinder());
                ClassLoader classLoader = i6.f17318a;
                z2 = parcel.readInt() != 0;
                long j12 = parcel.readLong();
                i6.d(parcel);
                setUserProperty(string5, string6, aVarZ2, z2, j12);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                ClassLoader classLoader2 = i6.f17318a;
                z2 = parcel.readInt() != 0;
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u6Var16 = iInterfaceQueryLocalInterface2 instanceof v6 ? (v6) iInterfaceQueryLocalInterface2 : new u6(strongBinder2);
                }
                i6.d(parcel);
                getUserProperties(string7, string8, z2, u6Var16);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u6Var15 = iInterfaceQueryLocalInterface3 instanceof v6 ? (v6) iInterfaceQueryLocalInterface3 : new u6(strongBinder3);
                }
                i6.d(parcel);
                getMaxUserProperties(string9, u6Var15);
                break;
            case 7:
                String string10 = parcel.readString();
                long j13 = parcel.readLong();
                i6.d(parcel);
                setUserId(string10, j13);
                break;
            case 8:
                Bundle bundle3 = (Bundle) i6.a(parcel, Bundle.CREATOR);
                long j14 = parcel.readLong();
                i6.d(parcel);
                setConditionalUserProperty(bundle3, j14);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) i6.a(parcel, Bundle.CREATOR);
                i6.d(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u6Var14 = iInterfaceQueryLocalInterface4 instanceof v6 ? (v6) iInterfaceQueryLocalInterface4 : new u6(strongBinder4);
                }
                i6.d(parcel);
                getConditionalUserProperties(string13, string14, u6Var14);
                break;
            case 11:
                ClassLoader classLoader3 = i6.f17318a;
                z2 = parcel.readInt() != 0;
                long j15 = parcel.readLong();
                i6.d(parcel);
                setMeasurementEnabled(z2, j15);
                break;
            case 12:
                long j16 = parcel.readLong();
                i6.d(parcel);
                resetAnalyticsData(j16);
                break;
            case 13:
                long j17 = parcel.readLong();
                i6.d(parcel);
                setMinimumSessionDuration(j17);
                break;
            case 14:
                long j18 = parcel.readLong();
                i6.d(parcel);
                setSessionTimeoutDuration(j18);
                break;
            case 15:
                e9.a aVarZ3 = e9.b.z1(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j19 = parcel.readLong();
                i6.d(parcel);
                setCurrentScreen(aVarZ3, string15, string16, j19);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u6Var13 = iInterfaceQueryLocalInterface5 instanceof v6 ? (v6) iInterfaceQueryLocalInterface5 : new u6(strongBinder5);
                }
                i6.d(parcel);
                getCurrentScreenName(u6Var13);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u6Var12 = iInterfaceQueryLocalInterface6 instanceof v6 ? (v6) iInterfaceQueryLocalInterface6 : new u6(strongBinder6);
                }
                i6.d(parcel);
                getCurrentScreenClass(u6Var12);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    a7Var = iInterfaceQueryLocalInterface7 instanceof c7 ? (c7) iInterfaceQueryLocalInterface7 : new a7(strongBinder7, "com.google.android.gms.measurement.api.internal.IStringProvider", 1);
                }
                i6.d(parcel);
                setInstanceIdProvider(a7Var);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u6Var11 = iInterfaceQueryLocalInterface8 instanceof v6 ? (v6) iInterfaceQueryLocalInterface8 : new u6(strongBinder8);
                }
                i6.d(parcel);
                getCachedAppInstanceId(u6Var11);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u6Var10 = iInterfaceQueryLocalInterface9 instanceof v6 ? (v6) iInterfaceQueryLocalInterface9 : new u6(strongBinder9);
                }
                i6.d(parcel);
                getAppInstanceId(u6Var10);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u6Var9 = iInterfaceQueryLocalInterface10 instanceof v6 ? (v6) iInterfaceQueryLocalInterface10 : new u6(strongBinder10);
                }
                i6.d(parcel);
                getGmpAppId(u6Var9);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u6Var8 = iInterfaceQueryLocalInterface11 instanceof v6 ? (v6) iInterfaceQueryLocalInterface11 : new u6(strongBinder11);
                }
                i6.d(parcel);
                generateEventId(u6Var8);
                break;
            case 23:
                String string17 = parcel.readString();
                long j20 = parcel.readLong();
                i6.d(parcel);
                beginAdUnitExposure(string17, j20);
                break;
            case 24:
                String string18 = parcel.readString();
                long j21 = parcel.readLong();
                i6.d(parcel);
                endAdUnitExposure(string18, j21);
                break;
            case 25:
                e9.a aVarZ4 = e9.b.z1(parcel.readStrongBinder());
                long j22 = parcel.readLong();
                i6.d(parcel);
                onActivityStarted(aVarZ4, j22);
                break;
            case 26:
                e9.a aVarZ5 = e9.b.z1(parcel.readStrongBinder());
                long j23 = parcel.readLong();
                i6.d(parcel);
                onActivityStopped(aVarZ5, j23);
                break;
            case 27:
                e9.a aVarZ6 = e9.b.z1(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) i6.a(parcel, Bundle.CREATOR);
                long j24 = parcel.readLong();
                i6.d(parcel);
                onActivityCreated(aVarZ6, bundle5, j24);
                break;
            case 28:
                e9.a aVarZ7 = e9.b.z1(parcel.readStrongBinder());
                long j25 = parcel.readLong();
                i6.d(parcel);
                onActivityDestroyed(aVarZ7, j25);
                break;
            case 29:
                e9.a aVarZ8 = e9.b.z1(parcel.readStrongBinder());
                long j26 = parcel.readLong();
                i6.d(parcel);
                onActivityPaused(aVarZ8, j26);
                break;
            case 30:
                e9.a aVarZ9 = e9.b.z1(parcel.readStrongBinder());
                long j27 = parcel.readLong();
                i6.d(parcel);
                onActivityResumed(aVarZ9, j27);
                break;
            case 31:
                e9.a aVarZ10 = e9.b.z1(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u6Var7 = iInterfaceQueryLocalInterface12 instanceof v6 ? (v6) iInterfaceQueryLocalInterface12 : new u6(strongBinder12);
                }
                long j28 = parcel.readLong();
                i6.d(parcel);
                onActivitySaveInstanceState(aVarZ10, u6Var7, j28);
                break;
            case 32:
                Bundle bundle6 = (Bundle) i6.a(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u6Var6 = iInterfaceQueryLocalInterface13 instanceof v6 ? (v6) iInterfaceQueryLocalInterface13 : new u6(strongBinder13);
                }
                long j29 = parcel.readLong();
                i6.d(parcel);
                performAction(bundle6, u6Var6, j29);
                break;
            case 33:
                int i10 = parcel.readInt();
                String string19 = parcel.readString();
                e9.a aVarZ11 = e9.b.z1(parcel.readStrongBinder());
                e9.a aVarZ12 = e9.b.z1(parcel.readStrongBinder());
                e9.a aVarZ13 = e9.b.z1(parcel.readStrongBinder());
                i6.d(parcel);
                logHealthData(i10, string19, aVarZ11, aVarZ12, aVarZ13);
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    y6Var3 = iInterfaceQueryLocalInterface14 instanceof z6 ? (z6) iInterfaceQueryLocalInterface14 : new y6(strongBinder14);
                }
                i6.d(parcel);
                setEventInterceptor(y6Var3);
                break;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    y6Var2 = iInterfaceQueryLocalInterface15 instanceof z6 ? (z6) iInterfaceQueryLocalInterface15 : new y6(strongBinder15);
                }
                i6.d(parcel);
                registerOnMeasurementEventListener(y6Var2);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    y6Var = iInterfaceQueryLocalInterface16 instanceof z6 ? (z6) iInterfaceQueryLocalInterface16 : new y6(strongBinder16);
                }
                i6.d(parcel);
                unregisterOnMeasurementEventListener(y6Var);
                break;
            case 37:
                HashMap hashMap = parcel.readHashMap(i6.f17318a);
                i6.d(parcel);
                initForTests(hashMap);
                break;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u6Var5 = iInterfaceQueryLocalInterface17 instanceof v6 ? (v6) iInterfaceQueryLocalInterface17 : new u6(strongBinder17);
                }
                int i11 = parcel.readInt();
                i6.d(parcel);
                getTestFlag(u6Var5, i11);
                break;
            case 39:
                ClassLoader classLoader4 = i6.f17318a;
                z2 = parcel.readInt() != 0;
                i6.d(parcel);
                setDataCollectionEnabled(z2);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u6Var4 = iInterfaceQueryLocalInterface18 instanceof v6 ? (v6) iInterfaceQueryLocalInterface18 : new u6(strongBinder18);
                }
                i6.d(parcel);
                isDataCollectionEnabled(u6Var4);
                break;
            case 41:
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) i6.a(parcel, Bundle.CREATOR);
                i6.d(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                long j30 = parcel.readLong();
                i6.d(parcel);
                clearMeasurementEnabled(j30);
                break;
            case 44:
                Bundle bundle8 = (Bundle) i6.a(parcel, Bundle.CREATOR);
                long j31 = parcel.readLong();
                i6.d(parcel);
                setConsent(bundle8, j31);
                break;
            case 45:
                Bundle bundle9 = (Bundle) i6.a(parcel, Bundle.CREATOR);
                long j32 = parcel.readLong();
                i6.d(parcel);
                setConsentThirdParty(bundle9, j32);
                break;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u6Var3 = iInterfaceQueryLocalInterface19 instanceof v6 ? (v6) iInterfaceQueryLocalInterface19 : new u6(strongBinder19);
                }
                i6.d(parcel);
                getSessionId(u6Var3);
                break;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                Intent intent = (Intent) i6.a(parcel, Intent.CREATOR);
                i6.d(parcel);
                setSgtmDebugInfo(intent);
                break;
            case 50:
                f7 f7Var = (f7) i6.a(parcel, f7.CREATOR);
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                long j33 = parcel.readLong();
                i6.d(parcel);
                setCurrentScreenByScionActivityInfo(f7Var, string20, string21, j33);
                break;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                f7 f7Var2 = (f7) i6.a(parcel, f7.CREATOR);
                long j34 = parcel.readLong();
                i6.d(parcel);
                onActivityStartedByScionActivityInfo(f7Var2, j34);
                break;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                f7 f7Var3 = (f7) i6.a(parcel, f7.CREATOR);
                long j35 = parcel.readLong();
                i6.d(parcel);
                onActivityStoppedByScionActivityInfo(f7Var3, j35);
                break;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                f7 f7Var4 = (f7) i6.a(parcel, f7.CREATOR);
                Bundle bundle10 = (Bundle) i6.a(parcel, Bundle.CREATOR);
                long j36 = parcel.readLong();
                i6.d(parcel);
                onActivityCreatedByScionActivityInfo(f7Var4, bundle10, j36);
                break;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                f7 f7Var5 = (f7) i6.a(parcel, f7.CREATOR);
                long j37 = parcel.readLong();
                i6.d(parcel);
                onActivityDestroyedByScionActivityInfo(f7Var5, j37);
                break;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                f7 f7Var6 = (f7) i6.a(parcel, f7.CREATOR);
                long j38 = parcel.readLong();
                i6.d(parcel);
                onActivityPausedByScionActivityInfo(f7Var6, j38);
                break;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                f7 f7Var7 = (f7) i6.a(parcel, f7.CREATOR);
                long j39 = parcel.readLong();
                i6.d(parcel);
                onActivityResumedByScionActivityInfo(f7Var7, j39);
                break;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                f7 f7Var8 = (f7) i6.a(parcel, f7.CREATOR);
                IBinder strongBinder20 = parcel.readStrongBinder();
                if (strongBinder20 != null) {
                    IInterface iInterfaceQueryLocalInterface20 = strongBinder20.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    u6Var2 = iInterfaceQueryLocalInterface20 instanceof v6 ? (v6) iInterfaceQueryLocalInterface20 : new u6(strongBinder20);
                }
                long j40 = parcel.readLong();
                i6.d(parcel);
                onActivitySaveInstanceStateByScionActivityInfo(f7Var8, u6Var2, j40);
                break;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                IBinder strongBinder21 = parcel.readStrongBinder();
                if (strongBinder21 != null) {
                    IInterface iInterfaceQueryLocalInterface21 = strongBinder21.queryLocalInterface("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                    w6Var = iInterfaceQueryLocalInterface21 instanceof x6 ? (x6) iInterfaceQueryLocalInterface21 : new w6(strongBinder21, "com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback", 1);
                }
                i6.d(parcel);
                retrieveAndUploadBatches(w6Var);
                break;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                String string22 = parcel.readString();
                String string23 = parcel.readString();
                Bundle bundle11 = (Bundle) i6.a(parcel, Bundle.CREATOR);
                boolean z11 = parcel.readInt() != 0;
                boolean z12 = parcel.readInt() != 0;
                long j41 = parcel.readLong();
                long j42 = parcel.readLong();
                i6.d(parcel);
                logEventWithElapsedTime(string22, string23, bundle11, z11, z12, j41, j42);
                break;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                e9.a aVarZ14 = e9.b.z1(parcel.readStrongBinder());
                d7 d7Var2 = (d7) i6.a(parcel, d7.CREATOR);
                long j43 = parcel.readLong();
                long j44 = parcel.readLong();
                i6.d(parcel);
                initializeWithElapsedTime(aVarZ14, d7Var2, j43, j44);
                break;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                long j45 = parcel.readLong();
                long j46 = parcel.readLong();
                i6.d(parcel);
                resetAnalyticsDataWithElapsedTime(j45, j46);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
