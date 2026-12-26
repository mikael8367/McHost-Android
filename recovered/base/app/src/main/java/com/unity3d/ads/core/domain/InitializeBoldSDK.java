package com.unity3d.ads.core.domain;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface InitializeBoldSDK {

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class DefaultImpls {
        public static /* synthetic */ Object invoke$default(InitializeBoldSDK initializeBoldSDK, String str, tg.e eVar, ag.c cVar, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i4 & 2) != 0) {
                eVar = null;
            }
            return initializeBoldSDK.invoke(str, eVar, cVar);
        }
    }

    Object invoke(String str, tg.e eVar, ag.c cVar);
}
