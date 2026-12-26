package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.AdObject;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface CacheFile {

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class DefaultImpls {
        public static /* synthetic */ Object invoke$default(CacheFile cacheFile, String str, AdObject adObject, JSONArray jSONArray, int i4, int i10, kg.f fVar, ag.c cVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i11 & 16) != 0) {
                i10 = Integer.MAX_VALUE;
            }
            int i12 = i10;
            if ((i11 & 32) != 0) {
                fVar = null;
            }
            return cacheFile.invoke(str, adObject, jSONArray, i4, i12, fVar, cVar);
        }
    }

    Object invoke(String str, AdObject adObject, JSONArray jSONArray, int i4, int i10, kg.f fVar, ag.c cVar);
}
