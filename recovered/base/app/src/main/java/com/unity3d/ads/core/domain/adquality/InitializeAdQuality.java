package com.unity3d.ads.core.domain.adquality;

import com.google.protobuf.ByteString;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface InitializeAdQuality {
    void invoke(String str, ByteString byteString);

    void invokeWithGameId(ByteString byteString);
}
