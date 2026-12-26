package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vg extends eh {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f17733f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vg(String str, Class cls, boolean z2, boolean z8, int i4) {
        super(str, cls, z2, z8);
        this.f17733f = i4;
    }

    @Override // com.google.android.gms.internal.measurement.eh
    public void a(Iterator it, qh qhVar) {
        switch (this.f17733f) {
            case 0:
                if (it.hasNext()) {
                    Object next = it.next();
                    boolean zHasNext = it.hasNext();
                    String str = this.f17158a;
                    if (!zHasNext) {
                        qhVar.a(next, str);
                    } else {
                        StringBuilder sb2 = new StringBuilder("[");
                        sb2.append(next);
                        do {
                            sb2.append(',');
                            sb2.append(it.next());
                        } while (it.hasNext());
                        sb2.append(']');
                        qhVar.a(sb2.toString(), str);
                    }
                }
                break;
            default:
                super.a(it, qhVar);
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.eh
    public void b(Object obj, qh qhVar) {
        switch (this.f17733f) {
            case 1:
                w wVar = (w) obj;
                if (wVar == null) {
                    return;
                }
                u uVar = wVar.f17742a.f17693c;
                uVar.getClass();
                int i4 = 0;
                while (true) {
                    if (!(i4 < uVar.b() - uVar.a())) {
                        return;
                    }
                    if (i4 >= uVar.b() - uVar.a()) {
                        throw new NoSuchElementException();
                    }
                    v vVar = uVar.f17674b;
                    int iA = uVar.a() + i4;
                    i4++;
                    Map.Entry entry = (Map.Entry) vVar.f17691a[iA];
                    if (((Set) entry.getValue()).isEmpty()) {
                        qhVar.a(null, (String) entry.getKey());
                    } else {
                        Iterator it = ((Set) entry.getValue()).iterator();
                        while (it.hasNext()) {
                            qhVar.a(it.next(), (String) entry.getKey());
                        }
                    }
                }
                break;
            default:
                super.b(obj, qhVar);
                return;
        }
    }
}
