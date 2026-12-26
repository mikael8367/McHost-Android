package com.unity3d.ads.core.data.repository;

import android.content.Context;
import android.webkit.WebView;
import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.model.OMData;
import com.unity3d.ads.core.data.model.OmidOptions;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface OpenMeasurementRepository {
    Object activateOM(Context context, ag.c cVar);

    Object finishSession(ByteString byteString, ag.c cVar);

    OMData getOmData();

    boolean hasSessionFinished(ByteString byteString);

    Object impressionOccurred(ByteString byteString, boolean z2, ag.c cVar);

    boolean isOMActive();

    void setOMActive(boolean z2);

    Object startSession(ByteString byteString, WebView webView, OmidOptions omidOptions, ag.c cVar);
}
