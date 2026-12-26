package androidx.room;

import cf.bi;
import cf.ei;
import cf.of;
import cf.rf;
import cf.uf;
import com.mcdroid.service.ServerProcess;
import df.o1;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i0 extends kotlin.jvm.internal.k implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1632a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i0(int i4, Object obj, Class cls, String str, String str2, int i10, int i11) {
        super(i4, i10, cls, obj, str, str2);
        this.f1632a = i11;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws IOException {
        int i4 = this.f1632a;
        vf.r rVar = vf.r.f34459a;
        switch (i4) {
            case 0:
                return s5.r.f((ag.c) obj2, (m0) this.receiver, (kg.c) obj);
            case 1:
                return s5.r.f((ag.c) obj2, (m0) this.receiver, (kg.c) obj);
            case 2:
                String p10 = (String) obj;
                kg.c p11 = (kg.c) obj2;
                kotlin.jvm.internal.m.f(p10, "p0");
                kotlin.jvm.internal.m.f(p11, "p1");
                bi.a((bi) this.receiver, p10, p11);
                return rVar;
            case 3:
                String p12 = (String) obj;
                kg.c p13 = (kg.c) obj2;
                kotlin.jvm.internal.m.f(p12, "p0");
                kotlin.jvm.internal.m.f(p13, "p1");
                bi.a((bi) this.receiver, p12, p13);
                return rVar;
            case 4:
                String p14 = (String) obj;
                String p15 = (String) obj2;
                kotlin.jvm.internal.m.f(p14, "p0");
                kotlin.jvm.internal.m.f(p15, "p1");
                ((ei) this.receiver).getClass();
                return Integer.valueOf(ei.a(p14, p15));
            case 5:
                String p16 = (String) obj;
                String p17 = (String) obj2;
                kotlin.jvm.internal.m.f(p16, "p0");
                kotlin.jvm.internal.m.f(p17, "p1");
                ((ei) this.receiver).getClass();
                return Integer.valueOf(ei.a(p16, p17));
            case 6:
                String p18 = (String) obj;
                File p19 = (File) obj2;
                kotlin.jvm.internal.m.f(p18, "p0");
                kotlin.jvm.internal.m.f(p19, "p1");
                ServerProcess serverProcess = (ServerProcess) this.receiver;
                serverProcess.getClass();
                List list = uf.E;
                OkHttpClient okHttpClient = (OkHttpClient) serverProcess.f18776z0.getValue();
                HttpUrl.f28952k.getClass();
                uf ufVar = new uf(null, rf.b(okHttpClient, HttpUrl.Companion.c(p18), (8 & 4) != 0 ? null : "McHost/1.2.110 (contact: mchostappsupport@gmail.com)", new of(0)), new o1(serverProcess, 1), new bf.c(9), 8);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(p19);
                    try {
                        s5.r.g(ufVar, fileOutputStream, 65536);
                        fileOutputStream.close();
                        ufVar.close();
                        return rVar;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            v6.a.e(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        v6.a.e(ufVar, th4);
                        throw th5;
                    }
                }
            case 7:
                hh.d p20 = (hh.d) obj;
                int iIntValue = ((Number) obj2).intValue();
                kotlin.jvm.internal.m.f(p20, "p0");
                lh.e eVar = (lh.e) this.receiver;
                eVar.getClass();
                boolean z2 = !p20.i(iIntValue) && p20.h(iIntValue).c();
                eVar.f27838b = z2;
                return Boolean.valueOf(z2);
            case 8:
                ((o3.a) this.receiver).getClass();
                return o3.a.a((String) obj, (String) obj2);
            default:
                ((o3.a) this.receiver).getClass();
                return o3.a.a((String) obj, (String) obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(Object obj) {
        super(2, 0, ServerProcess.class, obj, "fetchResuming", "fetchResuming(Ljava/lang/String;Ljava/io/File;)V");
        this.f1632a = 6;
    }
}
