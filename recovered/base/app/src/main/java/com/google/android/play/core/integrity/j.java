package com.google.android.play.core.integrity;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j implements k {
    @Override // com.google.android.play.core.integrity.k
    public final com.google.android.gms.common.api.e a(Bundle bundle) {
        int i4 = bundle.getInt("error");
        if (i4 == 0) {
            return null;
        }
        return new StandardIntegrityException(i4, null);
    }
}
