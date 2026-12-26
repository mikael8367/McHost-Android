package com.google.android.recaptcha.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.m;
import vf.g;
import wf.v;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zzbe {
    public zzbe() {
        new ConcurrentHashMap();
        zzb();
    }

    public static final Set zza(Context context) {
        try {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Object systemService = context.getSystemService("connectivity");
            m.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                linkedHashSet.add(zzqi.TRANSPORT_WIFI);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(0)) {
                linkedHashSet.add(zzqi.TRANSPORT_CELLULAR);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                linkedHashSet.add(zzqi.TRANSPORT_VPN);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(3)) {
                linkedHashSet.add(zzqi.TRANSPORT_ETHERNET);
            }
            if (networkCapabilities != null && networkCapabilities.hasCapability(16)) {
                linkedHashSet.add(zzqi.NET_CAPABILITY_VALIDATED);
            }
            return linkedHashSet;
        } catch (Exception unused) {
            return v.f35062a;
        }
    }

    private static final Map zzb() {
        LinkedHashMap linkedHashMapR0 = z.r0(new g(0, zzqi.NET_CAPABILITY_MMS), new g(1, zzqi.NET_CAPABILITY_SUPL), new g(2, zzqi.NET_CAPABILITY_DUN), new g(3, zzqi.NET_CAPABILITY_FOTA), new g(4, zzqi.NET_CAPABILITY_IMS), new g(5, zzqi.NET_CAPABILITY_CBS), new g(6, zzqi.NET_CAPABILITY_WIFI_P2P), new g(7, zzqi.NET_CAPABILITY_IA), new g(8, zzqi.NET_CAPABILITY_RCS), new g(9, zzqi.NET_CAPABILITY_XCAP), new g(10, zzqi.NET_CAPABILITY_EIMS), new g(11, zzqi.NET_CAPABILITY_NOT_METERED), new g(12, zzqi.NET_CAPABILITY_INTERNET), new g(13, zzqi.NET_CAPABILITY_NOT_RESTRICTED), new g(14, zzqi.NET_CAPABILITY_TRUSTED), new g(15, zzqi.NET_CAPABILITY_NOT_VPN));
        int i4 = Build.VERSION.SDK_INT;
        linkedHashMapR0.put(17, zzqi.NET_CAPABILITY_CAPTIVE_PORTAL);
        linkedHashMapR0.put(16, zzqi.NET_CAPABILITY_VALIDATED);
        if (i4 >= 28) {
            linkedHashMapR0.put(18, zzqi.NET_CAPABILITY_NOT_ROAMING);
            linkedHashMapR0.put(19, zzqi.NET_CAPABILITY_FOREGROUND);
            linkedHashMapR0.put(20, zzqi.NET_CAPABILITY_NOT_CONGESTED);
            linkedHashMapR0.put(21, zzqi.NET_CAPABILITY_NOT_SUSPENDED);
        }
        if (i4 >= 29) {
            linkedHashMapR0.put(23, zzqi.NET_CAPABILITY_MCX);
        }
        if (i4 >= 30) {
            linkedHashMapR0.put(25, zzqi.NET_CAPABILITY_TEMPORARILY_NOT_METERED);
        }
        if (i4 >= 31) {
            linkedHashMapR0.put(32, zzqi.NET_CAPABILITY_HEAD_UNIT);
            linkedHashMapR0.put(29, zzqi.NET_CAPABILITY_ENTERPRISE);
        }
        if (i4 >= 33) {
            linkedHashMapR0.put(35, zzqi.NET_CAPABILITY_PRIORITIZE_BANDWIDTH);
            linkedHashMapR0.put(34, zzqi.NET_CAPABILITY_PRIORITIZE_LATENCY);
            linkedHashMapR0.put(33, zzqi.NET_CAPABILITY_MMTEL);
        }
        return linkedHashMapR0;
    }
}
