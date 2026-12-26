package w3;

import cf.n5;
import java.io.FileOutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends z {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Object obj, cg.c cVar) {
        f0 f0Var;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (cVar instanceof f0) {
            f0Var = (f0) cVar;
            int i4 = f0Var.f34569e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                f0Var.f34569e = i4 - Integer.MIN_VALUE;
            } else {
                f0Var = new f0(this, cVar);
            }
        } else {
            f0Var = new f0(this, cVar);
        }
        Object obj2 = f0Var.f34567c;
        bg.a aVar = bg.a.f2840a;
        int i10 = f0Var.f34569e;
        if (i10 == 0) {
            n5.y(obj2);
            if (this.f34716c.get()) {
                throw new IllegalStateException("This scope has already been closed.");
            }
            FileOutputStream fileOutputStream3 = new FileOutputStream(this.f34714a);
            try {
                t0 t0Var = this.f34715b;
                a1 a1Var = new a1(fileOutputStream3);
                f0Var.f34565a = fileOutputStream3;
                f0Var.f34566b = fileOutputStream3;
                f0Var.f34569e = 1;
                if (t0Var.writeTo(obj, a1Var, f0Var) == aVar) {
                    return aVar;
                }
                fileOutputStream2 = fileOutputStream3;
                fileOutputStream = fileOutputStream2;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream3;
                throw th;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fileOutputStream2 = f0Var.f34566b;
            fileOutputStream = f0Var.f34565a;
            try {
                n5.y(obj2);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    v6.a.e(fileOutputStream, th);
                    throw th4;
                }
            }
        }
        fileOutputStream2.getFD().sync();
        v6.a.e(fileOutputStream, null);
        return vf.r.f34459a;
    }
}
