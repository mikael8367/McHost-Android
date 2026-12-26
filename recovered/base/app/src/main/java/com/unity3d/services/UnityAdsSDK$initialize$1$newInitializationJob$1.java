package com.unity3d.services;

import ag.c;
import bg.a;
import cf.n5;
import cg.e;
import cg.i;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.InitializeBoldSDK;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import java.util.Map;
import tg.f;
import ug.c0;
import ug.e0;
import vf.d;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.unity3d.services.UnityAdsSDK$initialize$1$newInitializationJob$1", f = "UnityAdsSDK.kt", l = {123}, m = "invokeSuspend")
public final class UnityAdsSDK$initialize$1$newInitializationJob$1 extends i implements kg.e {
    final /* synthetic */ c0 $initScope;
    final /* synthetic */ d $initializeBoldSDK$delegate;
    final /* synthetic */ long $publicApiEntry;
    final /* synthetic */ d $sendDiagnosticEvent$delegate;
    final /* synthetic */ String $source;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityAdsSDK$initialize$1$newInitializationJob$1(String str, long j, c0 c0Var, d dVar, d dVar2, c cVar) {
        super(2, cVar);
        this.$source = str;
        this.$publicApiEntry = j;
        this.$initScope = c0Var;
        this.$sendDiagnosticEvent$delegate = dVar;
        this.$initializeBoldSDK$delegate = dVar2;
    }

    @Override // cg.a
    public final c create(Object obj, c cVar) {
        return new UnityAdsSDK$initialize$1$newInitializationJob$1(this.$source, this.$publicApiEntry, this.$initScope, this.$sendDiagnosticEvent$delegate, this.$initializeBoldSDK$delegate, cVar);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f2840a;
        int i4 = this.label;
        if (i4 == 0) {
            n5.y(obj);
            SendDiagnosticEvent sendDiagnosticEventInitialize$lambda$7$lambda$6 = UnityAdsSDK.initialize$lambda$7$lambda$6(this.$sendDiagnosticEvent$delegate);
            long jB = tg.d.b();
            InitializeBoldSDK initializeBoldSDKInitialize$lambda$7$lambda$5 = UnityAdsSDK.initialize$lambda$7$lambda$5(this.$initializeBoldSDK$delegate);
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEventInitialize$lambda$7$lambda$6, "native_init_di_resolution_time", new Double(com.google.android.recaptcha.internal.a.b(jB)), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
            String str = this.$source;
            f fVar = new f(this.$publicApiEntry);
            this.label = 1;
            if (initializeBoldSDKInitialize$lambda$7$lambda$5.invoke(str, fVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        e0.j(this.$initScope, null);
        return r.f34459a;
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, c cVar) {
        return ((UnityAdsSDK$initialize$1$newInitializationJob$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
