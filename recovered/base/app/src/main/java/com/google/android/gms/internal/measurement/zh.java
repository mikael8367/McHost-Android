package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zh extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f17877b;

    public zh(h hVar, h hVar2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        d(linkedHashMap, hVar);
        d(linkedHashMap, hVar2);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((eh) entry.getKey()).f17160c) {
                entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
            }
        }
        this.f17877b = Collections.unmodifiableMap(linkedHashMap);
    }

    public static void d(LinkedHashMap linkedHashMap, h hVar) {
        for (int i4 = 0; i4 < hVar.a(); i4++) {
            eh ehVarH = hVar.h(i4);
            Object obj = linkedHashMap.get(ehVarH);
            boolean z2 = ehVarH.f17160c;
            Class cls = ehVarH.f17159b;
            if (z2) {
                List arrayList = (List) obj;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(ehVarH, arrayList);
                }
                arrayList.add(cls.cast(hVar.i(i4)));
            } else {
                linkedHashMap.put(ehVarH, cls.cast(hVar.i(i4)));
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.c
    public final void a(vh vhVar, qh qhVar) {
        for (Map.Entry entry : this.f17877b.entrySet()) {
            eh ehVar = (eh) entry.getKey();
            Object value = entry.getValue();
            if (ehVar.f17160c) {
                vhVar.b(ehVar, ((List) value).iterator(), qhVar);
            } else {
                vhVar.a(ehVar, value, qhVar);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.c
    public final int b() {
        return this.f17877b.size();
    }

    @Override // com.google.android.gms.internal.measurement.c
    public final Set c() {
        return this.f17877b.keySet();
    }
}
