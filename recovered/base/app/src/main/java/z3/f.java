package z3;

import androidx.datastore.preferences.protobuf.c0;
import androidx.datastore.preferences.protobuf.s0;
import androidx.datastore.preferences.protobuf.t0;
import androidx.datastore.preferences.protobuf.u;
import androidx.datastore.preferences.protobuf.v;
import androidx.datastore.preferences.protobuf.v0;
import androidx.datastore.preferences.protobuf.w;
import androidx.datastore.preferences.protobuf.w0;
import androidx.datastore.preferences.protobuf.x;
import androidx.datastore.preferences.protobuf.y;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends w {
    private static final f DEFAULT_INSTANCE;
    private static volatile s0 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private x strings_ = v0.f1400d;

    static {
        f fVar = new f();
        DEFAULT_INSTANCE = fVar;
        w.j(f.class, fVar);
    }

    public static void l(f fVar, Iterable iterable) {
        x xVar = fVar.strings_;
        if (!((androidx.datastore.preferences.protobuf.b) xVar).f1260a) {
            v0 v0Var = (v0) xVar;
            int i4 = v0Var.f1402c;
            fVar.strings_ = v0Var.d(i4 == 0 ? 10 : i4 * 2);
        }
        RandomAccess randomAccess = fVar.strings_;
        Charset charset = y.f1407a;
        if (iterable instanceof c0) {
            List underlyingElements = ((c0) iterable).getUnderlyingElements();
            if (randomAccess != null) {
                throw new ClassCastException();
            }
            ((v0) randomAccess).getClass();
            Iterator it = underlyingElements.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                if (next instanceof androidx.datastore.preferences.protobuf.g) {
                    throw null;
                }
                if (!(next instanceof byte[])) {
                    throw null;
                }
                byte[] bArr = (byte[]) next;
                androidx.datastore.preferences.protobuf.g.d(bArr, 0, bArr.length);
                throw null;
            }
            return;
        }
        if (iterable instanceof t0) {
            ((androidx.datastore.preferences.protobuf.b) randomAccess).addAll((Collection) iterable);
            return;
        }
        if ((randomAccess instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) randomAccess).ensureCapacity(((Collection) iterable).size() + ((v0) randomAccess).f1402c);
        }
        v0 v0Var2 = (v0) randomAccess;
        int i10 = v0Var2.f1402c;
        for (Object obj : iterable) {
            if (obj == null) {
                String str = "Element at index " + (v0Var2.f1402c - i10) + " is null.";
                for (int i11 = v0Var2.f1402c - 1; i11 >= i10; i11--) {
                    v0Var2.remove(i11);
                }
                throw new NullPointerException(str);
            }
            v0Var2.add(obj);
        }
    }

    public static f m() {
        return DEFAULT_INSTANCE;
    }

    public static e o() {
        return (e) ((u) DEFAULT_INSTANCE.c(5));
    }

    @Override // androidx.datastore.preferences.protobuf.w
    public final Object c(int i4) {
        s0 vVar;
        switch (t.f.d(i4)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new w0(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new f();
            case 4:
                return new e(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                s0 s0Var = PARSER;
                if (s0Var != null) {
                    return s0Var;
                }
                synchronized (f.class) {
                    try {
                        vVar = PARSER;
                        if (vVar == null) {
                            vVar = new v();
                            PARSER = vVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return vVar;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final x n() {
        return this.strings_;
    }
}
