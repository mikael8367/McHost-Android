package h8;

import android.util.Pair;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends LinkedHashMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f23209a;

    public t(v vVar) {
        this.f23209a = vVar;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        v vVar = this.f23209a;
        synchronized (vVar) {
            try {
                if (size() <= vVar.f23213a) {
                    return false;
                }
                vVar.f23218f.add(new Pair((String) entry.getKey(), ((u) entry.getValue()).f23211b));
                return size() > vVar.f23213a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
