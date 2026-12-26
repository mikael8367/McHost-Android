package com.unity3d.ads;

import android.app.Activity;
import android.content.Context;
import cf.n5;
import cg.e;
import cg.i;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.core.data.datasource.CurrentActivityDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.data.model.ShowConfigurationInternal;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SafeCallbackInvoke;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.UnityAdsSDK;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.di.ServiceKey;
import com.unity3d.services.core.di.ServiceProvider;
import gatewayprotocol.v1.ErrorOuterClass;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.e0;
import vf.r;
import wf.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class RewardedOffersAd {
    public static final Companion Companion = new Companion(null);
    private final AdObject adObject;
    private AdExpiredListener<RewardedOffersAd> onAdExpired;
    private final SafeCallbackInvoke safeCallbackInvoke;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final void load(LoadConfiguration configuration, LoadListener<RewardedOffersAd> listener) {
            m.f(configuration, "configuration");
            m.f(listener, "listener");
            e0.D((c0) ServiceProvider.INSTANCE.getRegistry().resolveService(new ServiceKey(ServiceProvider.NAMED_LOAD_SCOPE, d0.a(c0.class))), null, null, new RewardedOffersAd$Companion$load$1(configuration, listener, null), 3);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.RewardedOffersAd$show$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.RewardedOffersAd$show$1", f = "RewardedOffersAd.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements kg.e {
        final /* synthetic */ ShowConfiguration $configuration;
        final /* synthetic */ Context $context;
        final /* synthetic */ RewardedOffersShowListener $listener;
        int label;
        final /* synthetic */ RewardedOffersAd this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ShowConfiguration showConfiguration, RewardedOffersAd rewardedOffersAd, Context context, RewardedOffersShowListener rewardedOffersShowListener, ag.c cVar) {
            super(2, cVar);
            this.$configuration = showConfiguration;
            this.this$0 = rewardedOffersAd;
            this.$context = context;
            this.$listener = rewardedOffersShowListener;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new AnonymousClass1(this.$configuration, this.this$0, this.$context, this.$listener, cVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            Map<String, String> extras;
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            ShowConfiguration showConfiguration = this.$configuration;
            IServiceProvider iServiceProvider = null;
            Object[] objArr = 0;
            String customRewardString = showConfiguration != null ? showConfiguration.getCustomRewardString() : null;
            ShowConfiguration showConfiguration2 = this.$configuration;
            if (showConfiguration2 == null || (extras = showConfiguration2.getExtras()) == null) {
                extras = u.f35061a;
            }
            ShowConfigurationInternal showConfigurationInternal = new ShowConfigurationInternal(customRewardString, extras);
            UnityAdsShowOptions unityAdsShowOptions = new UnityAdsShowOptions();
            unityAdsShowOptions.setObjectId(ProtobufExtensionsKt.toUUID(this.this$0.adObject.getOpportunityId()).toString());
            unityAdsShowOptions.showConfiguration = showConfigurationInternal;
            this.this$0.adObject.setShowConfiguration(this.$configuration);
            AdObject adObject = this.this$0.adObject;
            ShowConfiguration showConfiguration3 = this.$configuration;
            adObject.setPlayerServerId(showConfiguration3 != null ? showConfiguration3.getCustomRewardString() : null);
            ServiceProvider serviceProvider = ServiceProvider.INSTANCE;
            int i4 = 1;
            CurrentActivityDataSource currentActivityDataSource = (CurrentActivityDataSource) serviceProvider.getRegistry().resolveService(new ServiceKey(null, d0.a(CurrentActivityDataSource.class), 1, null));
            SendDiagnosticEvent sendDiagnosticEvent = (SendDiagnosticEvent) serviceProvider.getRegistry().resolveService(new ServiceKey(null, d0.a(SendDiagnosticEvent.class), 1, null));
            SessionRepository sessionRepository = (SessionRepository) serviceProvider.getRegistry().resolveService(new ServiceKey(null, d0.a(SessionRepository.class), 1, null));
            Activity currentActivity = currentActivityDataSource.getCurrentActivity();
            ShowActivityResolverKt.commitExtras(this.$context, currentActivity, this.$configuration);
            Activity activityResolveEffectiveActivity = ShowActivityResolverKt.resolveEffectiveActivity(this.$context, currentActivity, this.this$0.adObject, sendDiagnosticEvent, sessionRepository);
            this.this$0.adObject.setActivity(activityResolveEffectiveActivity != null ? new WeakReference<>(activityResolveEffectiveActivity) : null);
            UnityAdsSDK unityAdsSDK = new UnityAdsSDK(iServiceProvider, i4, objArr == true ? 1 : 0);
            String placementId = this.this$0.adObject.getPlacementId();
            final RewardedOffersShowListener rewardedOffersShowListener = this.$listener;
            final RewardedOffersAd rewardedOffersAd = this.this$0;
            unityAdsSDK.show(placementId, unityAdsShowOptions, new Listeners() { // from class: com.unity3d.ads.RewardedOffersAd.show.1.2

                /* JADX INFO: renamed from: com.unity3d.ads.RewardedOffersAd$show$1$2$WhenMappings */
                /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
                    public static final /* synthetic */ int[] $EnumSwitchMapping$1;

                    static {
                        int[] iArr = new int[UnityAds.UnityAdsShowError.values().length];
                        try {
                            iArr[UnityAds.UnityAdsShowError.TIMEOUT.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[UnityAds.UnityAdsShowError.EXPIRED.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[UnityAds.UnityAdsShowError.ALREADY_SHOWING.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                        int[] iArr2 = new int[UnityAds.UnityAdsShowCompletionState.values().length];
                        try {
                            iArr2[UnityAds.UnityAdsShowCompletionState.COMPLETED.ordinal()] = 1;
                        } catch (NoSuchFieldError unused4) {
                        }
                        try {
                            iArr2[UnityAds.UnityAdsShowCompletionState.SKIPPED.ordinal()] = 2;
                        } catch (NoSuchFieldError unused5) {
                        }
                        $EnumSwitchMapping$1 = iArr2;
                    }
                }

                @Override // com.unity3d.ads.core.data.model.Listeners
                public void onClick(String placementId2) {
                    m.f(placementId2, "placementId");
                    RewardedOffersShowListener rewardedOffersShowListener2 = rewardedOffersShowListener;
                    if (rewardedOffersShowListener2 != null) {
                        rewardedOffersShowListener2.onClicked(rewardedOffersAd);
                    }
                }

                @Override // com.unity3d.ads.core.data.model.Listeners
                public void onComplete(String placementId2, UnityAds.UnityAdsShowCompletionState state) {
                    ShowFinishState showFinishState;
                    m.f(placementId2, "placementId");
                    m.f(state, "state");
                    int i10 = WhenMappings.$EnumSwitchMapping$1[state.ordinal()];
                    if (i10 == 1) {
                        showFinishState = ShowFinishState.COMPLETED;
                    } else {
                        if (i10 != 2) {
                            throw new bb.m(false);
                        }
                        showFinishState = ShowFinishState.SKIPPED;
                    }
                    RewardedOffersShowListener rewardedOffersShowListener2 = rewardedOffersShowListener;
                    if (rewardedOffersShowListener2 != null) {
                        rewardedOffersShowListener2.onCompleted(rewardedOffersAd, showFinishState);
                    }
                }

                @Override // com.unity3d.ads.core.data.model.Listeners
                public void onError(String placementId2, UnityAds.UnityAdsShowError error, String message) {
                    ErrorOuterClass.PublicErrorCode publicErrorCode;
                    m.f(placementId2, "placementId");
                    m.f(error, "error");
                    m.f(message, "message");
                    int i10 = WhenMappings.$EnumSwitchMapping$0[error.ordinal()];
                    if (i10 == 1) {
                        publicErrorCode = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_TIMEOUT;
                    } else if (i10 != 2) {
                        publicErrorCode = i10 != 3 ? ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_SHOW_INTERNAL : ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_SHOW_ALREADY_SHOWN;
                    } else {
                        publicErrorCode = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_SHOW_EXPIRED;
                    }
                    RewardedOffersShowListener rewardedOffersShowListener2 = rewardedOffersShowListener;
                    if (rewardedOffersShowListener2 != null) {
                        rewardedOffersShowListener2.onFailed(rewardedOffersAd, new UnityAdsError(publicErrorCode.getNumber(), UnityAdsErrorKt.getShowErrorMsg(publicErrorCode)));
                    }
                }

                @Override // com.unity3d.ads.core.data.model.Listeners
                public void onLeftApplication(String placementId2) {
                    m.f(placementId2, "placementId");
                }

                @Override // com.unity3d.ads.core.data.model.Listeners
                public void onRewarded(String placementId2) {
                    m.f(placementId2, "placementId");
                }

                @Override // com.unity3d.ads.core.data.model.Listeners
                public void onStart(String placementId2) {
                    m.f(placementId2, "placementId");
                    RewardedOffersShowListener rewardedOffersShowListener2 = rewardedOffersShowListener;
                    if (rewardedOffersShowListener2 != null) {
                        rewardedOffersShowListener2.onStarted(rewardedOffersAd);
                    }
                }
            });
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public RewardedOffersAd(AdObject adObject, SafeCallbackInvoke safeCallbackInvoke) {
        c0 scope;
        m.f(adObject, "adObject");
        m.f(safeCallbackInvoke, "safeCallbackInvoke");
        this.adObject = adObject;
        this.safeCallbackInvoke = safeCallbackInvoke;
        AdPlayer adPlayer = adObject.getAdPlayer();
        if (adPlayer == null || (scope = adPlayer.getScope()) == null) {
            return;
        }
        e0.D(scope, null, null, new RewardedOffersAd$1$1(this, null), 3);
    }

    public static final void load(LoadConfiguration loadConfiguration, LoadListener<RewardedOffersAd> loadListener) {
        Companion.load(loadConfiguration, loadListener);
    }

    public static /* synthetic */ void show$default(RewardedOffersAd rewardedOffersAd, Context context, ShowConfiguration showConfiguration, RewardedOffersShowListener rewardedOffersShowListener, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            showConfiguration = null;
        }
        if ((i4 & 4) != 0) {
            rewardedOffersShowListener = null;
        }
        rewardedOffersAd.show(context, showConfiguration, rewardedOffersShowListener);
    }

    public final AdExpiredListener<RewardedOffersAd> getOnAdExpired() {
        return this.onAdExpired;
    }

    public final void setOnAdExpired(AdExpiredListener<RewardedOffersAd> adExpiredListener) {
        this.onAdExpired = adExpiredListener;
    }

    public final void show(Context context, ShowConfiguration showConfiguration, RewardedOffersShowListener rewardedOffersShowListener) {
        e0.D((c0) ServiceProvider.INSTANCE.getRegistry().resolveService(new ServiceKey(ServiceProvider.NAMED_SHOW_SCOPE, d0.a(c0.class))), null, null, new AnonymousClass1(showConfiguration, this, context, rewardedOffersShowListener, null), 3);
    }
}
