package bf;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a0 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e.h f2327b;

    public /* synthetic */ a0(e.h hVar, int i4) {
        this.f2326a = i4;
        this.f2327b = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3  */
    @Override // kg.a
    public final Object invoke() throws Exception {
        String str;
        Object objI;
        String str2;
        Object objI2;
        switch (this.f2326a) {
            case 0:
                e.h hVar = this.f2327b;
                se.t tVar = new se.t();
                tVar.f32159b = Arrays.asList("QR_CODE");
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_9c9f17b180);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    str = (String) objI;
                    if (str == null) {
                        str = "Scan McHost invitation";
                    }
                } else {
                    str = "Scan McHost invitation";
                }
                tVar.f32158a.put("PROMPT_MESSAGE", str);
                tVar.f32158a.put("BEEP_ENABLED", Boolean.FALSE);
                hVar.a(tVar);
                break;
            case 1:
                e.h hVar2 = this.f2327b;
                se.t tVar2 = new se.t();
                tVar2.f32159b = Arrays.asList("QR_CODE");
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI2 = context2.getString(R.string.t_9c9f17b180);
                    } catch (Throwable th3) {
                        objI2 = n5.i(th3);
                    }
                    if (objI2 instanceof vf.h) {
                        objI2 = null;
                    }
                    str2 = (String) objI2;
                    if (str2 == null) {
                        str2 = "Scan McHost invitation";
                    }
                } else {
                    str2 = "Scan McHost invitation";
                }
                tVar2.f32158a.put("PROMPT_MESSAGE", str2);
                tVar2.f32158a.put("BEEP_ENABLED", Boolean.FALSE);
                hVar2.a(tVar2);
                break;
            case 2:
                this.f2327b.a(new String[]{"application/zip", "application/octet-stream"});
                break;
            case 3:
                this.f2327b.a(new String[]{"*/*"});
                break;
            case 4:
                this.f2327b.a(new String[]{"application/zip", "application/x-zip-compressed", "application/octet-stream"});
                break;
            case 5:
                this.f2327b.a("image/*");
                break;
            case 6:
                try {
                    this.f2327b.a(new String[]{"*/*"});
                    break;
                } catch (Throwable th4) {
                    n5.i(th4);
                }
                return vf.r.f34459a;
            case 7:
                this.f2327b.a("image/*");
                break;
            default:
                this.f2327b.a(new String[]{"application/zip", "application/octet-stream"});
                break;
        }
        return vf.r.f34459a;
    }
}
