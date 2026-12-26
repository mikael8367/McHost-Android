package com.unity3d.ads.core.domain.adload;

import ag.c;
import com.unity3d.ads.core.data.model.AdObject;
import gatewayprotocol.v1.AdResponseOuterClass;
import kg.e;
import ug.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface PreShowWebViewStrategy {
    Object acquireForShow(c0 c0Var, AdObject adObject, c cVar);

    Object onAdExpired(AdObject adObject, c cVar);

    Object onLoadSuccess(AdObject adObject, String str, AdResponseOuterClass.AdResponse adResponse, c0 c0Var, e eVar, c cVar);

    Object onShowComplete(AdObject adObject, c cVar);
}
