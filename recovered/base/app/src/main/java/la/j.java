package la;

import af.x2;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f26571d;

    public j() {
        super(4);
        this.f26571d = q.f26581a;
    }

    public final z c() {
        z zVar;
        Object[] objArrCopyOf = this.f26553a;
        int i4 = this.f26554b;
        q qVar = this.f26571d;
        if (i4 == 0) {
            zVar = k.l(qVar);
        } else {
            x2.d(objArrCopyOf, i4);
            Arrays.sort(objArrCopyOf, 0, i4, qVar);
            int i10 = 1;
            for (int i11 = 1; i11 < i4; i11++) {
                Object obj = objArrCopyOf[i11];
                if (qVar.compare(obj, objArrCopyOf[i10 - 1]) != 0) {
                    objArrCopyOf[i10] = obj;
                    i10++;
                }
            }
            Arrays.fill(objArrCopyOf, i10, i4, (Object) null);
            if (i10 < objArrCopyOf.length / 2) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i10);
            }
            zVar = new z(g.i(objArrCopyOf, i10), qVar);
        }
        this.f26554b = zVar.C.size();
        this.f26555c = true;
        return zVar;
    }
}
