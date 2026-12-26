package v0;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x implements Map.Entry, lg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f33993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f33994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f33995c;

    public x(y yVar) {
        this.f33995c = yVar;
        Map.Entry entry = yVar.f33999d;
        kotlin.jvm.internal.m.c(entry);
        this.f33993a = entry.getKey();
        Map.Entry entry2 = yVar.f33999d;
        kotlin.jvm.internal.m.c(entry2);
        this.f33994b = entry2.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f33993a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f33994b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        y yVar = this.f33995c;
        if (yVar.f33996a.c().f33968d != yVar.f33998c) {
            throw new ConcurrentModificationException();
        }
        Object obj2 = this.f33994b;
        yVar.f33996a.put(this.f33993a, obj);
        this.f33994b = obj;
        return obj2;
    }
}
