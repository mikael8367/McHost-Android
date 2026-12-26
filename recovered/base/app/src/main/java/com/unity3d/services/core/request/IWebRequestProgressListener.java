package com.unity3d.services.core.request;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface IWebRequestProgressListener {
    void onRequestProgress(String str, long j, long j10);

    void onRequestStart(String str, long j, int i4, Map<String, List<String>> map);
}
