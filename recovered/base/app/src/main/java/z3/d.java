package z3;

import androidx.datastore.preferences.protobuf.a0;
import androidx.datastore.preferences.protobuf.d1;
import androidx.datastore.preferences.protobuf.j0;
import androidx.datastore.preferences.protobuf.k;
import androidx.datastore.preferences.protobuf.o;
import androidx.datastore.preferences.protobuf.s0;
import androidx.datastore.preferences.protobuf.u;
import androidx.datastore.preferences.protobuf.u0;
import androidx.datastore.preferences.protobuf.v;
import androidx.datastore.preferences.protobuf.w;
import androidx.datastore.preferences.protobuf.w0;
import androidx.datastore.preferences.protobuf.x0;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends w {
    private static final d DEFAULT_INSTANCE;
    private static volatile s0 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private j0 preferences_ = j0.f1319b;

    static {
        d dVar = new d();
        DEFAULT_INSTANCE = dVar;
        w.j(d.class, dVar);
    }

    public static j0 l(d dVar) {
        j0 j0Var = dVar.preferences_;
        if (!j0Var.f1320a) {
            dVar.preferences_ = j0Var.d();
        }
        return dVar.preferences_;
    }

    public static b n() {
        return (b) ((u) DEFAULT_INSTANCE.c(5));
    }

    public static d o(FileInputStream fileInputStream) throws a0 {
        d dVar = DEFAULT_INSTANCE;
        androidx.datastore.preferences.protobuf.i iVar = new androidx.datastore.preferences.protobuf.i(fileInputStream);
        o oVarA = o.a();
        w wVarI = dVar.i();
        try {
            u0 u0Var = u0.f1397c;
            u0Var.getClass();
            x0 x0VarA = u0Var.a(wVarI.getClass());
            k kVar = (k) iVar.f1318b;
            if (kVar == null) {
                kVar = new k(iVar);
            }
            x0VarA.i(wVarI, kVar, oVarA);
            x0VarA.b(wVarI);
            if (w.f(wVarI, true)) {
                return (d) wVarI;
            }
            throw new a0(new d1().getMessage());
        } catch (a0 e10) {
            if (e10.f1256a) {
                throw new a0(e10.getMessage(), e10);
            }
            throw e10;
        } catch (d1 e11) {
            throw new a0(e11.getMessage());
        } catch (IOException e12) {
            if (e12.getCause() instanceof a0) {
                throw ((a0) e12.getCause());
            }
            throw new a0(e12.getMessage(), e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof a0) {
                throw ((a0) e13.getCause());
            }
            throw e13;
        }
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
                return new w0(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", c.f36893a});
            case 3:
                return new d();
            case 4:
                return new b(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                s0 s0Var = PARSER;
                if (s0Var != null) {
                    return s0Var;
                }
                synchronized (d.class) {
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

    public final Map m() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
