package com.unity3d.ads.core.domain.exposure;

import ag.c;
import bg.a;
import cf.l3;
import cf.n5;
import cg.e;
import cg.i;
import com.unity3d.ads.adplayer.model.OnDownloadProgressEvent;
import java.util.Locale;
import kg.f;
import kotlin.jvm.internal.m;
import vf.r;
import wg.t;
import wg.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1", f = "CommonAdViewerExposedFunctions.kt", l = {}, m = "invokeSuspend")
public final class CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1 extends i implements f {
    final /* synthetic */ u $$this$channelFlow;
    final /* synthetic */ String $downloadId;
    /* synthetic */ long J$0;
    /* synthetic */ long J$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1(u uVar, String str, c cVar) {
        super(3, cVar);
        this.$$this$channelFlow = uVar;
        this.$downloadId = str;
    }

    public final Object invoke(long j, long j10, c cVar) {
        CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1 commonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1 = new CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1(this.$$this$channelFlow, this.$downloadId, cVar);
        commonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1.J$0 = j;
        commonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1.J$1 = j10;
        return commonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1.invokeSuspend(r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f2840a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        n5.y(obj);
        long j = this.J$0;
        long j10 = this.J$1;
        Integer num = j10 > 0 ? new Integer(l3.n((int) ((((long) 100) * j) / j10), 0, 100)) : null;
        u uVar = this.$$this$channelFlow;
        String str = this.$downloadId;
        Long l10 = new Long(j10);
        String lowerCase = "REMOTE".toLowerCase(Locale.ROOT);
        m.e(lowerCase, "toLowerCase(...)");
        ((t) uVar).f(new OnDownloadProgressEvent(str, num, j, l10, false, null, lowerCase));
        return r.f34459a;
    }

    @Override // kg.f
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke(((Number) obj).longValue(), ((Number) obj2).longValue(), (c) obj3);
    }
}
