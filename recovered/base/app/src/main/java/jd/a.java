package jd;

import com.google.android.gms.internal.ads.f7;
import id.b;
import id.d;
import id.e;
import id.i;
import id.k;
import id.m;
import id.n;
import id.o;
import id.p;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements k {
    @Override // id.k
    public final m a(b bVar, Map map) throws e, i {
        o[] oVarArr;
        i iVar;
        o[] oVarArr2;
        e eVar;
        o[] oVarArr3;
        p pVar;
        ld.a aVar = new ld.a(bVar.a());
        bb.a aVarA = null;
        try {
            f7 f7VarA = aVar.a(false);
            oVarArr = (o[]) f7VarA.f7905e;
            try {
                eVar = null;
                aVarA = new kd.a().a(f7VarA);
                oVarArr2 = oVarArr;
                iVar = null;
            } catch (e e10) {
                e = e10;
                eVar = e;
                oVarArr2 = oVarArr;
                iVar = null;
            } catch (i e11) {
                e = e11;
                o[] oVarArr4 = oVarArr;
                iVar = e;
                oVarArr2 = oVarArr4;
                eVar = null;
            }
        } catch (e e12) {
            e = e12;
            oVarArr = null;
        } catch (i e13) {
            e = e13;
            oVarArr = null;
        }
        if (aVarA == null) {
            try {
                f7 f7VarA2 = aVar.a(true);
                o[] oVarArr5 = (o[]) f7VarA2.f7905e;
                aVarA = new kd.a().a(f7VarA2);
                oVarArr3 = oVarArr5;
            } catch (e | i e14) {
                if (iVar != null) {
                    throw iVar;
                }
                if (eVar != null) {
                    throw eVar;
                }
                throw e14;
            }
        } else {
            oVarArr3 = oVarArr2;
        }
        if (map != null && (pVar = (p) map.get(d.F)) != null) {
            for (o oVar : oVarArr3) {
                pVar.a(oVar);
            }
        }
        String str = aVarA.f2227a;
        byte[] bArr = (byte[]) aVarA.f2230d;
        System.currentTimeMillis();
        m mVar = new m(str, bArr, oVarArr3, id.a.f23834a, 0);
        List list = (List) aVarA.f2231e;
        if (list != null) {
            mVar.b(n.f23868b, list);
        }
        String str2 = (String) aVarA.f2232f;
        if (str2 != null) {
            mVar.b(n.f23869c, str2);
        }
        return mVar;
    }

    @Override // id.k
    public final void reset() {
    }
}
