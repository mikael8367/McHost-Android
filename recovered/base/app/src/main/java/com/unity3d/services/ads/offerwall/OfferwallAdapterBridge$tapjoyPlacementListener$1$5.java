package com.unity3d.services.ads.offerwall;

import ag.c;
import cf.n5;
import cg.e;
import cg.i;
import com.unity3d.ads.core.domain.offerwall.OfferwallEventData;
import ug.c0;
import vf.r;
import xg.p0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.unity3d.services.ads.offerwall.OfferwallAdapterBridge$tapjoyPlacementListener$1$5", f = "OfferwallAdapterBridge.kt", l = {143}, m = "invokeSuspend")
public final class OfferwallAdapterBridge$tapjoyPlacementListener$1$5 extends i implements kg.e {
    final /* synthetic */ String $placementName;
    int label;
    final /* synthetic */ OfferwallAdapterBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferwallAdapterBridge$tapjoyPlacementListener$1$5(OfferwallAdapterBridge offerwallAdapterBridge, String str, c cVar) {
        super(2, cVar);
        this.this$0 = offerwallAdapterBridge;
        this.$placementName = str;
    }

    @Override // cg.a
    public final c create(Object obj, c cVar) {
        return new OfferwallAdapterBridge$tapjoyPlacementListener$1$5(this.this$0, this.$placementName, cVar);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.label;
        if (i4 == 0) {
            n5.y(obj);
            p0 p0Var = this.this$0._offerwallEventFlow;
            OfferwallEvent offerwallEvent = OfferwallEvent.ON_CONTENT_DISMISS;
            String str = this.$placementName;
            if (str == null) {
                str = "";
            }
            OfferwallEventData offerwallEventData = new OfferwallEventData(offerwallEvent, str, null, null, 12, null);
            this.label = 1;
            if (p0Var.emit(offerwallEventData, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return r.f34459a;
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, c cVar) {
        return ((OfferwallAdapterBridge$tapjoyPlacementListener$1$5) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
