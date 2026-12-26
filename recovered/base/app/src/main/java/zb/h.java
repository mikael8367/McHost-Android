package zb;

import af.t3;
import ag.i;
import android.content.Context;
import cf.n5;
import ea.z;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import ug.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a4.f f37147b = n5.v("fire-global");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a4.f f37148c = n5.v("fire-count");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a4.f f37149d = n5.w("last-used-date");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rb.b f37150a;

    public h(Context context, String str) {
        this.f37150a = new rb.b(context, l.c.h("FirebaseHeartBeat", str));
    }

    public static String b(long j) {
        return new Date(j).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    public static a4.f c(a4.c cVar, String str) {
        for (Map.Entry entry : cVar.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return n5.x(((a4.f) entry.getKey()).f176a);
                    }
                }
            }
        }
        return null;
    }

    public static void d(a4.c cVar, String str) {
        a4.f fVarC = c(cVar, str);
        if (fVarC == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) z.i(cVar, fVarC, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            cVar.d(fVarC);
        } else {
            cVar.f(fVarC, hashSet);
        }
    }

    public final synchronized ArrayList a() {
        try {
            ArrayList arrayList = new ArrayList();
            String strB = b(System.currentTimeMillis());
            rb.b bVar = this.f37150a;
            bVar.getClass();
            for (Map.Entry entry : ((Map) e0.I(i.f965a, new t3(bVar, (ag.c) null, 19))).entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(strB);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(new a(((a4.f) entry.getKey()).f176a, new ArrayList(hashSet)));
                    }
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this) {
                this.f37150a.a(new g(0, jCurrentTimeMillis));
            }
            return arrayList;
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    public final synchronized boolean e(a4.f fVar, long j) {
        if (b(((Long) this.f37150a.b(fVar, -1L)).longValue()).equals(b(j))) {
            return false;
        }
        rb.b bVar = this.f37150a;
        Long lValueOf = Long.valueOf(j);
        bVar.getClass();
        return true;
    }
}
