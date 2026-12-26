package com.unity3d.ads.core.data.datasource;

import ag.c;
import java.io.File;
import kg.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface CacheDataSource {

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class DefaultImpls {
        public static /* synthetic */ Object getFile$default(CacheDataSource cacheDataSource, File file, String str, String str2, Integer num, int i4, f fVar, c cVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFile");
            }
            if ((i10 & 4) != 0) {
                str2 = null;
            }
            if ((i10 & 8) != 0) {
                num = Integer.MAX_VALUE;
            }
            if ((i10 & 16) != 0) {
                i4 = Integer.MAX_VALUE;
            }
            if ((i10 & 32) != 0) {
                fVar = null;
            }
            return cacheDataSource.getFile(file, str, str2, num, i4, fVar, cVar);
        }
    }

    Object getFile(File file, String str, String str2, Integer num, int i4, f fVar, c cVar);
}
