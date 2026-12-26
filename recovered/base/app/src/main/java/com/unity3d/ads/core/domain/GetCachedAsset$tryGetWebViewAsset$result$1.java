package com.unity3d.ads.core.domain;

import cf.n5;
import com.unity3d.ads.core.data.repository.CacheRepository;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@cg.e(c = "com.unity3d.ads.core.domain.GetCachedAsset$tryGetWebViewAsset$result$1", f = "GetCachedAsset.kt", l = {85}, m = "invokeSuspend")
public final class GetCachedAsset$tryGetWebViewAsset$result$1 extends cg.i implements kg.e {
    final /* synthetic */ String $campaignAssetFileName;
    int label;
    final /* synthetic */ GetCachedAsset this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCachedAsset$tryGetWebViewAsset$result$1(GetCachedAsset getCachedAsset, String str, ag.c cVar) {
        super(2, cVar);
        this.this$0 = getCachedAsset;
        this.$campaignAssetFileName = str;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new GetCachedAsset$tryGetWebViewAsset$result$1(this.this$0, this.$campaignAssetFileName, cVar);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.label;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        n5.y(obj);
        CacheRepository cacheRepository = this.this$0.cacheRepository;
        String str = this.$campaignAssetFileName;
        this.label = 1;
        Object objRetrieveFile = cacheRepository.retrieveFile(str, this);
        return objRetrieveFile == aVar ? aVar : objRetrieveFile;
    }

    @Override // kg.e
    public final Object invoke(c0 c0Var, ag.c cVar) {
        return ((GetCachedAsset$tryGetWebViewAsset$result$1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }
}
