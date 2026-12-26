package xc;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f35907b;

    public b(Set set, c cVar) {
        this.f35906a = b(set);
        this.f35907b = cVar;
    }

    public static String b(Set set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            sb2.append(aVar.f35904a);
            sb2.append('/');
            sb2.append(aVar.f35905b);
            if (it.hasNext()) {
                sb2.append(' ');
            }
        }
        return sb2.toString();
    }

    public final String a() {
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        String str = this.f35906a;
        c cVar = this.f35907b;
        synchronized (((HashSet) cVar.f35910b)) {
            setUnmodifiableSet = Collections.unmodifiableSet((HashSet) cVar.f35910b);
        }
        if (setUnmodifiableSet.isEmpty()) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(' ');
        synchronized (((HashSet) cVar.f35910b)) {
            setUnmodifiableSet2 = Collections.unmodifiableSet((HashSet) cVar.f35910b);
        }
        sb2.append(b(setUnmodifiableSet2));
        return sb2.toString();
    }
}
