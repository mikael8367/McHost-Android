package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.uo1;
import com.google.protobuf.CodedOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e1 implements f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1 f17138a;

    static {
        x0 x0Var = x0.f17779a;
        int i4 = n0.f17470a;
    }

    public e1(f1 f1Var) {
        this.f17138a = f1Var;
    }

    public final f1 a(InputStream inputStream, x0 x0Var) throws r1 {
        uo1 uo1VarN = uo1.n(inputStream, CodedOutputStream.DEFAULT_BUFFER_SIZE);
        int i4 = f1.zzd;
        f1 f1VarI = this.f17138a.i();
        try {
            k2 k2VarA = h2.f17271c.a(f1VarI.getClass());
            androidx.datastore.preferences.protobuf.k kVar = (androidx.datastore.preferences.protobuf.k) uo1VarN.f13654c;
            if (kVar == null) {
                kVar = new androidx.datastore.preferences.protobuf.k(uo1VarN, (char) 0);
            }
            k2VarA.g(f1VarI, kVar, x0Var);
            k2VarA.a(f1VarI);
            uo1VarN.y(0);
            if (f1.q(f1VarI, true)) {
                return f1VarI;
            }
            throw new o2().a();
        } catch (o2 e10) {
            throw e10.a();
        } catch (r1 e11) {
            if (e11.f17595a) {
                throw new r1(e11.getMessage(), e11);
            }
            throw e11;
        } catch (IOException e12) {
            if (e12.getCause() instanceof r1) {
                throw ((r1) e12.getCause());
            }
            throw new r1(e12.getMessage(), e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof r1) {
                throw ((r1) e13.getCause());
            }
            throw e13;
        }
    }
}
