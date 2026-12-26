package com.unity3d.ads;

import android.app.Activity;
import android.content.Context;
import b4.l;
import cf.j3;
import cf.n5;
import cg.e;
import cg.i;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.UnityServices;
import com.unity3d.services.ads.IUnityAds;
import com.unity3d.services.ads.UnityAdsImplementation;
import com.unity3d.services.core.di.ServiceKey;
import com.unity3d.services.core.di.ServiceProvider;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.properties.ClientProperties;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.e0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class UnityAds {
    public static final UnityAds INSTANCE = new UnityAds();
    private static Boolean nonBehavioral;
    private static Boolean userConsent;
    private static String userIdentifier;
    private static Boolean userOptOut;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public enum UnityAdsInitializationError {
        INTERNAL_ERROR,
        INVALID_ARGUMENT,
        AD_BLOCKER_DETECTED;

        private static final /* synthetic */ dg.a $ENTRIES = j3.h(values());

        public static dg.a getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public enum UnityAdsLoadError {
        INITIALIZE_FAILED,
        INTERNAL_ERROR,
        INVALID_ARGUMENT,
        NO_FILL,
        TIMEOUT;

        private static final /* synthetic */ dg.a $ENTRIES = j3.h(values());

        public static dg.a getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public enum UnityAdsShowCompletionState {
        SKIPPED,
        COMPLETED;

        private static final /* synthetic */ dg.a $ENTRIES = j3.h(values());

        public static dg.a getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public enum UnityAdsShowError {
        NOT_INITIALIZED,
        NOT_READY,
        VIDEO_PLAYER_ERROR,
        INVALID_ARGUMENT,
        NO_CONNECTION,
        ALREADY_SHOWING,
        INTERNAL_ERROR,
        TIMEOUT,
        EXPIRED;

        private static final /* synthetic */ dg.a $ENTRIES = j3.h(values());

        public static dg.a getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.UnityAds$initialize$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.UnityAds$initialize$7", f = "UnityAds.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass7 extends i implements kg.e {
        final /* synthetic */ InitializationConfiguration $configuration;
        final /* synthetic */ InitializationListener $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(InitializationConfiguration initializationConfiguration, InitializationListener initializationListener, ag.c cVar) {
            super(2, cVar);
            this.$configuration = initializationConfiguration;
            this.$listener = initializationListener;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new AnonymousClass7(this.$configuration, this.$listener, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            if (this.$configuration.getMediationInfo() != null) {
                MediationMetaData mediationMetaData = new MediationMetaData(ClientProperties.getApplicationContext());
                InitializationConfiguration initializationConfiguration = this.$configuration;
                mediationMetaData.setName(initializationConfiguration.getMediationInfo().getName());
                mediationMetaData.setVersion(initializationConfiguration.getMediationInfo().getVersion());
                mediationMetaData.set("adapter_version", initializationConfiguration.getMediationInfo().getAdapterVersion());
                mediationMetaData.commit();
            }
            UnityServices.initialize(ClientProperties.getApplicationContext(), this.$configuration.getGameId(), this.$configuration.isTestModeEnabled(), this.$configuration, this.$listener);
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass7) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    private UnityAds() {
    }

    public static final boolean getDebugMode() {
        return UnityAdsImplementation.getInstance().getDebugMode();
    }

    public static final Boolean getNonBehavioral() {
        return nonBehavioral;
    }

    public static final String getToken() {
        return UnityAdsImplementation.getInstance().getToken();
    }

    public static final Boolean getUserConsent() {
        return userConsent;
    }

    public static final String getUserIdentifier() {
        return userIdentifier;
    }

    public static final Boolean getUserOptOut() {
        return userOptOut;
    }

    public static final String getVersion() {
        String version = UnityAdsImplementation.getInstance().getVersion();
        m.e(version, "getVersion(...)");
        return version;
    }

    public static final void initialize(Context context, String str) {
        try {
            UnityAdsImplementation.getInstance().initialize(context, str, false, null);
        } catch (Throwable th2) {
            n5.i(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$4$lambda$3$lambda$2(IUnityAdsInitializationListener iUnityAdsInitializationListener, Throwable th2) {
        iUnityAdsInitializationListener.onInitializationFailed(UnityAdsInitializationError.INTERNAL_ERROR, "Unity Ads SDK initialization failed due to unexpected error: " + th2.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$9$lambda$8$lambda$7(IUnityAdsInitializationListener iUnityAdsInitializationListener, Throwable th2) {
        iUnityAdsInitializationListener.onInitializationFailed(UnityAdsInitializationError.INTERNAL_ERROR, "Unity Ads SDK initialization failed due to unexpected error: " + th2.getMessage());
    }

    public static final boolean isInitialized() {
        return UnityAdsImplementation.getInstance().isInitialized();
    }

    public static final boolean isSupported() {
        return UnityAdsImplementation.getInstance().isSupported();
    }

    public static final void load(String str) {
        try {
            load(str, new IUnityAdsLoadListener() { // from class: com.unity3d.ads.UnityAds$load$1$1
                @Override // com.unity3d.ads.IUnityAdsLoadListener
                public void onUnityAdsAdLoaded(String placementId) {
                    m.f(placementId, "placementId");
                }

                @Override // com.unity3d.ads.IUnityAdsLoadListener
                public void onUnityAdsFailedToLoad(String placementId, UnityAds.UnityAdsLoadError error, String message) {
                    m.f(placementId, "placementId");
                    m.f(error, "error");
                    m.f(message, "message");
                }
            });
        } catch (Throwable th2) {
            n5.i(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void load$lambda$22$lambda$21$lambda$20(IUnityAdsLoadListener iUnityAdsLoadListener, String str, Throwable th2) {
        if (str == null) {
            str = "unknown";
        }
        iUnityAdsLoadListener.onUnityAdsFailedToLoad(str, UnityAdsLoadError.INTERNAL_ERROR, "Unity Ads SDK load failed due to unexpected error: " + th2.getMessage());
    }

    public static final void setDebugMode(boolean z2) {
        try {
            UnityAdsImplementation.getInstance().setDebugMode(z2);
        } catch (Throwable th2) {
            n5.i(th2);
        }
    }

    public static final void setNonBehavioral(Boolean bool) {
        nonBehavioral = bool;
    }

    public static final void setUserConsent(Boolean bool) {
        userConsent = bool;
    }

    public static final void setUserIdentifier(String str) {
        userIdentifier = str;
    }

    public static final void setUserOptOut(Boolean bool) {
        userOptOut = bool;
    }

    public static final void show(Activity activity, String str) {
        try {
            UnityAdsImplementation.getInstance().show(activity, str, new UnityAdsShowOptions(), null);
        } catch (Throwable th2) {
            n5.i(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$16$lambda$15$lambda$14(IUnityAdsShowListener iUnityAdsShowListener, String str, Throwable th2) {
        if (str == null) {
            str = "unknown";
        }
        iUnityAdsShowListener.onUnityAdsShowFailure(str, UnityAdsShowError.INTERNAL_ERROR, "Unity Ads SDK show failed due to unexpected error: " + th2.getMessage());
    }

    public static final void getToken(IUnityAdsTokenListener iUnityAdsTokenListener) {
        Object objI;
        try {
            UnityAdsImplementation.getInstance().getToken(iUnityAdsTokenListener);
            objI = r.f34459a;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (vf.i.b(objI) == null || iUnityAdsTokenListener == null) {
            return;
        }
        Utilities.wrapCustomerListener(new c(iUnityAdsTokenListener, 0));
    }

    public static final void initialize(Context context, String str, IUnityAdsInitializationListener iUnityAdsInitializationListener) {
        Object objI;
        try {
            UnityAdsImplementation.getInstance().initialize(context, str, false, iUnityAdsInitializationListener);
            objI = r.f34459a;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        Throwable thB = vf.i.b(objI);
        if (thB == null || iUnityAdsInitializationListener == null) {
            return;
        }
        Utilities.wrapCustomerListener(new d(iUnityAdsInitializationListener, thB, 1));
    }

    public static final void load(String str, IUnityAdsLoadListener iUnityAdsLoadListener) {
        load(str, new UnityAdsLoadOptions(), iUnityAdsLoadListener);
    }

    public static final void show(Activity activity, String str, IUnityAdsShowListener iUnityAdsShowListener) {
        try {
            UnityAdsImplementation.getInstance().show(activity, str, new UnityAdsShowOptions(), iUnityAdsShowListener);
        } catch (Throwable th2) {
            n5.i(th2);
        }
    }

    public static final void load(String str, UnityAdsLoadOptions unityAdsLoadOptions, IUnityAdsLoadListener iUnityAdsLoadListener) {
        Object objI;
        try {
            IUnityAds unityAdsImplementation = UnityAdsImplementation.getInstance();
            if (unityAdsLoadOptions == null) {
                unityAdsLoadOptions = new UnityAdsLoadOptions();
            }
            unityAdsImplementation.load(str, unityAdsLoadOptions, iUnityAdsLoadListener);
            objI = r.f34459a;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        Throwable thB = vf.i.b(objI);
        if (thB == null || iUnityAdsLoadListener == null) {
            return;
        }
        Utilities.wrapCustomerListener(new l(3, iUnityAdsLoadListener, str, thB));
    }

    public static final void show(Activity activity, String str, UnityAdsShowOptions unityAdsShowOptions) {
        try {
            UnityAdsImplementation.getInstance().show(activity, str, unityAdsShowOptions, null);
        } catch (Throwable th2) {
            n5.i(th2);
        }
    }

    public static final void getToken(TokenConfiguration configuration, IUnityAdsTokenListener listener) {
        Object objI;
        m.f(configuration, "configuration");
        m.f(listener, "listener");
        try {
            UnityAdsImplementation.getInstance().getToken(configuration, listener);
            objI = r.f34459a;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (vf.i.b(objI) != null) {
            Utilities.wrapCustomerListener(new c(listener, 1));
        }
    }

    public static final void show(Activity activity, String str, UnityAdsShowOptions unityAdsShowOptions, IUnityAdsShowListener iUnityAdsShowListener) {
        Object objI;
        try {
            UnityAdsImplementation.getInstance().show(activity, str, unityAdsShowOptions, iUnityAdsShowListener);
            objI = r.f34459a;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        Throwable thB = vf.i.b(objI);
        if (thB == null || iUnityAdsShowListener == null) {
            return;
        }
        Utilities.wrapCustomerListener(new l(2, iUnityAdsShowListener, str, thB));
    }

    public static final void initialize(Context context, String str, boolean z2) {
        try {
            UnityAdsImplementation.getInstance().initialize(context, str, z2, null);
        } catch (Throwable th2) {
            n5.i(th2);
        }
    }

    public static final void initialize(Context context, String str, boolean z2, IUnityAdsInitializationListener iUnityAdsInitializationListener) {
        Object objI;
        try {
            UnityAdsImplementation.getInstance().initialize(context, str, z2, iUnityAdsInitializationListener);
            objI = r.f34459a;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        Throwable thB = vf.i.b(objI);
        if (thB == null || iUnityAdsInitializationListener == null) {
            return;
        }
        Utilities.wrapCustomerListener(new d(iUnityAdsInitializationListener, thB, 0));
    }

    public static final void initialize(InitializationConfiguration configuration, InitializationListener listener) {
        m.f(configuration, "configuration");
        m.f(listener, "listener");
        e0.D((c0) ServiceProvider.INSTANCE.getRegistry().resolveService(new ServiceKey(ServiceProvider.NAMED_INIT_SCOPE, d0.a(c0.class))), null, null, new AnonymousClass7(configuration, listener, null), 3);
    }

    public static /* synthetic */ void getDebugMode$annotations() {
    }

    public static /* synthetic */ void getNonBehavioral$annotations() {
    }

    public static /* synthetic */ void getToken$annotations() {
    }

    public static /* synthetic */ void getUserConsent$annotations() {
    }

    public static /* synthetic */ void getUserIdentifier$annotations() {
    }

    public static /* synthetic */ void getUserOptOut$annotations() {
    }

    public static /* synthetic */ void getVersion$annotations() {
    }

    public static /* synthetic */ void isInitialized$annotations() {
    }

    public static /* synthetic */ void isSupported$annotations() {
    }
}
