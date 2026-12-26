package com.unity3d.ads.core.data.repository;

import com.unity3d.ads.core.data.model.CachedFile;
import kg.f;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface CacheRepository {

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class DefaultImpls {
        public static /* synthetic */ Object getFile$default(CacheRepository cacheRepository, String str, JSONArray jSONArray, int i4, int i10, f fVar, ag.c cVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFile");
            }
            if ((i11 & 2) != 0) {
                jSONArray = null;
            }
            if ((i11 & 4) != 0) {
                i4 = 0;
            }
            if ((i11 & 8) != 0) {
                i10 = Integer.MAX_VALUE;
            }
            if ((i11 & 16) != 0) {
                fVar = null;
            }
            return cacheRepository.getFile(str, jSONArray, i4, i10, fVar, cVar);
        }

        public static /* synthetic */ Object getWebviewFile$default(CacheRepository cacheRepository, String str, String str2, boolean z2, ag.c cVar, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWebviewFile");
            }
            if ((i4 & 4) != 0) {
                z2 = false;
            }
            return cacheRepository.getWebviewFile(str, str2, z2, cVar);
        }
    }

    Object clearCache(ag.c cVar);

    Object doesFileExist(String str, ag.c cVar);

    Object getCacheSize(ag.c cVar);

    Object getFile(String str, JSONArray jSONArray, int i4, int i10, f fVar, ag.c cVar);

    Object getWebviewFile(String str, String str2, boolean z2, ag.c cVar);

    Object getWebviewFileFromDisk(String str, String str2, ag.c cVar);

    boolean removeFile(CachedFile cachedFile);

    Object retrieveFile(String str, ag.c cVar);
}
