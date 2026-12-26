package androidx.datastore.preferences.protobuf;

import com.unity3d.services.core.fid.Constants;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f1296b = new t(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1297a;

    public g0(m mVar) {
        y.a(mVar, "output");
        this.f1297a = mVar;
        mVar.f1343f = this;
    }

    public void a(int i4, Object obj, x0 x0Var) {
        m mVar = (m) this.f1297a;
        mVar.T(i4, 3);
        x0Var.e((a) obj, mVar.f1343f);
        mVar.T(i4, 4);
    }

    public g0() {
        m0 m0Var;
        u0 u0Var = u0.f1397c;
        try {
            m0Var = (m0) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
        } catch (Exception unused) {
            m0Var = f1296b;
        }
        m0[] m0VarArr = {t.f1387b, m0Var};
        f0 f0Var = new f0();
        f0Var.f1291a = m0VarArr;
        Charset charset = y.f1407a;
        this.f1297a = f0Var;
    }
}
