package com.unity3d.ads.core.domain;

import android.content.Context;
import android.content.Intent;
import cf.n5;
import com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer;
import com.unity3d.ads.adplayer.DisplayMessage;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.Map;
import kotlin.jvm.internal.m;
import vf.r;
import xg.k;
import xg.m1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidHandleOpenUrl implements HandleOpenUrl {
    private final Context context;
    private final IntentCreation intentCreation;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleOpenUrl$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidHandleOpenUrl", f = "AndroidHandleOpenUrl.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE}, m = "invoke")
    public static final class AnonymousClass1 extends cg.c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidHandleOpenUrl.this.invoke(null, null, null, null, null, false, this);
        }
    }

    public AndroidHandleOpenUrl(Context context, IntentCreation intentCreation) {
        m.f(context, "context");
        m.f(intentCreation, "intentCreation");
        this.context = context;
        this.intentCreation = intentCreation;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.HandleOpenUrl
    public Object invoke(final AdObject adObject, String str, String str2, String str3, Map<String, ? extends Object> map, boolean z2, ag.c cVar) {
        AnonymousClass1 anonymousClass1;
        Object objI;
        boolean success;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object objO = anonymousClass1.result;
        bg.a aVar = bg.a.f2840a;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            n5.y(objO);
            Intent intentInvoke = this.intentCreation.invoke(str, str2, str3, map);
            if (adObject.getAdType() == DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_BANNER) {
                intentInvoke.setFlags(268435456);
                try {
                    this.context.startActivity(intentInvoke);
                    objI = r.f34459a;
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                success = !(objI instanceof vf.h);
            } else {
                final m1 m1Var = new m1(AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages(), new AndroidHandleOpenUrl$invoke$result$1(adObject, intentInvoke, z2, null));
                xg.g gVar = new xg.g() { // from class: com.unity3d.ads.core.domain.AndroidHandleOpenUrl$invoke$$inlined$filter$1

                    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleOpenUrl$invoke$$inlined$filter$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
                    public static final class AnonymousClass2<T> implements xg.h {
                        final /* synthetic */ AdObject $adObject$inlined;
                        final /* synthetic */ xg.h $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleOpenUrl$invoke$$inlined$filter$1$2$1, reason: invalid class name */
                        @cg.e(c = "com.unity3d.ads.core.domain.AndroidHandleOpenUrl$invoke$$inlined$filter$1$2", f = "AndroidHandleOpenUrl.kt", l = {50}, m = "emit")
                        public static final class AnonymousClass1 extends cg.c {
                            Object L$0;
                            Object L$1;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(ag.c cVar) {
                                super(cVar);
                            }

                            @Override // cg.a
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(xg.h hVar, AdObject adObject) {
                            this.$this_unsafeFlow = hVar;
                            this.$adObject$inlined = adObject;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // xg.h
                        public final Object emit(Object obj, ag.c cVar) {
                            AnonymousClass1 anonymousClass1;
                            if (cVar instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) cVar;
                                int i4 = anonymousClass1.label;
                                if ((i4 & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i4 - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(cVar);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(cVar);
                            }
                            Object obj2 = anonymousClass1.result;
                            bg.a aVar = bg.a.f2840a;
                            int i10 = anonymousClass1.label;
                            if (i10 == 0) {
                                n5.y(obj2);
                                xg.h hVar = this.$this_unsafeFlow;
                                DisplayMessage displayMessage = (DisplayMessage) obj;
                                if ((displayMessage instanceof DisplayMessage.OpenUrlResult) && m.a(displayMessage.getOpportunityId(), ProtobufExtensionsKt.toUUID(this.$adObject$inlined.getOpportunityId()).toString())) {
                                    anonymousClass1.label = 1;
                                    if (hVar.emit(obj, anonymousClass1) == aVar) {
                                        return aVar;
                                    }
                                }
                            } else {
                                if (i10 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                n5.y(obj2);
                            }
                            return r.f34459a;
                        }
                    }

                    @Override // xg.g
                    public Object collect(xg.h hVar, ag.c cVar2) {
                        Object objCollect = m1Var.collect(new AnonymousClass2(hVar, adObject), cVar2);
                        return objCollect == bg.a.f2840a ? objCollect : r.f34459a;
                    }
                };
                anonymousClass1.label = 1;
                objO = k.o(gVar, anonymousClass1);
                if (objO == aVar) {
                    return aVar;
                }
            }
            return Boolean.valueOf(success);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        n5.y(objO);
        m.d(objO, "null cannot be cast to non-null type com.unity3d.ads.adplayer.DisplayMessage.OpenUrlResult");
        success = ((DisplayMessage.OpenUrlResult) objO).getSuccess();
        return Boolean.valueOf(success);
    }
}
