package com.google.android.gms.internal.measurement;

import android.net.Uri;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class le {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public cf f17426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public la.g f17427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f17428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Uri f17429d;

    public ArrayList a(OutputStream outputStream) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(outputStream);
        ArrayList arrayList2 = this.f17428c;
        if (!arrayList2.isEmpty()) {
            int i4 = ke.f17391b;
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                throw s.f0.l(it);
            }
            ke keVar = !arrayList3.isEmpty() ? new ke(outputStream, arrayList3) : null;
            if (keVar != null) {
                arrayList.add(keVar);
            }
        }
        Iterator it2 = this.f17427b.iterator();
        if (!it2.hasNext()) {
            Collections.reverse(arrayList);
            return arrayList;
        }
        if (it2.next() != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
