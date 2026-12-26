package com.unity3d.ads.core.domain.capability;

import cf.th;
import com.unity3d.ads.core.domain.IsCronetFallbackAvailable;
import gatewayprotocol.v1.InitializationRequestOuterClass;
import java.util.ArrayList;
import java.util.List;
import kg.c;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.m;
import vf.g;
import wf.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ClassPresenceCapabilitiesChecker implements CapabilitiesChecker {
    public static final Companion Companion = new Companion(null);
    private static final List<g> PROBES = th.F(new g(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_CRONET, "org.chromium.net.CronetEngine"), new g(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_CRONET_FALLBACK_PROVIDER, IsCronetFallbackAvailable.FALLBACK_PROVIDER_CLASS), new g(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_OKHTTP3, "okhttp3.OkHttpClient"), new g(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_PLAY_SERVICES_BASE, "com.google.android.gms.common.GoogleApiAvailability"), new g(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_OMID, "com.iab.omid.library.unity3d.Omid"), new g(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_INSTALL_REFERRER, "com.android.installreferrer.api.InstallReferrerClient"), new g(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_APP_SET_ID, "com.google.android.gms.appset.AppSet"), new g(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_FIREBASE_INSTALLATIONS, "com.google.firebase.installations.FirebaseInstallations"), new g(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_BILLING_CLIENT, "com.android.billingclient.api.BillingClient"), new g(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_AD_QUALITY, "com.ironsource.adqualitysdk.sdk.IronSourceAdQuality"));
    private final c isClassPresent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.capability.ClassPresenceCapabilitiesChecker$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public /* synthetic */ class AnonymousClass1 extends k implements c {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1, CapabilitiesCheckerKt.class, "isClassResolvable", "isClassResolvable(Ljava/lang/String;)Z", 1);
        }

        @Override // kg.c
        public final Boolean invoke(String p10) {
            m.f(p10, "p0");
            return Boolean.valueOf(CapabilitiesCheckerKt.isClassResolvable(p10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final List<g> getPROBES() {
            return ClassPresenceCapabilitiesChecker.PROBES;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ClassPresenceCapabilitiesChecker() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.unity3d.ads.core.domain.capability.CapabilitiesChecker
    public List<InitializationRequestOuterClass.QuickCapabilities.Android.Capability> invoke() {
        List<g> list = PROBES;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Boolean) this.isClassPresent.invoke((String) ((g) obj).f34446b)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(n.T(arrayList, 10));
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList.get(i4);
            i4++;
            arrayList2.add((InitializationRequestOuterClass.QuickCapabilities.Android.Capability) ((g) obj2).f34445a);
        }
        return arrayList2;
    }

    public ClassPresenceCapabilitiesChecker(c isClassPresent) {
        m.f(isClassPresent, "isClassPresent");
        this.isClassPresent = isClassPresent;
    }

    public /* synthetic */ ClassPresenceCapabilitiesChecker(c cVar, int i4, kotlin.jvm.internal.g gVar) {
        this((i4 & 1) != 0 ? AnonymousClass1.INSTANCE : cVar);
    }
}
