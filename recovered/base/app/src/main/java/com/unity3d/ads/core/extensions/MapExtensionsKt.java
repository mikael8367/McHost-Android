package com.unity3d.ads.core.extensions;

import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.m;
import sg.a;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class MapExtensionsKt {
    public static final int sizeInKb(Map<String, String> map) {
        m.f(map, "<this>");
        Iterator<T> it = map.entrySet().iterator();
        int length = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            Charset charset = a.f32172a;
            byte[] bytes = str.getBytes(charset);
            m.e(bytes, "getBytes(...)");
            int length2 = bytes.length;
            byte[] bytes2 = str2.getBytes(charset);
            m.e(bytes2, "getBytes(...)");
            length += length2 + bytes2.length;
        }
        return length / 1024;
    }
}
