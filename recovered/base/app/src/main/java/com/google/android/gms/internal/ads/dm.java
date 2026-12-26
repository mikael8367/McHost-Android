package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.text.TextUtils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f7320a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f7321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f7322c;

    public dm(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f7321b = linkedHashMap;
        this.f7322c = new Object();
        linkedHashMap.put(HandleInvocationsFromAdViewer.KEY_ACTION, "make_wv");
        linkedHashMap.put("ad_format", str);
    }

    public static final bm d() {
        u7.k.C.f33316k.getClass();
        return new bm(SystemClock.elapsedRealtime(), null, null);
    }

    public final void a(bm bmVar, long j, String... strArr) {
        synchronized (this.f7322c) {
            this.f7320a.add(new bm(j, strArr[0], bmVar));
        }
    }

    public final cm b() {
        cm cmVar;
        boolean zBooleanValue = ((Boolean) v7.r.f34166e.f34169c.a(yl.J2)).booleanValue();
        StringBuilder sb2 = new StringBuilder();
        HashMap map = new HashMap();
        synchronized (this.f7322c) {
            try {
                LinkedList<bm> linkedList = this.f7320a;
                for (bm bmVar : linkedList) {
                    long j = bmVar.f6591a;
                    String str = bmVar.f6592b;
                    bm bmVar2 = bmVar.f6593c;
                    if (bmVar2 != null && j > 0) {
                        long j10 = j - bmVar2.f6591a;
                        sb2.append(str);
                        sb2.append('.');
                        sb2.append(j10);
                        sb2.append(',');
                        if (zBooleanValue) {
                            if (map.containsKey(Long.valueOf(bmVar2.f6591a))) {
                                StringBuilder sb3 = (StringBuilder) map.get(Long.valueOf(bmVar2.f6591a));
                                sb3.append('+');
                                sb3.append(str);
                            } else {
                                map.put(Long.valueOf(bmVar2.f6591a), new StringBuilder(str));
                            }
                        }
                    }
                }
                linkedList.clear();
                String string = null;
                if (!TextUtils.isEmpty(null)) {
                    sb2.append((String) null);
                } else if (sb2.length() > 0) {
                    sb2.setLength(sb2.length() - 1);
                }
                StringBuilder sb4 = new StringBuilder();
                if (zBooleanValue) {
                    for (Map.Entry entry : map.entrySet()) {
                        sb4.append((CharSequence) entry.getValue());
                        sb4.append('.');
                        long jLongValue = ((Long) entry.getKey()).longValue();
                        u7.k kVar = u7.k.C;
                        kVar.f33316k.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        kVar.f33316k.getClass();
                        sb4.append((jLongValue - SystemClock.elapsedRealtime()) + jCurrentTimeMillis);
                        sb4.append(',');
                    }
                    if (sb4.length() > 0) {
                        sb4.setLength(sb4.length() - 1);
                    }
                    string = sb4.toString();
                }
                cmVar = new cm(sb2.toString(), string, false);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cmVar;
    }

    public final void c(String str, String str2) {
        com.google.android.gms.internal.consent_sdk.d dVarA;
        if (TextUtils.isEmpty(str2) || (dVarA = u7.k.C.f33314h.a()) == null) {
            return;
        }
        synchronized (this.f7322c) {
            zl zlVar = (zl) ((HashMap) dVarA.f15909c).get(str);
            if (zlVar == null) {
                zlVar = zl.f15698b;
            }
            LinkedHashMap linkedHashMap = this.f7321b;
            linkedHashMap.put(str, zlVar.a((String) linkedHashMap.get(str), str2));
        }
    }
}
