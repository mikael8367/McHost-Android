package com.unity3d.ads.core.data.datasource;

import ag.c;
import android.os.Bundle;
import android.os.RemoteException;
import cf.n5;
import cg.e;
import cg.i;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import gatewayprotocol.v1.InitializationRequestOuterClass;
import gatewayprotocol.v1.InstallReferrerKt;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.l;
import vf.h;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$invoke$2$1$1$onInstallReferrerSetupFinished$job$1", f = "AndroidInstallReferrerDataSource.kt", l = {}, m = "invokeSuspend")
public final class AndroidInstallReferrerDataSource$invoke$2$1$1$onInstallReferrerSetupFinished$job$1 extends i implements kg.e {
    final /* synthetic */ l $continuation;
    final /* synthetic */ w6.a $referrerClient;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidInstallReferrerDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidInstallReferrerDataSource$invoke$2$1$1$onInstallReferrerSetupFinished$job$1(w6.a aVar, AndroidInstallReferrerDataSource androidInstallReferrerDataSource, l lVar, c cVar) {
        super(2, cVar);
        this.$referrerClient = aVar;
        this.this$0 = androidInstallReferrerDataSource;
        this.$continuation = lVar;
    }

    @Override // cg.a
    public final c create(Object obj, c cVar) {
        AndroidInstallReferrerDataSource$invoke$2$1$1$onInstallReferrerSetupFinished$job$1 androidInstallReferrerDataSource$invoke$2$1$1$onInstallReferrerSetupFinished$job$1 = new AndroidInstallReferrerDataSource$invoke$2$1$1$onInstallReferrerSetupFinished$job$1(this.$referrerClient, this.this$0, this.$continuation, cVar);
        androidInstallReferrerDataSource$invoke$2$1$1$onInstallReferrerSetupFinished$job$1.L$0 = obj;
        return androidInstallReferrerDataSource$invoke$2$1$1$onInstallReferrerSetupFinished$job$1;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        Object obj2 = r.f34459a;
        bg.a aVar = bg.a.f2840a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        n5.y(obj);
        try {
            try {
                Bundle bundle = (Bundle) this.$referrerClient.b().f28400a;
                l lVar = this.$continuation;
                try {
                    InstallReferrerKt.Dsl.Companion companion = InstallReferrerKt.Dsl.Companion;
                    InitializationRequestOuterClass.InstallReferrer.Builder builderNewBuilder = InitializationRequestOuterClass.InstallReferrer.newBuilder();
                    m.e(builderNewBuilder, "newBuilder(...)");
                    InstallReferrerKt.Dsl dsl_create = companion._create(builderNewBuilder);
                    String string = bundle.getString("install_referrer");
                    if (string != null) {
                        dsl_create.setUrl(string);
                    }
                    dsl_create.setClickTime(bundle.getLong("referrer_click_timestamp_seconds"));
                    dsl_create.setInstallTime(bundle.getLong("install_begin_timestamp_server_seconds"));
                    dsl_create.setInstantExperienceLunch(bundle.getBoolean("google_play_instant"));
                    lVar.resumeWith(dsl_create._build());
                    objI = obj2;
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (!(objI instanceof h)) {
                    SendDiagnosticEvent.DefaultImpls.invoke$default(this.this$0.sendDiagnosticEvent, "install_referral_fetch_completed", (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
                }
            } catch (Throwable th3) {
                try {
                    this.$referrerClient.a();
                    throw th3;
                } catch (Throwable unused) {
                    throw th3;
                }
            }
        } catch (RemoteException unused2) {
            this.this$0.onError(this.$continuation);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable unused3) {
            this.this$0.onError(this.$continuation);
        }
        try {
            this.$referrerClient.a();
        } catch (Throwable unused4) {
        }
        return obj2;
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, c cVar) {
        return ((AndroidInstallReferrerDataSource$invoke$2$1$1$onInstallReferrerSetupFinished$job$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
